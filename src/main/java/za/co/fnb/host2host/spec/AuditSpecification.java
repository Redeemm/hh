package za.co.fnb.host2host.spec;

import org.springframework.data.jpa.domain.Specification;
import za.co.fnb.host2host.model.Audit;

import java.time.LocalDateTime;

public class AuditSpecification {

    public static Specification<Audit> hasRouteId(String routeId) {
        return (root, query, criteriaBuilder) ->
                routeId == null ? null : criteriaBuilder.equal(root.get("routeId"), routeId);
    }

    public static Specification<Audit> hasHttpMethod(String httpMethod) {
        return (root, query, criteriaBuilder) ->
                httpMethod == null ? null : criteriaBuilder.equal(root.get("httpMethod"), httpMethod);
    }

    public static Specification<Audit> hasAction(String action) {
        return (root, query, criteriaBuilder) ->
                action == null ? null : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("action")),
                        "%" + action.toLowerCase() + "%"
                );
    }

    public static Specification<Audit> hasPage(String page) {
        return (root, query, criteriaBuilder) ->
                page == null ? null : criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("page")),
                        "%" + page.toLowerCase() + "%"
                );
    }

    public static Specification<Audit> hasUserId(String userId) {
        return (root, query, criteriaBuilder) ->
                userId == null ? null : criteriaBuilder.equal(root.get("userId"), userId);
    }

    public static Specification<Audit> hasInstitutionId(Integer institutionId) {
        return (root, query, criteriaBuilder) ->
                institutionId == null ? null : criteriaBuilder.equal(root.get("institutionId"), institutionId);
    }

    public static Specification<Audit> hasStatus(String status) {
        return (root, query, criteriaBuilder) ->
                status == null ? null : criteriaBuilder.equal(root.get("status"), status);
    }

    public static Specification<Audit> hasXRequestId(String xRequestId) {
        return (root, query, criteriaBuilder) ->
                xRequestId == null ? null : criteriaBuilder.equal(root.get("xRequestId"), xRequestId);
    }

    public static Specification<Audit> hasUserIp(String userIp) {
        return (root, query, criteriaBuilder) ->
                userIp == null ? null : criteriaBuilder.equal(root.get("userIp"), userIp);
    }

    public static Specification<Audit> createdBetween(LocalDateTime startDate, LocalDateTime endDate) {
        return (root, query, criteriaBuilder) -> {
            if (startDate == null && endDate == null) {
                return null;
            }
            if (startDate != null && endDate != null) {
                return criteriaBuilder.between(root.get("createdAt"), startDate, endDate);
            }
            if (startDate != null) {
                return criteriaBuilder.greaterThanOrEqualTo(root.get("createdAt"), startDate);
            }
            return criteriaBuilder.lessThanOrEqualTo(root.get("createdAt"), endDate);
        };
    }

    public static Specification<Audit> searchByKeyword(String search) {
        return (root, query, criteriaBuilder) -> {
            if (search == null || search.trim().isEmpty()) {
                return null;
            }
            String likePattern = "%" + search.toLowerCase() + "%";
            return criteriaBuilder.or(
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("routeId")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("action")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("page")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("userId")), likePattern),
                    criteriaBuilder.like(criteriaBuilder.lower(root.get("userIp")), likePattern)
            );
        };
    }
}
