package za.co.fnb.host2host.dto.institutionproductservicelimit;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionProductServiceLimitType;

import java.math.BigDecimal;

@Data
@NoArgsConstructor
public class AddInstitutionProductServiceLimitRequest {

    private BigDecimal upperLimit;

    private BigDecimal lowerLimit;

    private Integer institutionProductServiceId;

    private InstitutionProductServiceLimitType type;
}
