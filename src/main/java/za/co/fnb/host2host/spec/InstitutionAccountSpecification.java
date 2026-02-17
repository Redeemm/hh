package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.enums.InstitutionCurrency;
import za.co.fnb.host2host.model.InstitutionAccount;

public class InstitutionAccountSpecification {

    public static Specification<InstitutionAccount> hasInstitutionId(Integer institutionId) {
        return (root, query, criteriaBuilder) ->
                institutionId == null ? null : criteriaBuilder.equal(root.get("institution").get("institutionId"), institutionId);
    }

    public static Specification<InstitutionAccount> hasCurrency(InstitutionCurrency currency) {
        return (root, query, criteriaBuilder) ->
                currency == null ? null : criteriaBuilder.equal(root.get("currency"), currency);
    }

    public static Specification<InstitutionAccount> hasLabel(String label) {
        return (root, query, criteriaBuilder) ->
                label == null ? null : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("label")),
                        "%" + label.toLowerCase() + "%"
                );
    }

    public static Specification<InstitutionAccount> searchByKeyword(String search) {
        return (root, query, criteriaBuilder) -> {
            if (search == null || search.trim().isEmpty()) {
                return null;
            }
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("accountNumber")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("label")), likePattern)
            );
        };
    }
}
