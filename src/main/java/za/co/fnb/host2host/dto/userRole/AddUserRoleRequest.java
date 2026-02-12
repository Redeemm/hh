package za.co.fnb.host2host.dto.userRole;


import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddUserRoleRequest {

    @NotBlank
    private String name;

    private String description;

    @NotBlank
    private String groupDn;

}
