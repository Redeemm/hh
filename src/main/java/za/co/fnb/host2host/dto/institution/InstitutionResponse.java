package za.co.fnb.host2host.dto.institution;


import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionStatus;


import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class InstitutionResponse {

    private Integer institutionId;

    private String name;

    private String location;

    private InstitutionStatus status;

    private LocalDateTime createdAt;

    private LocalDateTime lastUpdated;
}
