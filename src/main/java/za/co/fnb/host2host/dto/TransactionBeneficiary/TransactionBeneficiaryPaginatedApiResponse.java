package za.co.fnb.host2host.dto.TransactionBeneficiary;

import io.swagger.v3.oas.annotations.media.Schema;
import za.co.fnb.camp.core.dto.apiresponse.PaginatedApiResponse;
import za.co.fnb.host2host.model.TransactionBeneficiary;

import java.util.List;

@Schema(
        description = "Paginated API Response for Transaction Beneficiary list operation",
        example = """
                {
                  "statusCode": "000",
                  "statusMessage": "Success",
                  "serverTimestamp": "2026-02-17T11:10:00",
                  "data": [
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
                      "createdAt": "2026-02-17T10:25:00",
                      "lastUpdated": "2026-02-17T10:28:00"
                    },
                    {
                      "beneficiaryId": "d22f3a44-5678-4abc-9def-222222222222",
                      "benAccountNo": "9876543210",
                      "benName": "Jane Smith",
                      "benBankName": "XYZ Bank",
                      "benAccountCountry": "ZA",
                      "amount": 25000.00,
                      "bankName": "XYZ Bank",
                      "bic": "XYZAZAJX",
                      "reference": "Vendor Payment",
                      "createdAt": "2026-02-17T09:45:00",
                      "lastUpdated": "2026-02-17T09:50:00"
                    }
                  ],
                  "pageSize": 10,
                  "totalElements": 25,
                  "totalPages": 3,
                  "currentPage": 0
                }
                """
)
public class TransactionBeneficiaryPaginatedApiResponse extends PaginatedApiResponse<TransactionBeneficiary> {
}

