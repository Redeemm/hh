package model;

import enums.InstitutionStatus;
import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.util.List;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "institutions")
public class Institution {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer institutionId;

    private String name;

    @Enumerated(EnumType.STRING)
    private InstitutionStatus status;

    @OneToMany(mappedBy = "institution")
    private List<Transaction> transactions;

    @OneToMany(mappedBy = "institution")
    private List<InstitutionAccount> accounts;

    @OneToMany(mappedBy = "institution")
    private List<InstitutionContact> contacts;

    @OneToMany(mappedBy = "institution")
    private List<InstitutionProductService> institutionProductServices;

    @OneToOne(mappedBy = "institution", cascade = CascadeType.ALL)
    private InstitutionCredentials credentials;

    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;
}
