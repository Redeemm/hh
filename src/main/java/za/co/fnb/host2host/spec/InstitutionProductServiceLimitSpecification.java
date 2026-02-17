package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.enums.InstitutionProductServiceLimitType;
import za.co.fnb.host2host.model.InstitutionProductServiceLimit;

public class InstitutionProductServiceLimitSpecification {

    public static Specification<InstitutionProductServiceLimit> hasInstitutionProductServiceId(Integer institutionProductServiceId) {
        return (root, query, criteriaBuilder) ->
                institutionProductServiceId == null ? null : criteriaBuilder.equal(root.get("institutionProductService").get("institutionProductServiceId"), institutionProductServiceId);
    }

    public static Specification<InstitutionProductServiceLimit> hasType(InstitutionProductServiceLimitType type) {
        return (root, query, criteriaBuilder) ->
                type == null ? null : criteriaBuilder.equal(root.get("type"), type);
    }
}
