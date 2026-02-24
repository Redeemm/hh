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
import za.co.fnb.host2host.dto.institutioncredentials.SetApiKeyStatusRequest;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionCredentialsResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionLoginRequest;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionLogoutResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionPlainCredentialsResponse;
import za.co.fnb.host2host.dto.institutioncredentials.InstitutionTokenResponse;
import za.co.fnb.host2host.dto.institutioncredentials.LogoutRequest;
import za.co.fnb.host2host.dto.institutioncredentials.RefreshTokenRequest;
import za.co.fnb.host2host.dto.institutioncredentials.ResetInstitutionPasswordRequest;
import za.co.fnb.host2host.dto.institutioncredentials.SetInstitutionUserNameRequest;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.model.InstitutionCredential;
import za.co.fnb.host2host.repository.InstitutionCredentialsRepository;
import za.co.fnb.host2host.repository.InstitutionRepository;

import java.security.SecureRandom;
import java.time.LocalDateTime;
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
    private static final int REFRESH_TOKEN_LENGTH = 64;

    private final InstitutionCredentialsRepository institutionCredentialsRepository;
    private final InstitutionRepository institutionRepository;
    private final AesEncryptionService aesEncryptionService;
    private final JwtUtil jwtUtil;
    private final ModelMapper modelMapper;

    private final String passwordKey;
    private final String passwordIv;
    private final String apiKeyKey;
    private final String apiKeyIv;
    private final String refreshTokenKey;
    private final String refreshTokenIv;
    private final int jwtExpiryMinutes;
    private final int refreshTokenExpiryDays;

    public InstitutionCredentialsService(
            InstitutionCredentialsRepository institutionCredentialsRepository,
            InstitutionRepository institutionRepository,
            AesEncryptionService aesEncryptionService,
            JwtUtil jwtUtil,
            ModelMapper modelMapper,
            @Value("${encryption.aes.password.secret-key}") String passwordKey,
            @Value("${encryption.aes.password.iv}") String passwordIv,
            @Value("${encryption.aes.api-key.secret-key}") String apiKeyKey,
            @Value("${encryption.aes.api-key.iv}") String apiKeyIv,
            @Value("${encryption.aes.refresh-token.secret-key}") String refreshTokenKey,
            @Value("${encryption.aes.refresh-token.iv}") String refreshTokenIv,
            @Value("${jwt.expiry.minutes:60}") int jwtExpiryMinutes,
            @Value("${jwt.refresh-token.expiry.days:7}") int refreshTokenExpiryDays) {

        this.institutionCredentialsRepository = institutionCredentialsRepository;
        this.institutionRepository = institutionRepository;
        this.aesEncryptionService = aesEncryptionService;
        this.jwtUtil = jwtUtil;
        this.modelMapper = modelMapper;
        this.passwordKey = passwordKey;
        this.passwordIv = passwordIv;
        this.apiKeyKey = apiKeyKey;
        this.apiKeyIv = apiKeyIv;
        this.refreshTokenKey = refreshTokenKey;
        this.refreshTokenIv = refreshTokenIv;
        this.jwtExpiryMinutes = jwtExpiryMinutes;
        this.refreshTokenExpiryDays = refreshTokenExpiryDays;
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

    //TODO("Temporal endpoint for testing purposes, should be removed in prod")
    public InstitutionPlainCredentialsResponse getCredentials(Integer institutionId) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        String plainPassword = aesEncryptionService.decrypt(credentials.getPassword(), passwordKey, passwordIv);

        InstitutionPlainCredentialsResponse response = modelMapper.map(credentials, InstitutionPlainCredentialsResponse.class);
        response.setPassword(plainPassword);
        return response;
    }

    public GenerateApiKeyResponse getApiKey(Integer institutionId) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        if (credentials.getApiKey() == null || !Boolean.TRUE.equals(credentials.getIsApiKeyEnabled())) {
            throw new ServiceException("No active API key found for institution id: " + institutionId);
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

        String plainRefreshToken = generateRefreshToken();
        Date refreshExpiresAt = new Date(System.currentTimeMillis() + (long) refreshTokenExpiryDays * 86400 * 1000);
        credentials.setRefreshToken(aesEncryptionService.encrypt(plainRefreshToken, refreshTokenKey, refreshTokenIv));
        credentials.setRefreshTokenExpiresAt(refreshExpiresAt.toInstant()
                .atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
        institutionCredentialsRepository.save(credentials);

        InstitutionTokenResponse response = new InstitutionTokenResponse(token, credentials.getUsername(),
                credentials.getInstitution().getInstitutionId(), expiresAt, plainRefreshToken, refreshExpiresAt);

        return response;
    }

    public InstitutionTokenResponse refreshToken(RefreshTokenRequest request) {

        // check if credentials exist for an institution
        InstitutionCredential credentials = institutionCredentialsRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for username: " + request.getUsername()));

        // check if refresh token exists and has not expired
        if (credentials.getRefreshToken() == null || credentials.getRefreshTokenExpiresAt() == null
                || credentials.getRefreshTokenExpiresAt().isBefore(LocalDateTime.now())) {
            throw new ServiceException("Refresh token expired or not found");
        }

        // check validity of refresh token
        String storedPlainRefreshToken = aesEncryptionService.decrypt(credentials.getRefreshToken(), refreshTokenKey, refreshTokenIv);
        if (!storedPlainRefreshToken.equals(request.getRefreshToken())) {
            throw new ServiceException("Invalid refresh token");
        }

        Map<String, Object> claims = new HashMap<>();
        claims.put("institutionId", credentials.getInstitution().getInstitutionId());
        claims.put("isApiKeyEnabled", credentials.getIsApiKeyEnabled());

        Date accessTokenExpiry = new Date(System.currentTimeMillis() + (long) jwtExpiryMinutes * 60 * 1000);

        String newAccessToken = jwtUtil.generateToken(claims, credentials.getUsername(), accessTokenExpiry);

        String plainRefreshToken = generateRefreshToken();
        Date refreshExpiresAt = new Date(System.currentTimeMillis() + (long) refreshTokenExpiryDays * 86400 * 1000);
        credentials.setRefreshToken(aesEncryptionService.encrypt(plainRefreshToken, refreshTokenKey, refreshTokenIv));
        credentials.setRefreshTokenExpiresAt(refreshExpiresAt.toInstant()
                .atZone(java.time.ZoneId.systemDefault()).toLocalDateTime());
        institutionCredentialsRepository.save(credentials);

        return new InstitutionTokenResponse(newAccessToken, credentials.getUsername(),
                credentials.getInstitution().getInstitutionId(), accessTokenExpiry, plainRefreshToken, refreshExpiresAt);
    }

    public InstitutionLogoutResponse revokeRefreshToken(Integer institutionId) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByInstitution_InstitutionId(institutionId)
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for institution id: " + institutionId));

        credentials.setRefreshToken(null);
        credentials.setRefreshTokenExpiresAt(null);
        institutionCredentialsRepository.save(credentials);

        return new InstitutionLogoutResponse("Refresh token revoked successfully");
    }

    public InstitutionLogoutResponse logout(LogoutRequest request) {

        InstitutionCredential credentials = institutionCredentialsRepository
                .findByUsername(request.getUsername())
                .orElseThrow(() -> new EntityNotFoundException(
                        "No credentials found for username: " + request.getUsername()));

        credentials.setRefreshToken(null);
        credentials.setRefreshTokenExpiresAt(null);
        institutionCredentialsRepository.save(credentials);

        return new InstitutionLogoutResponse("Logout successful");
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

    private String generateRefreshToken() {
        SecureRandom random = new SecureRandom();
        StringBuilder sb = new StringBuilder(REFRESH_TOKEN_LENGTH);
        for (int i = 0; i < REFRESH_TOKEN_LENGTH; i++) {
            sb.append(API_KEY_CHARS.charAt(random.nextInt(API_KEY_CHARS.length())));
        }
        return sb.toString();
    }
}