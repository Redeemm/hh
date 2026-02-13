package za.co.fnb.host2host.service;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import za.co.fnb.host2host.dto.userRole.AddUserRoleRequest;
import za.co.fnb.host2host.model.UserRole;
import za.co.fnb.host2host.repository.UserRoleRepository;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserRoleService {

    private final UserRoleRepository userRoleRepository;

    public List<UserRole> findAll() {
        return userRoleRepository.findAll();
    }

    public Page<UserRole> findAll(Pageable pageable) {
        return userRoleRepository.findAll(pageable);
    }

    public Page<UserRole> findAll(Specification<UserRole> spec, Pageable pageable) {
        return userRoleRepository.findAll(spec, pageable);
    }

    public Optional<UserRole> findById(Integer id) {
        return userRoleRepository.findById(id);
    }

    @Transactional
    public UserRole save(AddUserRoleRequest role) {

        UserRole userRole = UserRole.builder()
                .name(role.getName())
                .groupDn(role.getGroupDn())
                .description(role.getDescription())
                .build();

        return userRoleRepository.save(userRole);
    }

    @Transactional
    public UserRole update(Integer id, UserRole userRole) {
        if (!userRoleRepository.existsById(id)) {
            throw new RuntimeException("UserRole not found with id: " + id);
        }
        return userRoleRepository.save(userRole);
    }

    @Transactional
    public void deleteById(Integer id) {
        userRoleRepository.deleteById(id);
    }

    public boolean existsById(Integer id) {
        return userRoleRepository.existsById(id);
    }
}