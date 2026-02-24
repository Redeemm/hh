package za.co.fnb.host2host.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;


@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "transaction_beneficiary")
public class TransactionBeneficiary {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID beneficiaryId;

    @Column(name = "ben_account_no")
    private String benAccountNo;

    @Column(name = "ben_name")
    private String benName;

    @Column(name = "ben_bank_name")
    private String benBankName;

    @Column(name = "ben_account_country")
    private String benAccountCountry;

    private BigDecimal amount;

    @Column(name = "bank_name")
    private String bankName;

    private String bic;

    private String reference;

    @ManyToOne(fetch = FetchType.LAZY)
    @JsonBackReference
    @JoinColumn(name = "transaction_id", nullable = false)
    private Transaction transaction;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}