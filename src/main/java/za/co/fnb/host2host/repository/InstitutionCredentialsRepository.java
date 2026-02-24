package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.InstitutionCredential;

import java.util.Optional;

@Repository
public interface InstitutionCredentialsRepository extends JpaRepository<InstitutionCredential, Integer>, JpaSpecificationExecutor<InstitutionCredential> {

    Optional<InstitutionCredential> findByInstitution_InstitutionId(Integer institutionId);

    Optional<InstitutionCredential> findByUsername(String username);
}
