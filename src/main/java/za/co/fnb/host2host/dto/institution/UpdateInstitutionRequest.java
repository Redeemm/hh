package za.co.fnb.host2host.dto.institution;

import lombok.Data;
import za.co.fnb.host2host.enums.InstitutionStatus;

@Data
public class UpdateInstitutionRequest {

    private String name;

    private String location;

    private InstitutionStatus status;
}
