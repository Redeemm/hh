package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.InstitutionAccount;

import java.util.Optional;

@Repository
public interface InstitutionAccountRepository extends JpaRepository<InstitutionAccount, Integer>, JpaSpecificationExecutor<InstitutionAccount> {

    Optional<InstitutionAccount> findByAccountNumber(String accountNumber);

    boolean existsByAccountNumber(String accountNumber);
}
