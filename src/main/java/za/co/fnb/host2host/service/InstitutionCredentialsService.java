package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import org.hibernate.service.spi.ServiceException;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.camp.security.utils.JwtUtil;
import za.co.fnb.host2host.crypto.AesEncryptionService;
import za.co.fnb.host2host.dto.institutioncredentials.GenerateApiKeyRequest;
import za.co.fnb.host2host.dto.institutioncredentials.GenerateApiKeyResponse;
import za.co.fnb.host2host.dto.institutioncredentials.SendInstitutionCredentialsRequest;
import za.co.fnb.host2host.dto.institutioncredentials.SetApiKeyStatusRequest;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionCredentialsResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionLoginRequest;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionLogoutResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionTokenResponse;
import za.co.fnb.host2host.dto.institutioncredentials.ResetInstitutionPasswordRequest;
import za.co.fnb.host2host.dto.institutioncredentials.SetInstitutionUserNameRequest;
import za.co.fnb.host2host.enums.InstitutionContactType;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.model.InstitutionContact;
import za.co.fnb.host2host.model.InstitutionCredential;
import za.co.fnb.host2host.repository.InstitutionContactRepository;
import za.co.fnb.host2host.repository.InstitutionCredentialsRepository;
import za.co.fnb.host2host.repository.InstitutionRepository;

import java.security.SecureRandom;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Service
@Transactional
public class InstitutionCredentialsService {

    private static final String PASSWORD_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789!@#$";
    private static final int PASSWORD_LENGTH = 12;
    private static final String API_KEY_CHARS = "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789";
    private static final int API_KEY_LENGTH = 40;

    private final InstitutionCredentialsRepository institutionCredentialsRepository;
    private final InstitutionRepository institutionRepository;
    private final InstitutionContactRepository institutionContactRepository;
    private final AesEncryptionService aesEncryptionService;
    private final JwtUtil jwtUtil;
    private final ModelMapper modelMapper;
    private final EmailService emailService;

    private final String passwordKey;
    private final String passwordIv;
    private final String apiKeyKey;
    private final String apiKeyIv;
    private final int jwtExpiryMinutes;

    public InstitutionCredentialsService(
            InstitutionCredentialsRepository institutionCredentialsRepository,
            InstitutionRepository institutionRepository,
            InstitutionContactRepository institutionContactRepository,
            AesEncryptionService aesEncryptionService,
            JwtUtil jwtUtil,
            ModelMapper modelMapper,
            EmailService emailService,
            @Value("${encryption.aes.password.secret-key}") String passwordKey,
            @Value("${encryption.aes.password.iv}") String passwordIv,
            @Value("${encryption.aes.api-key.secret-key}") String apiKeyKey,
            @Value("${encryption.aes.api-key.iv}") String apiKeyIv,
            @Value("${jwt.expiry.minutes:60}") int jwtExpiryMinutes) {

        this.institutionCredentialsRepository = institutionCredentialsRepository;
        this.institutionRepository = institutionRepository;
        this.institutionContactRepository = institutionContactRepository;
        this.aesEncryptionService = aesEncryptionService;
        this.jwtUtil = jwtUtil;
        this.modelMapper = modelMapper;
        this.emailService = emailService;
        this.passwordKey = passwordKey;
        this.passwordIv = passwordIv;
        this.apiKeyKey = apiKeyKey;
        this.apiKeyIv = apiKeyIv;
        this.jwtExpiryMinutes = jwtExpiryMinutes;
    }

    public InstitutionCredentialsResponse setUsername(Integer institutionId, SetInstitutionUserNameRequest request) {

        // check if institution exists
        Institution institution = institutionRepository.findById(institutionId)
                .orElseThrow(() -> new EntityNotFoundException("Institution not found with id: " + institutionId));

        //check if username is already taken by a different institution
        institutionCredentialsRepository.findByUsername(request.getUsername()).ifPresent(conflict -> {
            if (!conflict.getInstitution().getInstitutionId().equals(institutionId)) {
                throw new ServiceException("Username '" + request.getUsername() + "' is already in use");
            }
        });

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
                    .password(aesEncryptionService.encrypt(plainPassword, passwordKey, passwordIv))
                    .isPasswordReset(false)
                    .build();
        }

        var saved = institutionCredentialsRepository.save(credentials);

