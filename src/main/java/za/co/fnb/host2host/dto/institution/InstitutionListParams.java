package za.co.fnb.host2host.dto.institution;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionStatus;

@Data
@NoArgsConstructor
public class InstitutionListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private String name;

    private String location;

    private InstitutionStatus status;
}
