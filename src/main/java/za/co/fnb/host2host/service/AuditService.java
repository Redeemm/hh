package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.dto.audit.AuditListParams;
import za.co.fnb.host2host.model.Audit;
import za.co.fnb.host2host.repository.AuditRepository;
import za.co.fnb.host2host.spec.AuditSpecification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import static za.co.fnb.camp.core.utils.ApiResponseUtil.wrapInPaginatedResponse;
import static za.co.fnb.camp.core.utils.Utils.calculatePageNumber;
import static za.co.fnb.camp.core.utils.Utils.calculatePageSize;

@Service
@Transactional
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;

    public List<Audit> findAll() {
        return auditRepository.findAll();
    }

    public PaginatedApiResponse<Audit> findAll(AuditListParams params) {
        Specification<Audit> spec = AuditSpecification.searchByKeyword(params.getSearch())
                .and(AuditSpecification.hasRouteId(params.getRouteId()))
                .and(AuditSpecification.hasHttpMethod(params.getHttpMethod()))
                .and(AuditSpecification.hasAction(params.getAction()))
                .and(AuditSpecification.hasPage(params.getPageName()))
                .and(AuditSpecification.hasUserId(params.getUserId()))
                .and(AuditSpecification.hasStatus(params.getStatus()))
                .and(AuditSpecification.hasXRequestId(params.getXRequestId()))
                .and(AuditSpecification.hasUserIp(params.getUserIp()))
                .and(AuditSpecification.createdBetween(params.getStartDate(), params.getEndDate()));

        int pageNum = calculatePageNumber(params.getPage());
        int pageSize = calculatePageSize(params.getLimit());

        var result = auditRepository.findAll(spec, PageRequest.of(pageNum, pageSize, Sort.by("createdAt").descending()));

        return wrapInPaginatedResponse(
                "SUCCESS",
                (int) result.getTotalElements(),
                result.getContent(),
                (int) result.getTotalElements(),
                pageSize,
                result.getTotalPages(),
                pageNum
        );
    }

    public Optional<Audit> findById(UUID id) {
        return auditRepository.findById(id);
    }

    @Async("auditExecutor")
    @Transactional(propagation = Propagation.REQUIRES_NEW)
    public void save(Audit audit) {
        auditRepository.save(audit);
    }

    public Audit update(UUID id, Audit audit) {
        if (!auditRepository.existsById(id)) {
            throw new RuntimeException("Audit not found with id: " + id);
        }
        return auditRepository.save(audit);
    }

    public void deleteById(UUID id) {
        auditRepository.deleteById(id);
    }

    public boolean existsById(UUID id) {
        return auditRepository.existsById(id);
    }
}