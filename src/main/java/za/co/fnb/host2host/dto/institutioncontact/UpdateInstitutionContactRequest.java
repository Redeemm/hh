package za.co.fnb.host2host.dto.institutioncontact;

import lombok.Data;
import za.co.fnb.host2host.enums.InstitutionContactType;

@Data
public class UpdateInstitutionContactRequest {

    private Integer institutionId;

    private InstitutionContactType type;

    private String value;

    private String label;
}
