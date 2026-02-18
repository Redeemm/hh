package za.co.fnb.host2host.dto.institutioncredentials;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SetInstitutionUserNameRequest {

    @NotBlank(message = "Username cannot be blank")
    private String username;
}
