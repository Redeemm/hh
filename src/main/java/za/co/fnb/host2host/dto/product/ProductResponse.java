package za.co.fnb.host2host.dto.product;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.productservice.ProductServiceResponse;
import za.co.fnb.host2host.dto.producttype.ProductTypeResponse;
import za.co.fnb.host2host.enums.ProductStatus;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class ProductResponse {

    private Integer productId;

    private String name;

    private String code;

    private ProductTypeResponse type;

    private ProductStatus status;

//    private List<ProductServiceResponse> services;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
