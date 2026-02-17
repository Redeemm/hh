package za.co.fnb.host2host.dto.institutionproductservice;

import lombok.Data;
import za.co.fnb.host2host.enums.InstitutionProductServiceStatus;

@Data
public class UpdateInstitutionProductServiceRequest {

    private Integer institutionId;

    private Integer serviceId;

    private Integer productId;

    private InstitutionProductServiceStatus status;
}
