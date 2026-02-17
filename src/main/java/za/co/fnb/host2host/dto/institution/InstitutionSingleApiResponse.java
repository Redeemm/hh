package za.co.fnb.host2host.dto.institution;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.Institution;

@Schema(
        description = "API Response for single Institution operation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-16T10:30:00",
                  "data": {
                    "institutionId": 1,
                    "name": "First National Bank",
                    "location": "Johannesburg",
                    "status": "ENABLED",
                    "createdAt": "2026-01-15T08:00:00",
                    "lastUpdated": "2026-02-10T14:20:00"
                  }
                }
                """
)
public class InstitutionSingleApiResponse extends ApiResponse<Institution> {
}
