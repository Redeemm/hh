package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.enums.InstitutionProductServiceStatus;
import za.co.fnb.host2host.model.InstitutionProductService;

public class InstitutionProductServiceSpecification {

    public static Specification<InstitutionProductService> hasInstitutionId(Integer institutionId) {
        return (root, query, criteriaBuilder) ->
                institutionId == null ? null : criteriaBuilder.equal(root.get("institution").get("institutionId"), institutionId);
    }

    public static Specification<InstitutionProductService> hasServiceId(Integer serviceId) {
        return (root, query, criteriaBuilder) ->
                serviceId == null ? null : criteriaBuilder.equal(root.get("service").get("serviceId"), serviceId);
    }

    public static Specification<InstitutionProductService> hasProductId(Integer productId) {
        return (root, query, criteriaBuilder) ->
                productId == null ? null : criteriaBuilder.equal(root.get("service").get("product").get("productId"), productId);
    }

    public static Specification<InstitutionProductService> hasStatus(InstitutionProductServiceStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }
}
