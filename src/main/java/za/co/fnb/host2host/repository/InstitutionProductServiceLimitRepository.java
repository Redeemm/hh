package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.InstitutionProductServiceLimit;

@Repository
public interface InstitutionProductServiceLimitRepository extends JpaRepository<InstitutionProductServiceLimit, Integer>, JpaSpecificationExecutor<InstitutionProductServiceLimit> {
}
