package za.co.fnb.host2host.dto.institutionproductservicelimit;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionProductServiceLimitType;

@Data
@NoArgsConstructor
public class InstitutionProductServiceLimitListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private Integer institutionProductServiceId;

    private InstitutionProductServiceLimitType type;
}
