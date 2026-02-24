package za.co.fnb.host2host.dto.institutioncredentials;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class InstitutionTokenResponse {

    private String token;

    private String username;

    private Integer institutionId;

    private Date accessTokenExpiresAt;

    private String refreshToken;

    private Date refreshTokenExpiresAt;
}