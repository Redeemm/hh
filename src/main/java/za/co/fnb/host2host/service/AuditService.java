package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.model.Audit;
import za.co.fnb.host2host.repository.AuditRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuditService {

    private final AuditRepository auditRepository;

    public List<Audit> findAll() {
        return auditRepository.findAll();
    }

    public Page<Audit> findAll(Pageable pageable) {
        return auditRepository.findAll(pageable);
    }

    public Page<Audit> findAll(Specification<Audit> spec, Pageable pageable) {
        return auditRepository.findAll(spec, pageable);
    }

    public Optional<Audit> findById(UUID id) {
        return auditRepository.findById(id);
    }

    @Async("auditExecutor")
    @Transactional
    public void save(Audit audit) {
        auditRepository.save(audit);
    }

    @Transactional
    public Audit update(UUID id, Audit audit) {
        if (!auditRepository.existsById(id)) {
            throw new RuntimeException("Audit not found with id: " + id);
        }
        return auditRepository.save(audit);
    }

    @Transactional
    public void deleteById(UUID id) {
        auditRepository.deleteById(id);
    }

    public boolean existsById(UUID id) {
        return auditRepository.existsById(id);
    }
}