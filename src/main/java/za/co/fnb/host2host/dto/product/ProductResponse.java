package za.co.fnb.host2host.dto.product;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.ProductStatus;
import za.co.fnb.host2host.model.ProductType;
import za.co.fnb.host2host.model.ProductService;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class ProductResponse {

    private Integer productId;

    private String name;

    private String code;

    private ProductType type;

    private ProductStatus status;

    private List<ProductService> services;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
