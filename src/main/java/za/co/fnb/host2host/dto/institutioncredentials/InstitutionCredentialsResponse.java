package za.co.fnb.host2host.dto.institutioncredentials;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.institution.InstitutionResponse;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class InstitutionCredentialsResponse {

    private Integer institutionCredentialId;

    private String username;

    private Integer institutionId;

    private Boolean isPasswordReset;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
