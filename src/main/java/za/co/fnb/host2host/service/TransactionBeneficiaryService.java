package za.co.fnb.host2host.service;


import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.TransactionBeneficiary.AddTransactionBeneficiaryRequest;
import za.co.fnb.host2host.dto.TransactionBeneficiary.TransactionBeneficiaryResponse;
import za.co.fnb.host2host.dto.TransactionBeneficiary.UpdateTransactionBeneficiaryRequest;
import za.co.fnb.host2host.model.Transaction;
import za.co.fnb.host2host.model.TransactionBeneficiary;
import za.co.fnb.host2host.repository.TransactionBeneficiaryRepository;
import za.co.fnb.host2host.repository.TransactionRepository;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class TransactionBeneficiaryService {

    private final TransactionBeneficiaryRepository transactionBeneficiaryRepository;
    private final TransactionRepository transactionRepository;
    private final ModelMapper modelMapper;

    /* =====================================
                GET ALL
       ===================================== */
    public List<TransactionBeneficiaryResponse> findAll() {
        return transactionBeneficiaryRepository.findAll()
                .stream()
                .map(b -> modelMapper.map(b, TransactionBeneficiaryResponse.class))
                .toList();
    }

    /* =====================================
                CREATE BENEFICIARY
       ===================================== */
    public TransactionBeneficiaryResponse save(AddTransactionBeneficiaryRequest request) {

        Transaction transaction = transactionRepository.findById(request.getTransactionId())
                .orElseThrow(() ->
                        new EntityNotFoundException("Transaction not found with id: "
                                + request.getTransactionId()));

        TransactionBeneficiary beneficiary = TransactionBeneficiary.builder()
                .benAccountNo(request.getBenAccountNo())
                .benName(request.getBenName())
                .benBankName(request.getBenBankName())
                .benAccountCountry(request.getBenAccountCountry())
                .amount(request.getAmount())
                .bankName(request.getBankName())
                .bic(request.getBic())
                .reference(request.getReference())
                .transaction(transaction)   // VERY IMPORTANT
                .build();

        TransactionBeneficiary saved =
                transactionBeneficiaryRepository.save(beneficiary);

        return modelMapper.map(saved, TransactionBeneficiaryResponse.class);
    }

    /* =====================================
                UPDATE
       ===================================== */
    public TransactionBeneficiaryResponse update(UUID id,
                                                 UpdateTransactionBeneficiaryRequest request) {

        TransactionBeneficiary beneficiary = this.get(id);

        if (request.getBenAccountNo() != null)
            beneficiary.setBenAccountNo(request.getBenAccountNo());

        if (request.getBenName() != null)
            beneficiary.setBenName(request.getBenName());

        if (request.getBenBankName() != null)
            beneficiary.setBenBankName(request.getBenBankName());

        if (request.getBenAccountCountry() != null)
            beneficiary.setBenAccountCountry(request.getBenAccountCountry());

        if (request.getAmount() != null)
            beneficiary.setAmount(request.getAmount());

        if (request.getBankName() != null)
            beneficiary.setBankName(request.getBankName());

        if (request.getBic() != null)
            beneficiary.setBic(request.getBic());

        if (request.getReference() != null)
            beneficiary.setReference(request.getReference());

        TransactionBeneficiary updated =
                transactionBeneficiaryRepository.save(beneficiary);

        return modelMapper.map(updated,
                TransactionBeneficiaryResponse.class);
    }

    /* =====================================
                DELETE
       ===================================== */
    public void deleteById(UUID id) {
        transactionBeneficiaryRepository.deleteById(id);
    }

    /* =====================================
                GET ONE
       ===================================== */
    public TransactionBeneficiaryResponse getById(UUID id) {
        return modelMapper.map(this.get(id),
                TransactionBeneficiaryResponse.class);
    }

    /* =====================================
                GET BY TRANSACTION
       ===================================== */
    public List<TransactionBeneficiaryResponse> getByTransaction(UUID transactionId) {

        return transactionBeneficiaryRepository
                .findByTransactionTransactionId(transactionId)
                .stream()
                .map(b -> modelMapper.map(b,
                        TransactionBeneficiaryResponse.class))
                .toList();
    }

    /* =====================================
                INTERNAL GET
       ===================================== */
    private TransactionBeneficiary get(UUID id) {
        return transactionBeneficiaryRepository.findById(id)
                .orElseThrow(() ->
                        new EntityNotFoundException(
                                "TransactionBeneficiary not found with id: " + id));
    }
}
