package za.co.fnb.host2host.dto.institutionproductservice;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.InstitutionProductService;

import java.util.List;

@Schema(
        description = "API Response for InstitutionProductService operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-16T10:30:00",
                  "data": [
                    {
                      "institutionProductServiceId": 1,
                      "institution": {
                        "institutionId": 1,
                        "name": "First National Bank"
                      },
                      "service": {
                        "serviceId": 1,
                        "name": "Payment Service"
                      },
                      "product": {
                        "productId": 1,
                        "name": "Savings Account"
                      },
                      "status": "ENABLED",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ]
                }
                """
)
public class InstitutionProductServiceApiResponse extends ApiResponse<List<InstitutionProductService>> {
}
