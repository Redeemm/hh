package za.co.fnb.host2host.dto.institutioncontact;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionContactType;

@Data
@NoArgsConstructor
public class AddInstitutionContactRequest {

    private Integer institutionId;

    private InstitutionContactType type;

    private String value;

    private String label;
}
