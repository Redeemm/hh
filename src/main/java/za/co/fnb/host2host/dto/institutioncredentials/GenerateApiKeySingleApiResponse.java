package za.co.fnb.host2host.dto.institutioncredentials;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;

@Schema(
        description = "API Response for institution API key generation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-18T10:30:00",
                  "data": {
                    "institutionCredentialId": 1,
                    "username": "fnb_user",
                    "isApiKeyEnabled": true,
                    "apiKey": "a1b2c3d4e5f6...",
                    "createdAt": "2026-02-18T10:30:00",
                    "lastUpdated": "2026-02-18T10:30:00"
                  }
                }
                """
)
public class GenerateApiKeySingleApiResponse extends ApiResponse<GenerateApiKeyResponse> {
}