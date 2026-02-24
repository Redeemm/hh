package za.co.fnb.host2host.dto.audit;

import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@NoArgsConstructor
public class AuditResponse {

    private UUID id;

    private String routeId;

    private String httpMethod;

    private String action;

    private String page;

    private String recordId;

    private String userId;

    private Integer institutionId;

    private String userAgent;

    private String requestUrl;

    private String xRequestId;

    private String xSrcApp;

    private String requestBody;

    private Integer responseStatusCode;

    private Long executionTimeMs;

    private String exceptionMessage;

    private String exceptionType;

    private String status;

    private String responseBody;

    private String oldValues;

    private String newValues;

    private String userIp;

    private LocalDateTime createdAt;

    private LocalDateTime completedAt;
}
