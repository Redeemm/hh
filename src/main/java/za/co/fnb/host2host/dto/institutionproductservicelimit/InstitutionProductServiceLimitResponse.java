package za.co.fnb.host2host.dto.institutionproductservicelimit;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.institutionproductservice.InstitutionProductServiceResponse;
import za.co.fnb.host2host.enums.InstitutionProductServiceLimitType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class InstitutionProductServiceLimitResponse {

    private Integer institutionProductServiceLimitId;

    private BigDecimal upperLimit;

    private BigDecimal lowerLimit;

    private InstitutionProductServiceResponse institutionProductService;

    private InstitutionProductServiceLimitType type;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
