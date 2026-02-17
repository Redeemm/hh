package za.co.fnb.host2host.dto.institutioncontact;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionContactType;

@Data
@NoArgsConstructor
public class InstitutionContactListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private Integer institutionId;

    private InstitutionContactType type;

    private String label;
}
