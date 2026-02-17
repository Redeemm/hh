package za.co.fnb.host2host.dto.institutionproductservicelimit;

import lombok.Data;
import za.co.fnb.host2host.enums.InstitutionProductServiceLimitType;

import java.math.BigDecimal;

@Data
public class UpdateInstitutionProductServiceLimitRequest {

    private BigDecimal upperLimit;

    private BigDecimal lowerLimit;

    private Integer institutionProductServiceId;

    private InstitutionProductServiceLimitType type;
}
