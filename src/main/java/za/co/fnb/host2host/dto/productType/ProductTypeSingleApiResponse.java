package za.co.fnb.host2host.dto.productType;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.ProductType;

@Schema(
        description = "API Response for single Product Type operation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-14T10:30:00",
                  "data": {
                    "productTypeId": 1,
                    "name": "Deposit",
                    "label": "Deposit Products",
                    "createdAt": "2026-01-15T08:00:00",
                    "lastUpdated": "2026-02-10T14:20:00"
                  }
                }
                """
)
public class ProductTypeSingleApiResponse extends ApiResponse<ProductType> {
}
