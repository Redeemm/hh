package za.co.fnb.host2host.dto.institutioncredentials;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class ResetInstitutionPasswordRequest {

    @NotBlank(message = "username is required")
    private String username;

    @NotBlank(message = "confirmNewPassword must be provided")
    private String confirmNewPassword;

    @NotBlank(message = "newPassword is required")
    private String newPassword;

    @NotBlank(message = "oldPassword is required")
    private String oldPassword;
}
