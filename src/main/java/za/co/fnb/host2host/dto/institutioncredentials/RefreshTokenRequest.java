package za.co.fnb.host2host.dto.institutioncredentials;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class RefreshTokenRequest {

    @NotBlank(message = "username is required")
    private String username;

    @NotBlank(message = "refreshToken is required")
    private String refreshToken;
}
