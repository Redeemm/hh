package za.co.fnb.host2host.dto.productservice;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.product.ProductResponse;
import za.co.fnb.host2host.enums.ServiceStatus;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class ProductServiceResponse {

    private Integer productServiceId;

    private String name;

    private String code;

    private Integer productId;

    private ServiceStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
