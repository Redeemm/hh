package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.hibernate.service.spi.ServiceException;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.institutionaccount.AddInstitutionAccountRequest;
import za.co.fnb.host2host.dto.institutionaccount.InstitutionAccountListParams;
import za.co.fnb.host2host.dto.institutionaccount.InstitutionAccountResponse;
import za.co.fnb.host2host.dto.institutionaccount.UpdateInstitutionAccountRequest;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.model.InstitutionAccount;
import za.co.fnb.host2host.repository.InstitutionAccountRepository;
import za.co.fnb.host2host.repository.InstitutionRepository;
import za.co.fnb.host2host.spec.InstitutionAccountSpecification;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InstitutionAccountService {

    private final InstitutionAccountRepository institutionAccountRepository;
    private final InstitutionRepository institutionRepository;
    private final ModelMapper modelMapper;

    public List<InstitutionAccountResponse> findAll(InstitutionAccountListParams params) {

        Specification<InstitutionAccount> spec = InstitutionAccountSpecification.searchByKeyword(params.getSearch())
                .and(InstitutionAccountSpecification.hasInstitutionId(params.getInstitutionId()))
                .and(InstitutionAccountSpecification.hasCurrency(params.getCurrency()))
                .and(InstitutionAccountSpecification.hasLabel(params.getLabel()));


        List<InstitutionAccount> accounts;
        if (params.getPage() != null && params.getLimit() != null) {
            Pageable pageable = PageRequest.of(
                    params.getPage(),
                    params.getLimit(),
                    Sort.by("institutionAccountId").descending()
            );
            accounts = institutionAccountRepository.findAll(spec, pageable).getContent();
        } else {
            accounts = institutionAccountRepository.findAll(spec, Sort.by("institutionAccountId").descending());
        }

        return accounts.stream()
                .map(account -> modelMapper.map(account, InstitutionAccountResponse.class))
                .toList();
    }

    public InstitutionAccountResponse save(AddInstitutionAccountRequest request) {
        if (institutionAccountRepository.existsByAccountNumber(request.getAccountNumber())) {
            throw new ServiceException("Account number '" + request.getAccountNumber() + "' already exists");
        }

        Institution institution = institutionRepository.findById(request.getInstitutionId())
                .orElseThrow(() -> new RuntimeException("Institution not found with id: " + request.getInstitutionId()));

        InstitutionAccount institutionAccount = InstitutionAccount.builder()
                .label(request.getLabel())
                .institution(institution)
                .accountNumber(request.getAccountNumber())
                .currency(request.getCurrency())
                .build();

        var createdAccount = institutionAccountRepository.save(institutionAccount);

        return modelMapper.map(createdAccount, InstitutionAccountResponse.class);
    }

    public InstitutionAccountResponse update(Integer id, UpdateInstitutionAccountRequest request) {
        InstitutionAccount institutionAccount = this.get(id);

        if (request.getAccountNumber() != null) {
            if(institutionAccountRepository.existsByAccountNumber(request.getAccountNumber())){
                throw new ServiceException("Account number '" + request.getAccountNumber() + "' already exists");

            }
            institutionAccount.setAccountNumber(request.getAccountNumber());
        }
        if(request.getLabel() != null) institutionAccount.setLabel(request.getLabel());
        if(request.getInstitutionId() != null) {
            Institution institution = institutionRepository.findById(request.getInstitutionId())
                    .orElseThrow(() -> new RuntimeException("Institution not found with id: " + request.getInstitutionId()));
            institutionAccount.setInstitution(institution);
        }
        if(request.getCurrency() != null) institutionAccount.setCurrency(request.getCurrency());

        return modelMapper.map(institutionAccount, InstitutionAccountResponse.class);
    }

    public InstitutionAccountResponse getByAccountNumber(String accountNumber) {
        InstitutionAccount institutionAccount = institutionAccountRepository.findByAccountNumber(accountNumber)
                .orElseThrow(() -> new EntityNotFoundException("InstitutionAccount not found with account number: " + accountNumber));
        return modelMapper.map(institutionAccount, InstitutionAccountResponse.class);
    }

    private InstitutionAccount get(Integer id) {
        return institutionAccountRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InstitutionAccount not found with id: " + id));
    }
}
