package za.co.fnb.host2host.dto.institutionproductservicelimit;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.InstitutionProductServiceLimit;

import java.util.List;

@Schema(
        description = "API Response for InstitutionProductServiceLimit operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-16T10:30:00",
                  "data": [
                    {
                      "institutionProductServiceLimitId": 1,
                      "upperLimit": 100000.00,
                      "lowerLimit": 10.00,
                      "institutionProductService": {
                        "institutionProductServiceId": 1
                      },
                      "type": "DAILY",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ]
                }
                """
)
public class InstitutionProductServiceLimitApiResponse extends ApiResponse<List<InstitutionProductServiceLimit>> {
}
