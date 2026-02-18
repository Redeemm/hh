package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import za.co.fnb.host2host.crypto.AesEncryptionService;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionCredentialsResponse;
import za.co.fnb.host2host.dto.institutioncredentials.ResetInstitutionPasswordRequest;
import za.co.fnb.host2host.dto.institutioncredentials.SetInstitutionUserNameRequest;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.model.InstitutionCredential;
import za.co.fnb.host2host.repository.InstitutionCredentialsRepository;
import za.co.fnb.host2host.repository.InstitutionRepository;

import java.security.SecureRandom;

@Service
@Transactional
@RequiredArgsConstructor
public class InstitutionCredentialsService {

    private static final String PASSWORD_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$";
    private static final int PASSWORD_LENGTH = 12;

    private final InstitutionCredentialsRepository institutionCredentialsRepository;
    private final InstitutionRepository institutionRepository;
    private final AesEncryptionService aesEncryptionService;
    private final ModelMapper modelMapper;

    public InstitutionCredentialsResponse setUsername(Integer institutionId, SetInstitutionUserNameRequest request) {

        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(() -> new EntityNotFoundException("Institution not found with id: " + institutionId));

        var existing = institutionCredentialsRepository.findByInstitution_InstitutionId(institutionId);

        String plainPassword = null;
        InstitutionCredential credentials;

        if (existing.isPresent()) {
            credentials = existing.get();
            credentials.setUsername(request.getUsername());
        } else {
            plainPassword = generatePassword();
            credentials = InstitutionCredential.builder()
                    .institution(institution)
                    .username(request.getUsername())
                    .password(aesEncryptionService.encrypt(plainPassword))
                    .isPasswordReset(false)
                    .build();
        }

        var saved = institutionCredentialsRepository.save(credentials);

        return modelMapper.map(saved, InstitutionCredentialsResponse.class);
    }



    public InstitutionCredentialsResponse resetPassword(Integer institutionId, ResetInstitutionPasswordRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        String storedPlainPassword = aesEncryptionService.decrypt(credentials.getPassword());
        if (!storedPlainPassword.equals(request.getOldPassword())) {
            throw new ServiceException("password is incorrect");
        }

        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new ServiceException("New password do not match");
        }

        credentials.setPassword(aesEncryptionService.encrypt(request.getNewPassword()));
        credentials.setIsPasswordReset(true);

        var saved = institutionCredentialsRepository.save(credentials);
        return modelMapper.map(saved, InstitutionCredentialsResponse.class);
    }

    private String generatePassword() {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(PASSWORD_LENGTH);
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            sb.append(PASSWORD_CHARS.charAt(random.nextInt(PASSWORD_CHARS.length())));
        }
        return sb.toString();
    }
}
