package za.co.fnb.host2host.dto.productService;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.ServiceStatus;
import za.co.fnb.host2host.model.Product;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ProductServiceResponse {

    private Integer servicedId;

    private String name;

    private String code;

    private Product product;

    private ServiceStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
