package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.Transaction.AddTransactionRequest;
import za.co.fnb.host2host.dto.Transaction.TransactionResponse;
import za.co.fnb.host2host.dto.Transaction.UpdateTransactionRequest;
import za.co.fnb.host2host.model.Transaction;
import za.co.fnb.host2host.model.TransactionBeneficiary;
import za.co.fnb.host2host.repository.TransactionBeneficiaryRepository;
import za.co.fnb.host2host.repository.TransactionRepository;

import java.util.List;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class TransactionService {
    private final TransactionRepository transactionRepository;
    private final TransactionBeneficiaryRepository transactionBeneficiaryRepository;
    private final ModelMapper modelMapper;

    public List<Transaction> findAll() {
        return transactionRepository.findAll().stream().map(t -> modelMapper.map(t, Transaction.class)).toList();
    }

    public TransactionResponse save(AddTransactionRequest request) {

        Transaction transaction = Transaction.builder()
                .externalTransactionId(request.getExternalTransactionId())
                .reference(request.getReference())
                .controlSum(request.getControlSum())
                .noOfTransactions(request.getNoOfTransactions())
//                .transactionStatus(request.getTransactionStatus())
                .remarks(request.getRemarks())
//                .payload(request.getPayload())
                .build();

        // If beneficiaries are passed in request
        if (request.getBeneficiaries() != null && !request.getBeneficiaries().isEmpty()) {

            List<TransactionBeneficiary> beneficiaries =
                    request.getBeneficiaries()
                            .stream()
                            .map(bReq -> {
                                TransactionBeneficiary beneficiary =
                                        modelMapper.map(bReq, TransactionBeneficiary.class);

                                beneficiary.setTransaction(transaction); // VERY IMPORTANT
                                return beneficiary;
                            })
                            .toList();

            transaction.setBeneficiaries(beneficiaries);
        }

        Transaction createdTransaction = transactionRepository.save(transaction);

        return modelMapper.map(createdTransaction, TransactionResponse.class);
    }

    public TransactionResponse update(UUID id, UpdateTransactionRequest request) {

        Transaction transaction = this.get(id);

        if (request.getControlSum() != null)
            transaction.setControlSum(request.getControlSum());

        if (request.getNoOfTransactions() != null)
            transaction.setNoOfTransactions(request.getNoOfTransactions());

//        if (request.getTransactionStatus() != null)
//            transaction.setTransactionStatus(request.getTransactionStatus());

        if (request.getRemarks() != null)
            transaction.setRemarks(request.getRemarks());

//        if (request.getPayload() != null)
//            transaction.setPayload(request.getPayload());

        Transaction updated = transactionRepository.save(transaction);

        return modelMapper.map(updated, TransactionResponse.class);
    }

    public void deleteById(UUID id) {
        transactionRepository.deleteById(id);
    }

    public TransactionResponse getById(UUID id) {
        Transaction transaction = this.get(id);
        return modelMapper.map(transaction, TransactionResponse.class);
    }

    private Transaction get(UUID id) {
        return transactionRepository.findById(id)
                .orElseThrow(()-> new EntityNotFoundException("Transaction not found with id: " + id));
    }
}
