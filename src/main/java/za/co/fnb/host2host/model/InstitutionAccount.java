package za.co.fnb.host2host.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import za.co.fnb.host2host.enums.InstitutionCurrency;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "institution_account")
public class InstitutionAccount {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer institutionAccountId;

    private String name;

    private String label;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @Column(unique = true)
    private String accountNumber;

    @Enumerated(EnumType.STRING)
    private InstitutionCurrency currency;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}
