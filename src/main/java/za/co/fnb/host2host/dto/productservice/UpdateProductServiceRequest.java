package za.co.fnb.host2host.dto.productservice;

import lombok.Data;
import za.co.fnb.host2host.enums.ServiceStatus;

@Data
public class UpdateProductServiceRequest {

    private String name;

    private String code;

    private Integer productId;

    private ServiceStatus status;
}
