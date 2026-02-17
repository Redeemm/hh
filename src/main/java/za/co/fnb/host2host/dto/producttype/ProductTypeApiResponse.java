package za.co.fnb.host2host.dto.producttype;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.ProductType;

import java.util.List;

@Schema(
        description = "API Response for Product Type operations",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-14T10:30:00",
                  "data": [
                    {
                      "productTypeId": 1,
                      "name": "Deposit",
                      "label": "Deposit Products",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    },
                    {
                      "productTypeId": 2,
                      "name": "Loan",
                      "label": "Loan Products",
                      "createdAt": "2026-01-15T08:00:00",
                      "lastUpdated": "2026-02-10T14:20:00"
                    }
                  ]
                }
                """
)
public class ProductTypeApiResponse extends ApiResponse<List<ProductType>> {
}
