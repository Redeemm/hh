package za.co.fnb.host2host.dto.institutionaccount;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionCurrency;

@Data
@NoArgsConstructor
public class AddInstitutionAccountRequest {

    private String label;

    private Integer institutionId;

    private String accountNumber;

    private InstitutionCurrency currency;
}
