package za.co.fnb.host2host.dto.institutionproductservice;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.institution.InstitutionResponse;
import za.co.fnb.host2host.dto.institutionproductservicelimit.InstitutionProductServiceLimitResponse;
import za.co.fnb.host2host.dto.product.ProductResponse;
import za.co.fnb.host2host.dto.productservice.ProductServiceResponse;
import za.co.fnb.host2host.enums.InstitutionProductServiceStatus;

import java.time.LocalDateTime;
import java.util.List;

@Data
@NoArgsConstructor
public class InstitutionProductServiceResponse {

    private Integer institutionProductServiceId;

    private InstitutionResponse institution;

    private ProductServiceResponse service;

    private ProductResponse product;

    private List<InstitutionProductServiceLimitResponse> limit;

    private InstitutionProductServiceStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
