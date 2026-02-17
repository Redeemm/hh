package za.co.fnb.host2host.dto.institutionaccount;

import lombok.Data;
import za.co.fnb.host2host.enums.InstitutionCurrency;

@Data
public class UpdateInstitutionAccountRequest {

    private String label;

    private Integer institutionId;

    private String accountNumber;

    private InstitutionCurrency currency;
}
