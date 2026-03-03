package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.InstitutionContact;

@Repository
public interface InstitutionContactRepository extends JpaRepository<InstitutionContact, Integer>, JpaSpecificationExecutor<InstitutionContact> {

    boolean existsByValue(String value);
}
