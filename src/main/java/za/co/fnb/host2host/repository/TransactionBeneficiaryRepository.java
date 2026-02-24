package za.co.fnb.host2host.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;
import za.co.fnb.host2host.model.Transaction;
import za.co.fnb.host2host.model.TransactionBeneficiary;

import java.util.List;
import java.util.UUID;

@Repository
public interface TransactionBeneficiaryRepository extends JpaRepository<TransactionBeneficiary, UUID>, JpaSpecificationExecutor<TransactionBeneficiary> {
    List<TransactionBeneficiary> findByTransactionTransactionId(UUID transactionId);
}