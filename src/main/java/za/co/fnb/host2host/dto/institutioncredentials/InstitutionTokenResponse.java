package za.co.fnb.host2host.dto.institutioncredentials;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class InstitutionTokenResponse {

    private String token;

    private String username;

    private Integer institutionId;

    private Date accessTokenExpiresAt;

}