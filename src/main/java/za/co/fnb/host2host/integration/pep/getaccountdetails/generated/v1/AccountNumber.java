package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * AccountNumber
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class AccountNumber {

  private String accountNumber;

  private String cashierPhone;

  public AccountNumber accountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
    return this;
  }

  /**
   * 
   * @return accountNumber
  */
  
  @Schema(name = "accountNumber", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountNumber")
  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public AccountNumber cashierPhone(String cashierPhone) {
    this.cashierPhone = cashierPhone;
    return this;
  }

  /**
   * 
   * @return cashierPhone
  */
  
  @Schema(name = "cashierPhone", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cashierPhone")
  public String getCashierPhone() {
    return cashierPhone;
  }

  public void setCashierPhone(String cashierPhone) {
    this.cashierPhone = cashierPhone;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AccountNumber accountNumber = (AccountNumber) o;
    return Objects.equals(this.accountNumber, accountNumber.accountNumber) &&
        Objects.equals(this.cashierPhone, accountNumber.cashierPhone);
  }

  @Override
  public int hashCode() {
    return Objects.hash(accountNumber, cashierPhone);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AccountNumber {\n");
    sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
    sb.append("    cashierPhone: ").append(toIndentedString(cashierPhone)).append("\n");
    sb.append("}");
    return sb.toString();
  }

  /**
   * Convert the given object to string with each line indented by 4 spaces
   * (except the first line).
   */
  private String toIndentedString(Object o) {
    if (o == null) {
      return "null";
    }
    return o.toString().replace("\n", "\n    ");
  }
}

