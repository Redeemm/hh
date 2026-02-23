package za.co.fnb.host2host.dto.institutioncredentials;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;

@Schema(
        description = "API Response for institution logout",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-23T10:30:00",
                  "data": {
                    "message": "Refresh token revoked / Logout successful"
                  }
                }
                """
)
public class InstitutionLogoutSingleApiResponse extends ApiResponse<InstitutionLogoutResponse> {
}
