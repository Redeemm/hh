package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Propagation;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.audit.AuditListParams;
import za.co.fnb.host2host.model.Audit;
import za.co.fnb.host2host.repository.AuditRepository;
import za.co.fnb.host2host.spec.AuditSpecification;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@Transactional
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;

    public List<Audit> findAll() {
        return auditRepository.findAll();
    }

    public List<Audit> findAll(AuditListParams params) {
        // Build specifications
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

        // Build pageable
        List<Audit> audits;
        if (params.getPage() != null && params.getLimit() != null) {
            Pageable pageable = PageRequest.of(
                    params.getPage(),
                    params.getLimit(),
                    Sort.by("createdAt").descending()
            );
            audits = auditRepository.findAll(spec, pageable).getContent();
        } else {
            audits = auditRepository.findAll(spec, Sort.by("createdAt").descending());
        }

        return audits;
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