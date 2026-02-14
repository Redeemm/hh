package za.co.fnb.host2host.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import za.co.fnb.host2host.enums.InstitutionProductServiceStatus;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "institution_product_service")
public class InstitutionProductService {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer institutionProductServiceId;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @ManyToOne
    @JoinColumn(name = "service_id")
    private ProductService service;

    @ManyToOne
    @JoinColumn(name = "product_id")
    private Product product;

    @OneToMany(mappedBy = "institutionProductService", cascade = CascadeType.ALL)
    private List<InstitutionProductServiceLimit> limit;

    @Enumerated(EnumType.STRING)
    private InstitutionProductServiceStatus status;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}
