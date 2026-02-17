package za.co.fnb.host2host.dto.producttype;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class AddProductTypeRequest {

    @NotBlank(message = "name is required")
    private String name;

    @NotBlank(message = "label is required")
    private String label;
}