        return modelMapper.map(saved, InstitutionCredentialsResponse.class);
    }

    public InstitutionCredentialsResponse resetPassword(ResetInstitutionPasswordRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for username: " + request.getUsername()));

        String storedPlainPassword = aesEncryptionService.decrypt(credentials.getPassword(), passwordKey, passwordIv);
        if (!storedPlainPassword.equals(request.getOldPassword())) {
            throw new ServiceException("password is incorrect");
        }

        if (!request.getNewPassword().equals(request.getConfirmNewPassword())) {
            throw new ServiceException("New password do not match");
        }

        credentials.setPassword(aesEncryptionService.encrypt(request.getNewPassword(), passwordKey, passwordIv));
        credentials.setIsPasswordReset(true);

        var saved = institutionCredentialsRepository.save(credentials);
        return modelMapper.map(saved, InstitutionCredentialsResponse.class);
    }

    public InstitutionCredentialsResponse getCredentials(Integer institutionId) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        return modelMapper.map(credentials, InstitutionCredentialsResponse.class);
    }

    public GenerateApiKeyResponse getApiKey(Integer institutionId) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        if (credentials.getApiKey() == null ) {
            throw new ServiceException("No API key found for institution id: " + institutionId);
        }

        String plainApiKey = aesEncryptionService.decrypt(credentials.getApiKey(), apiKeyKey, apiKeyIv);

        GenerateApiKeyResponse response = modelMapper.map(credentials, GenerateApiKeyResponse.class);
        response.setApiKey(plainApiKey);
        return response;
    }

    public GenerateApiKeyResponse generateApiKey(GenerateApiKeyRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for username: " + request.getUsername()));

        String plainApiKey = generateRandomApiKey();

        credentials.setApiKey(aesEncryptionService.encrypt(plainApiKey, apiKeyKey, apiKeyIv));

        var saved = institutionCredentialsRepository.save(credentials);

        GenerateApiKeyResponse response = modelMapper.map(saved, GenerateApiKeyResponse.class);
        response.setApiKey(plainApiKey);
        return response;
    }

    public GenerateApiKeyResponse setApiKeyStatus(SetApiKeyStatusRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for username: " + request.getUsername()));

        if (credentials.getApiKey() == null) {
            throw new ServiceException("No API key exists for username: " + request.getUsername() + ". Generate one first.");
        }

        credentials.setIsApiKeyEnabled(request.getEnabled());
        var saved = institutionCredentialsRepository.save(credentials);

        return modelMapper.map(saved, GenerateApiKeyResponse.class);
    }

    public InstitutionTokenResponse generateToken(InstitutionLoginRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for username: " + request.getUsername()));

        String storedPlainPassword = aesEncryptionService.decrypt(credentials.getPassword(), passwordKey, passwordIv);
        if (!storedPlainPassword.equals(request.getPassword())) {
            throw new ServiceException("Invalid username or password");
        }

        Date expiresAt = new Date(System.currentTimeMillis() + (long) jwtExpiryMinutes * 60 * 1000);

        Map<String, Object> claims = new HashMap<>();
        claims.put("institutionId", credentials.getInstitution().getInstitutionId());
        claims.put("isApiKeyEnabled", credentials.getIsApiKeyEnabled());

        String token = jwtUtil.generateToken(claims, credentials.getUsername(), expiresAt);

        institutionCredentialsRepository.save(credentials);

        return InstitutionTokenResponse.builder()
                .token(token)
                .username(credentials.getUsername())
                .institutionId(credentials.getInstitution().getInstitutionId())
                .accessTokenExpiresAt(expiresAt)
                .build();
    }


    public InstitutionLogoutResponse sendCredentialsEmail(Integer institutionId, SendInstitutionCredentialsRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        InstitutionContact contact = institutionContactRepository.findById(request.getContactId())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No contact found with id: " + request.getContactId()));

        if (!contact.getInstitution().getInstitutionId().equals(institutionId)) {
            throw new ServiceException("Contact does not belong to institution id: " + institutionId);
        }

        if (!InstitutionContactType.EMAIL.equals(contact.getType())) {
            throw new ServiceException("Contact id " + request.getContactId() + " is not of type EMAIL");
        }

        String username = credentials.getUsername();
        String password = aesEncryptionService.decrypt(credentials.getPassword(), passwordKey, passwordIv);
        String apiKey = credentials.getApiKey() != null
                ? aesEncryptionService.decrypt(credentials.getApiKey(), apiKeyKey, apiKeyIv)
                : "Not yet generated";

        emailService.sendInstitutionCredentials(contact.getValue(), username, password, apiKey);

        return new InstitutionLogoutResponse("Credentials sent to " + contact.getValue());
    }

    private String generatePassword() {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(PASSWORD_LENGTH);
        for (int i = 0; i < PASSWORD_LENGTH; i++) {
            sb.append(PASSWORD_CHARS.charAt(random.nextInt(PASSWORD_CHARS.length())));
        }
        return sb.toString();
    }

    private String generateRandomApiKey() {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(API_KEY_LENGTH);
        for (int i = 0; i < API_KEY_LENGTH; i++) {
            sb.append(API_KEY_CHARS.charAt(random.nextInt(API_KEY_CHARS.length())));
        }
        return sb.toString();
    }

}