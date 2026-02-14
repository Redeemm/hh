package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.InstitutionProductService;

@Repository
public interface InstitutionProductServiceRepository extends JpaRepository<InstitutionProductService, Integer>, JpaSpecificationExecutor<InstitutionProductService> {
}
