package za.co.fnb.host2host.dto.institutioncontact;

import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.dto.institution.InstitutionResponse;
import za.co.fnb.host2host.enums.InstitutionContactType;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class InstitutionContactResponse {

    private Integer institutionContactId;

    private Integer institutionId;

    private InstitutionContactType type;

    private String value;

    private String label;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
