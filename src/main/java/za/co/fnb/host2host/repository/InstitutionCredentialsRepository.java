package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.InstitutionCredentials;

@Repository
public interface InstitutionCredentialsRepository extends JpaRepository<InstitutionCredentials, Integer>, JpaSpecificationExecutor<InstitutionCredentials> {
}
