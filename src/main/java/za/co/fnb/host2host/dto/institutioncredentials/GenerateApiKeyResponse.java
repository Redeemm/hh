package za.co.fnb.host2host.dto.institutioncredentials;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class GenerateApiKeyResponse {

    private Integer institutionCredentialId;

    private String username;

    private Boolean isApiKeyEnabled;

    /**
     * The plain-text API key. Only populated in the response at generation time.
     * It is not stored in plain text and cannot be retrieved again.
     */
    private String apiKey;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}