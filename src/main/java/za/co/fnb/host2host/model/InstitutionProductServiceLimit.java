package za.co.fnb.host2host.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import za.co.fnb.host2host.enums.InstitutionProductServiceLimitType;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "institution_product_service_limit")
public class InstitutionProductServiceLimit {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer institutionProductServiceLimitId;

    private BigDecimal upperLimit;
    private BigDecimal lowerLimit;

    @ManyToOne
    @JoinColumn(name = "institution_product_service_id")
    private InstitutionProductService institutionProductService;

    @Enumerated(EnumType.STRING)
    private InstitutionProductServiceLimitType type;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}
