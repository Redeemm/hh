package za.co.fnb.host2host.dto.institutionaccount;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.InstitutionAccount;

import java.util.List;

@Schema(
        description = "API Response for InstitutionAccount operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-16T10:30:00",
                  "data": [
                    {
                      "institutionAccountId": 1,
                      "label": "Primary Settlement Account",
                      "institution": {
                        "institutionId": 1,
                        "name": "First National Bank"
                      },
                      "accountNumber": "62123456789",
                      "currency": "ZAR",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ]
                }
                """
)
public class InstitutionAccountApiResponse extends ApiResponse<List<InstitutionAccount>> {
}
