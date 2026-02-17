package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.model.UserRole;

public class UserRoleSpecification {

    public static Specification<UserRole> hasName(String name) {
        return (root, query, criteriaBuilder) ->
                name == null ? null : criteriaBuilder.equal(root.get("name"), name);
    }


    public static Specification<UserRole> hasGroupDn(String groupDn) {
        return (root, query, criteriaBuilder) ->
                groupDn == null ? null : criteriaBuilder.equal(root.get("groupDn"), groupDn);
    }

}
