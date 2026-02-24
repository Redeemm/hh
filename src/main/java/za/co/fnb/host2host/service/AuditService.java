package za.co.fnb.host2host.service;

import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.dto.audit.AuditListParams;
import za.co.fnb.host2host.dto.audit.AuditResponse;
import za.co.fnb.host2host.model.Audit;
import za.co.fnb.host2host.repository.AuditRepository;
import za.co.fnb.host2host.spec.AuditSpecification;

import java.util.UUID;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInPaginatedResponse;
import static za.co.fnb.camp.core.utils.Utils.calculatePageNumber;
import static za.co.fnb.camp.core.utils.Utils.calculatePageSize;

@Service
@Transactional
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;
    private final ModelMapper modelMapper;

    public PaginatedApiResponse<AuditResponse> list(AuditListParams params) {
        Specification<Audit> spec = AuditSpecification.searchByKeyword(params.getSearch())
                .and(AuditSpecification.hasRouteId(params.getRouteId()))
                .and(AuditSpecification.hasHttpMethod(params.getHttpMethod()))
                .and(AuditSpecification.hasAction(params.getAction()))
                .and(AuditSpecification.hasPage(params.getPageName()))
                .and(AuditSpecification.hasUserId(params.getUserId()))
                .and(AuditSpecification.hasInstitutionId(params.getInstitutionId()))
                .and(AuditSpecification.hasStatus(params.getStatus()))
                .and(AuditSpecification.hasXRequestId(params.getXRequestId()))
                .and(AuditSpecification.hasUserIp(params.getUserIp()))
                .and(AuditSpecification.createdBetween(params.getStartDate(), params.getEndDate()));

        int pageNum = calculatePageNumber(params.getPage());
        int pageSize = calculatePageSize(params.getLimit());

        var result = auditRepository.findAll(spec, PageRequest.of(pageNum, pageSize, Sort.by("createdAt").descending()));

        var auditResponses = result.getContent().stream()
                .map(audit -> modelMapper.map(audit, AuditResponse.class))
                .toList();

        return wrapInPaginatedResponse(
                "SUCCESS",
                (int) result.getTotalElements(),
                auditResponses,
                (int) result.getTotalElements(),
                pageSize,
                result.getTotalPages(),
                pageNum
        );
    }

    public AuditResponse findById(UUID id) {
        Audit audit = auditRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Audit not found with id: " + id));
        return modelMapper.map(audit, AuditResponse.class);
    }

    @Async("auditExecutor")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void save(Audit audit) {
        auditRepository.save(audit);
    }

}