package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.dto.institution.AddInstitutionRequest;
import za.co.fnb.host2host.dto.institution.InstitutionListParams;
import za.co.fnb.host2host.dto.institution.InstitutionResponse;
import za.co.fnb.host2host.dto.institution.UpdateInstitutionRequest;
import za.co.fnb.host2host.model.Institution;
import za.co.fnb.host2host.repository.InstitutionRepository;
import za.co.fnb.host2host.spec.InstitutionSpecification;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInPaginatedResponse;
import static za.co.fnb.camp.core.utils.Utils.calculatePageNumber;
import static za.co.fnb.camp.core.utils.Utils.calculatePageSize;

@Service
@Transactional
@RequiredArgsConstructor
public class InstitutionService {

    private final InstitutionRepository institutionRepository;
    private final ModelMapper modelMapper;

    public PaginatedApiResponse<InstitutionResponse> findAll(InstitutionListParams params) {

        Specification<Institution> spec = InstitutionSpecification.searchByKeyword(params.getSearch())
                .and(InstitutionSpecification.hasName(params.getName()))
                .and(InstitutionSpecification.hasLocation(params.getLocation()))
                .and(InstitutionSpecification.hasStatus(params.getStatus()));

        int pageNum = calculatePageNumber(params.getPage());
        int pageSize = calculatePageSize(params.getLimit());

        var result = institutionRepository.findAll(
                spec,
                PageRequest.of(pageNum, pageSize, Sort.by("institutionId").descending())
        );

        var institutionResponse = result.getContent().stream()
                .map(institution -> modelMapper.map(institution, InstitutionResponse.class))
                .toList();

        return wrapInPaginatedResponse(
                "SUCCESS",
                (int) result.getTotalElements(),
                institutionResponse,
                (int) result.getTotalElements(),
                pageSize,
                result.getTotalPages(),
                pageNum
        );
    }

    public InstitutionResponse save(AddInstitutionRequest request) {

        Institution institution = Institution.builder()
                .name(request.getName())
                .location(request.getLocation())
                .build();

        var createdInstitution = institutionRepository.save(institution);

        return modelMapper.map(createdInstitution, InstitutionResponse.class);
    }

    public InstitutionResponse update(Integer id, UpdateInstitutionRequest request) {
        Institution institution = this.get(id);

        if(request.getName() != null) institution.setName(request.getName());
        if(request.getLocation() != null) institution.setLocation(request.getLocation());
        if(request.getStatus() != null) institution.setStatus(request.getStatus());

        return modelMapper.map(institution, InstitutionResponse.class);
    }

    public InstitutionResponse getById(Integer id) {
        Institution institution = this.get(id);
        return modelMapper.map(institution, InstitutionResponse.class);
    }

    private Institution get(Integer id) {
        return institutionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Institution not found with id: " + id));
    }
}
