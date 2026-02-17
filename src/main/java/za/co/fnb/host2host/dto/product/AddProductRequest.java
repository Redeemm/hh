package za.co.fnb.host2host.dto.product;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class AddProductRequest {

    @NotBlank
    private String name;

    @NotBlank()
    private String code;

    @NotNull(message = "productTypeId is required")
    private Integer productTypeId;
}
