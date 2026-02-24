package za.co.fnb.host2host.dto.Transaction;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.model.Transaction;

@Schema(
        description = "Paginated API Response for Transaction list operation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-17T10:30:00",
                  "data": [
                    {
                      "transactionId": "b12c3d45-6789-4abc-9def-123456789abc",
                      "externalTransactionId": "EXT-20260217-001",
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
                          "bic": "APEX097FNB",
                          "reference": "Salary Payment",
                          "createdAt": "2026-02-17T10:25:00",
                          "lastUpdated": "2026-02-17T10:28:00"
                        }
                      ],
                      "createdAt": "2026-02-17T10:20:00",
                      "lastUpdated": "2026-02-17T10:30:00"
                    },
                    {
                      "transactionId": "d98e7f65-1234-4abc-9def-222222222222",
                      "externalTransactionId": "EXT-20260217-002",
                      "reference": "Vendor Payment",
                      "controlSum": 75000.00,
                      "noOfTransactions": 1,
                      "institutionAccountId": "f87a6b54-3210-4def-8abc-333333333333",
                      "transactionStatus": "PENDING",
                      "payload": "<xml or json payload>",
                      "remarks": "Awaiting approval",
                      "beneficiaries": [],
                      "createdAt": "2026-02-17T09:15:00",
                      "lastUpdated": "2026-02-17T09:20:00"
                    }
                  ],
                  "pageSize": 10,
                  "totalElements": 25,
                  "totalPages": 3,
                  "currentPage": 0
                }
                """
)
public class TransactionPaginatedApiResponse extends PaginatedApiResponse<Transaction> {
}
