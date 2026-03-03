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
import za.co.fnb.host2host.dto.institutioncontact.AddInstitutionContactRequest;
import za.co.fnb.host2host.dto.institutioncontact.InstitutionContactListParams;
import za.co.fnb.host2host.dto.institutioncontact.InstitutionContactResponse;
import za.co.fnb.host2host.dto.institutioncontact.UpdateInstitutionContactRequest;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.model.InstitutionContact;
import za.co.fnb.host2host.repository.InstitutionContactRepository;
import za.co.fnb.host2host.repository.InstitutionRepository;
import za.co.fnb.host2host.spec.InstitutionContactSpecification;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InstitutionContactService {

    private final InstitutionContactRepository institutionContactRepository;
    private final InstitutionRepository institutionRepository;
    private final ModelMapper modelMapper;

    public List<InstitutionContactResponse> findAll(InstitutionContactListParams params) {
        // Build specifications
        Specification<InstitutionContact> spec = InstitutionContactSpecification.searchByKeyword(params.getSearch())
                .and(InstitutionContactSpecification.hasInstitutionId(params.getInstitutionId()))
                .and(InstitutionContactSpecification.hasType(params.getType()))
                .and(InstitutionContactSpecification.hasLabel(params.getLabel()));

        // Build pageable
        List<InstitutionContact> contacts;
        if (params.getPage() != null && params.getLimit() != null) {
            Pageable pageable = PageRequest.of(
                    params.getPage(),
                    params.getLimit(),
                    Sort.by("institutionContactId").descending()
            );
            contacts = institutionContactRepository.findAll(spec, pageable).getContent();
        } else {
            contacts = institutionContactRepository.findAll(spec, Sort.by("institutionContactId").descending());
        }

        return contacts.stream()
                .map(contact -> modelMapper.map(contact, InstitutionContactResponse.class))
                .toList();
    }

    public InstitutionContactResponse save(AddInstitutionContactRequest request) {

        if (institutionContactRepository.existsByValue(request.getValue())) {
            throw new ServiceException("Contact value '" + request.getValue() + "' already exists");
        }

        Institution institution = institutionRepository.findById(request.getInstitutionId())
                .orElseThrow(() -> new RuntimeException("Institution not found with id: " + request.getInstitutionId()));

        InstitutionContact institutionContact = InstitutionContact.builder()
                .institution(institution)
                .type(request.getType())
                .value(request.getValue())
                .label(request.getLabel())
                .build();

        var createdContact = institutionContactRepository.save(institutionContact);

        return modelMapper.map(createdContact, InstitutionContactResponse.class);
    }

    public InstitutionContactResponse update(Integer id, UpdateInstitutionContactRequest request) {
        InstitutionContact institutionContact = this.get(id);

        if(request.getInstitutionId() != null) {
            Institution institution = institutionRepository.findById(request.getInstitutionId())
                    .orElseThrow(() -> new RuntimeException("Institution not found with id: " + request.getInstitutionId()));
            institutionContact.setInstitution(institution);
        }
        if(request.getType() != null) institutionContact.setType(request.getType());
        if(request.getValue() != null) institutionContact.setValue(request.getValue());
        if(request.getLabel() != null) institutionContact.setLabel(request.getLabel());

        return modelMapper.map(institutionContact, InstitutionContactResponse.class);
    }

    public InstitutionContactResponse getById(Integer id) {
        InstitutionContact institutionContact = this.get(id);
        return modelMapper.map(institutionContact, InstitutionContactResponse.class);
    }

    private InstitutionContact get(Integer id) {
        return institutionContactRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InstitutionContact not found with id: " + id));
    }
}
