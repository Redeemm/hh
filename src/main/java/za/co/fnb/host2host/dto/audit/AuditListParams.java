package za.co.fnb.host2host.dto.audit;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
public class AuditListParams {

    private Integer page;

    private Integer limit;

    private String search;

    private String routeId;

    private String httpMethod;

    private String action;

    private String pageName;

    private String userId;

    private Integer institutionId;

    private String status;

    private String xRequestId;

    private String userIp;

    private LocalDateTime startDate;

    private LocalDateTime endDate;
}
