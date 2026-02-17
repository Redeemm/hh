package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.institutionproductservicelimit.AddInstitutionProductServiceLimitRequest;
import za.co.fnb.host2host.dto.institutionproductservicelimit.InstitutionProductServiceLimitListParams;
import za.co.fnb.host2host.dto.institutionproductservicelimit.InstitutionProductServiceLimitResponse;
import za.co.fnb.host2host.dto.institutionproductservicelimit.UpdateInstitutionProductServiceLimitRequest;
import za.co.fnb.host2host.model.InstitutionProductService;
import za.co.fnb.host2host.model.InstitutionProductServiceLimit;
import za.co.fnb.host2host.repository.InstitutionProductServiceLimitRepository;
import za.co.fnb.host2host.repository.InstitutionProductServiceRepository;
import za.co.fnb.host2host.spec.InstitutionProductServiceLimitSpecification;

import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class InstitutionProductServiceLimitService {

    private final InstitutionProductServiceLimitRepository institutionProductServiceLimitRepository;
    private final InstitutionProductServiceRepository institutionProductServiceRepository;
    private final ModelMapper modelMapper;

    public List<InstitutionProductServiceLimitResponse> findAll(InstitutionProductServiceLimitListParams params) {
        // Build specifications
        Specification<InstitutionProductServiceLimit> spec = InstitutionProductServiceLimitSpecification.hasInstitutionProductServiceId(params.getInstitutionProductServiceId())
                .and(InstitutionProductServiceLimitSpecification.hasType(params.getType()));

        // Build pageable
        List<InstitutionProductServiceLimit> limits;
        if (params.getPage() != null && params.getLimit() != null) {
            Pageable pageable = PageRequest.of(
                    params.getPage(),
                    params.getLimit(),
                    Sort.by("institutionProductServiceLimitId").descending()
            );
            limits = institutionProductServiceLimitRepository.findAll(spec, pageable).getContent();
        } else {
            limits = institutionProductServiceLimitRepository.findAll(spec, Sort.by("institutionProductServiceLimitId").descending());
        }

        return limits.stream()
                .map(limit -> modelMapper.map(limit, InstitutionProductServiceLimitResponse.class))
                .toList();
    }

    public InstitutionProductServiceLimitResponse save(AddInstitutionProductServiceLimitRequest request) {
        InstitutionProductService institutionProductService = institutionProductServiceRepository.findById(request.getInstitutionProductServiceId())
                .orElseThrow(() -> new RuntimeException("InstitutionProductService not found with id: " + request.getInstitutionProductServiceId()));

        InstitutionProductServiceLimit limit = InstitutionProductServiceLimit.builder()
                .upperLimit(request.getUpperLimit())
                .lowerLimit(request.getLowerLimit())
                .institutionProductService(institutionProductService)
                .type(request.getType())
                .build();

        var created = institutionProductServiceLimitRepository.save(limit);

        return modelMapper.map(created, InstitutionProductServiceLimitResponse.class);
    }

    public InstitutionProductServiceLimitResponse update(Integer id, UpdateInstitutionProductServiceLimitRequest request) {
        InstitutionProductServiceLimit limit = this.get(id);

        if (request.getUpperLimit() != null) limit.setUpperLimit(request.getUpperLimit());
        if (request.getLowerLimit() != null) limit.setLowerLimit(request.getLowerLimit());
        if (request.getInstitutionProductServiceId() != null) {
            InstitutionProductService institutionProductService = institutionProductServiceRepository.findById(request.getInstitutionProductServiceId())
                    .orElseThrow(() -> new RuntimeException("InstitutionProductService not found with id: " + request.getInstitutionProductServiceId()));
            limit.setInstitutionProductService(institutionProductService);
        }
        if (request.getType() != null) limit.setType(request.getType());

        return modelMapper.map(limit, InstitutionProductServiceLimitResponse.class);
    }

    public InstitutionProductServiceLimitResponse getById(Integer id) {
        InstitutionProductServiceLimit limit = this.get(id);
        return modelMapper.map(limit, InstitutionProductServiceLimitResponse.class);
    }

    private InstitutionProductServiceLimit get(Integer id) {
        return institutionProductServiceLimitRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("InstitutionProductServiceLimit not found with id: " + id));
    }
}
