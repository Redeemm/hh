package za.co.fnb.host2host.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "audits")
public class Audit {

    @Id
    @UuidGenerator
    @GeneratedValue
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

    @Column(unique = true)
    private String xRequestId;

    private String xSrcApp;

    @Column(columnDefinition = "TEXT")
    private String requestBody;

    private Integer responseStatusCode;

    private Long executionTimeMs;

    @Column(columnDefinition = "TEXT")
    private String exceptionMessage;

    private String exceptionType;

    private String status;

    @Column(columnDefinition = "TEXT")
    private String responseBody;

    @Column(columnDefinition = "TEXT")
    private String oldValues;

    @Column(columnDefinition = "TEXT")
    private String newValues;

    private String userIp;

    @CreationTimestamp
    private LocalDateTime createdAt;

    private LocalDateTime completedAt;
}
