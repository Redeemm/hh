package za.co.fnb.host2host.dto.product;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.ProductStatus;

@Data
@NoArgsConstructor
public class ProductListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private String name;

    private String code;

    private ProductStatus status;

    private Integer typeId;
}
