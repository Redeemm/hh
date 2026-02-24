package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.enums.ProductStatus;
import za.co.fnb.host2host.model.Product;

public class ProductSpecification {

    public static Specification<Product> hasName(String name) {
        return (root, query, criteriaBuilder) ->
                name == null ? null : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + name.toLowerCase() + "%"
                );
    }

    public static Specification<Product> hasCode(String code) {
        return (root, query, criteriaBuilder) ->
                code == null ? null : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("code")),
                        "%" + code.toLowerCase() + "%"
                );
    }

    public static Specification<Product> hasStatus(ProductStatus status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Product> hasTypeId(Integer typeId) {
        return (root, query, criteriaBuilder) ->
                typeId == null ? null : criteriaBuilder.equal(root.get("type").get("productTypeId"), typeId);
    }

    public static Specification<Product> searchByKeyword(String search) {
        return (root, query, criteriaBuilder) -> {
            if (search == null || search.trim().isEmpty()) {
                return null;
            }
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("name")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("code")), likePattern)
            );
        };
    }
}