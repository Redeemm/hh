package za.co.fnb.host2host.dto.institutionaccount;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionCurrency;

@Data
@NoArgsConstructor
public class InstitutionAccountListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private Integer institutionId;

    private InstitutionCurrency currency;

    private String label;
}
