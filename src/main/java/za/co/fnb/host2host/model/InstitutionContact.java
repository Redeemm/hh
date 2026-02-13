package za.co.fnb.host2host.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import za.co.fnb.host2host.enums.InstitutionContactType;

import java.time.LocalDateTime;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "institution_contact")
public class InstitutionContact {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer institutionContactId;

    @ManyToOne
    @JoinColumn(name = "institution_id")
    private Institution institution;

    @Enumerated(EnumType.STRING)
    private InstitutionContactType type;

    private String value;
    private String label;

    private LocalDateTime createdAt;
    private LocalDateTime lastUpdated;
}
