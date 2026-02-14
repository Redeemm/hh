package za.co.fnb.host2host.dto.userRole;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.UserRole;

import java.util.List;

@Schema(
        description = "API Response for User Role operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-14T10:30:00",
                  "data": [
                    {
                      "id": 1,
                      "name": "ADMIN",
                      "description": "Administrator role with full access",
                      "groupDn": "CN=Admins,OU=Groups,DC=fnb,DC=co,DC=za",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    },
                    {
                      "id": 2,
                      "name": "USER",
                      "description": "Standard user role",
                      "groupDn": "CN=Users,OU=Groups,DC=fnb,DC=co,DC=za",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ]
                }
                """
)
public class UserRoleApiResponse extends ApiResponse<List<UserRole>> {
}
