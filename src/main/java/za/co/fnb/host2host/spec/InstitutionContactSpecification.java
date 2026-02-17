package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.enums.InstitutionContactType;
import za.co.fnb.host2host.model.InstitutionContact;

public class InstitutionContactSpecification {

    public static Specification<InstitutionContact> hasInstitutionId(Integer institutionId) {
        return (root, query, criteriaBuilder) ->
                institutionId == null ? null : criteriaBuilder.equal(root.get("institution").get("institutionId"), institutionId);
    }

    public static Specification<InstitutionContact> hasType(InstitutionContactType type) {
        return (root, query, criteriaBuilder) ->
                type == null ? null : criteriaBuilder.equal(root.get("type"), type);
    }

    public static Specification<InstitutionContact> hasLabel(String label) {
        return (root, query, criteriaBuilder) ->
                label == null ? null : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("label")),
                        "%" + label.toLowerCase() + "%"
                );
    }

    public static Specification<InstitutionContact> searchByKeyword(String search) {
        return (root, query, criteriaBuilder) -> {
            if (search == null || search.trim().isEmpty()) {
                return null;
            }
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("value")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("label")), likePattern)
            );
        };
    }
}
