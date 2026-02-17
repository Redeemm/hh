package za.co.fnb.host2host.dto.institutionproductservice;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionProductServiceStatus;

@Data
@NoArgsConstructor
public class InstitutionProductServiceListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private Integer institutionId;

    private Integer serviceId;

    private Integer productId;

    private InstitutionProductServiceStatus status;
}
