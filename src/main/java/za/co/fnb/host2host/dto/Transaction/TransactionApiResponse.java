package za.co.fnb.host2host.dto.Transaction;

import za.co.fnb.camp.core.dto.apiresponse.ApiResponse;
import za.co.fnb.host2host.model.Transaction;
import io.swagger.v3.oas.annotations.media.Schema;

import java.util.List;

@Schema(
        description = "API Response for Transaction operation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-14T10:30:00",
                  "data": {
                    "transactionId": "b12c3d45-6789-4abc-9def-123456789abc",
                    "externalTransactionId": "EXT-20260214-001",
                    "reference": "Salary Batch February",
                    "controlSum": 150000.00,
                    "noOfTransactions": 3,
                    "institutionAccountId": "a98b7c65-4321-4def-8abc-987654321abc",
                    "transactionStatus": "COMPLETED",
                    "payload": "<xml or json payload>",
                    "remarks": "Processed successfully",
                    "beneficiaries": [
                      {
                        "beneficiaryId": "c11d2e33-4567-4abc-8def-111111111111",
                        "benAccountNo": "0123456789",
                        "benName": "John Doe",
                        "benBankName": "ABC Bank",
                        "benAccountCountry": "GH",
                        "amount": 50000.00,
                        "bankName": "ABC Bank",
                        "bic": "ABCGHACX",
                        "reference": "Salary Payment",
                        "createdAt": "2026-02-14T10:25:00",
                        "lastUpdated": "2026-02-14T10:28:00"
                      }
                    ],
                    "createdAt": "2026-02-14T10:20:00",
                    "lastUpdated": "2026-02-14T10:30:00"
                  }
                }
                """
)
public class TransactionApiResponse extends ApiResponse<List<Transaction>> {
}
