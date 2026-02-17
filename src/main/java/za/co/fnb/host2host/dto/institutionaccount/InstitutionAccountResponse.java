package za.co.fnb.host2host.dto.institutionaccount;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.institution.InstitutionResponse;
import za.co.fnb.host2host.enums.InstitutionCurrency;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class InstitutionAccountResponse {

    private Integer institutionAccountId;

    private String label;

    private InstitutionResponse institution;

    private String accountNumber;

    private InstitutionCurrency currency;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
