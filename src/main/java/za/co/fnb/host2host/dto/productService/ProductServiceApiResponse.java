package za.co.fnb.host2host.dto.productService;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.ProductService;

import java.util.List;

@Schema(
        description = "API Response for Product Service operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-14T10:30:00",
                  "data": [
                    {
                      "servicedId": 1,
                      "name": "Balance Inquiry",
                      "code": "BAL_INQ",
                      "product": {
                        "productId": 1,
                        "name": "Savings Account",
                        "code": "SAV001"
                      },
                      "status": "ENABLED",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ]
                }
                """
)
public class ProductServiceApiResponse extends ApiResponse<List<ProductService>> {
}
