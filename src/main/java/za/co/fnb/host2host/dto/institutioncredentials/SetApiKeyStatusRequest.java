package za.co.fnb.host2host.dto.institutioncredentials;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class SetApiKeyStatusRequest {

    @NotBlank(message = "username is required")
    private String username;

    @NotNull(message = "enabled is required")
    private Boolean enabled;
}
