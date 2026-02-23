package za.co.fnb.host2host.dto.institutioncredentials;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;

@Schema(
        description = "API Response for institution token generation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-18T10:30:00",
                  "data": {
                    "token": "eyJhbGciOiJIUzI1NiJ9...",
                    "username": "fnb_user",
                    "institutionId": 1,
                    "expiresAt": "2026-02-18T11:30:00.000+00:00"
                  }
                }
                """
)
public class InstitutionTokenSingleApiResponse extends ApiResponse<InstitutionTokenResponse> {
}