package za.co.fnb.host2host.dto.audit;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;

@Schema(
        description = "Paginated API Response for Audit operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-16T10:30:00",
                  "data": [
                    {
                      "id": "123e4567-e89b-12d3-a456-426614174000",
                      "routeId": "getAllInstitutionsRoute",
                      "httpMethod": "GET",
                      "action": "Get All Institutions",
                      "page": "Institution",
                      "userId": "user123",
                      "status": "SUCCESS",
                      "executionTimeMs": 150,
                      "createdAt": "2026-01-15T08:00:00",
                      "completedAt": "2026-01-15T08:00:01"
                    }
                  ],
                  "pageSize": 10,
                  "totalElements": 100,
                  "totalPages": 10,
                  "currentPage": 0
                }
                """
)
public class AuditPaginatedApiResponse extends PaginatedApiResponse<AuditResponse> {
}