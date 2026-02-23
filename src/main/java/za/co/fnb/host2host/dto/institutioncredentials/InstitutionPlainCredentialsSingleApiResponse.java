package za.co.fnb.host2host.dto.institutioncredentials;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;

@Schema(
        description = "API Response for retrieving institution credentials",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-23T10:30:00",
                  "data": {
                    "institutionCredentialId": 1,
                    "username": "fnb_user",
                    "password": "aX9#mKq2Zr",
                    "isPasswordReset": true,
                    "createdAt": "2026-02-23T10:30:00",
                    "lastUpdated": "2026-02-23T10:30:00"
                  }
                }
                """
)
public class InstitutionPlainCredentialsSingleApiResponse extends ApiResponse<InstitutionPlainCredentialsResponse> {
}
