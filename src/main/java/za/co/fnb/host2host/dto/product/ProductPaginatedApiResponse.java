package za.co.fnb.host2host.dto.product;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;

@Schema(
        description = "Paginated API Response for Product operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-14T10:30:00",
                  "data": [
                    {
                      "productId": 1,
                      "name": "Savings Account",
                      "code": "SAV001",
                      "type": {
                        "productTypeId": 1,
                        "name": "Deposit",
                        "label": "Deposit Products"
                      },
                      "status": "ENABLED",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ],
                  "pageSize": 10,
                  "totalElements": 25,
                  "totalPages": 3,
                  "currentPage": 0
                }
                """
)
public class ProductPaginatedApiResponse extends PaginatedApiResponse<ProductResponse> {
}