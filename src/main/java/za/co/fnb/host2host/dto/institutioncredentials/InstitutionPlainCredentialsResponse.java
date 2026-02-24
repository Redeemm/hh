package za.co.fnb.host2host.dto.institutioncredentials;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class InstitutionPlainCredentialsResponse {

    private Integer institutionCredentialId;

    private String username;

    private String password;

    private Boolean isPasswordReset;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
