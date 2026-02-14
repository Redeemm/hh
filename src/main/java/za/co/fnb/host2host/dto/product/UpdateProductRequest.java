package za.co.fnb.host2host.dto.product;

import lombok.Data;
import za.co.fnb.host2host.enums.ProductStatus;

@Data
public class UpdateProductRequest {

    private String name;

    private String code;

    private Integer typeId;

    private ProductStatus status;
}
