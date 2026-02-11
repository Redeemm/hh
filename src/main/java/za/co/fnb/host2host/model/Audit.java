package za.co.fnb.host2host.model;

import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import jakarta.persistence.*;
import lombok.Builder;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UuidGenerator;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Builder
@Table(name = "audits")
public class Audit {

    @Id
    @UuidGenerator
    @GeneratedValue
    private UUID id;

    private String action;

    private String page;

    private String recordId;

    private String userId;

    private String userAgent;

    private String requestUrl;

    @Column(unique = true)
    private String xRequestId;

    private String xSrcApp;

    private String requestBody;

    private String responseBody;

    private String oldValues;

    private String newValues;

    private String userIp;

    @CreationTimestamp
    @Builder.Default
    private LocalDateTime createdAt = LocalDateTime.now();
}
