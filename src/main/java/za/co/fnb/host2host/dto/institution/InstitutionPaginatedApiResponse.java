package za.co.fnb.host2host.dto.institution;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.model.Institution;

import java.util.List;

@Schema(
        description = "Paginated API Response for Institution operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-16T10:30:00",
                  "data": [
                    {
                      "institutionId": 1,
                      "name": "First National Bank",
                      "location": "Johannesburg",
                      "status": "ENABLED",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    },
                    {
                      "institutionId": 2,
                      "name": "Standard Bank",
                      "location": "Cape Town",
                      "status": "ENABLED",
                      "createdAt": "2026-01-20T09:30:00",
                      "lastUpdated": "2026-02-12T11:45:00"
                    }
                  ],
                  "pageSize": 10,
                  "totalElements": 25,
                  "totalPages": 3,
                  "currentPage": 0
                }
                """
)
public class InstitutionPaginatedApiResponse extends PaginatedApiResponse<InstitutionResponse> {
}
