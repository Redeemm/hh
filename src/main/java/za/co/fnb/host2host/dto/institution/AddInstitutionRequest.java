package za.co.fnb.host2host.dto.institution;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class AddInstitutionRequest {

    @NotBlank(message = "name is required")
    private String name;

    private String location;

}
