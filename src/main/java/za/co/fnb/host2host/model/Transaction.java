package za.co.fnb.host2host.model;

import com.fasterxml.jackson.annotation.JsonBackReference;
import com.fasterxml.jackson.annotation.JsonManagedReference;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import za.co.fnb.host2host.enums.TransactionStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "transactions")
public class Transaction {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID transactionId;

    @Column(name = "external_transaction_id")
    private String externalTransactionId;

    private String reference;

    @Column(name = "control_sum")
    private BigDecimal controlSum;

    @Column(name = "no_of_transactions")
    private long noOfTransactions;

//    @ManyToOne
//    @JoinColumn(name = "debit_account")
//    private InstitutionAccount debitAccount;

    @JsonManagedReference
    @OneToMany(mappedBy = "transaction", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<TransactionBeneficiary> beneficiaries = new ArrayList<>();

    @ManyToOne
    @JoinColumn(name = "institutionAccountId")
    private InstitutionAccount account;

    @Enumerated(EnumType.STRING)
    private TransactionStatus transactionStatus;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @Column(columnDefinition = "TEXT")
    private String payload;

    private String remarks;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdated;
}
