package za.co.fnb.host2host.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "institution_credentials")
public class InstitutionCredentials {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer institutionCredentialId;

    private String username;

    private String password;

    private String apiKey;

    private Boolean isApiKeyEnabled;

    @OneToOne
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @CreationTimestamp
    private LocalDateTime createdAt;

    @UpdateTimestamp
    private LocalDateTime lastUpdated;

    private Integer version;
}

