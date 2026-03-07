package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.AccountDetailsResponseBodyInnerCustomerInformationInner;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * AccountDetailsResponseBodyInner
 */

@JsonTypeName("AccountDetailsResponseBody_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class AccountDetailsResponseBodyInner {

  @Valid
  private List<@Valid AccountDetailsResponseBodyInnerCustomerInformationInner> customerInformation = new ArrayList<>();

  private String accountNumber;

  private String accountName;

  private String accountType;

  private String currency;

  private String workingBalance;

  private String accountOpenedDate;

  private String acCUCounter;

  private String acCUMoreIndicator;

  private String cashierPhone;

  private String cashierName;

  private String dateOfCapture;

  private String dormancyStatus;

  public AccountDetailsResponseBodyInner customerInformation(List<@Valid AccountDetailsResponseBodyInnerCustomerInformationInner> customerInformation) {
    this.customerInformation = customerInformation;
    return this;
  }

  public AccountDetailsResponseBodyInner addCustomerInformationItem(AccountDetailsResponseBodyInnerCustomerInformationInner customerInformationItem) {
    if (this.customerInformation == null) {
      this.customerInformation = new ArrayList<>();
    }
    this.customerInformation.add(customerInformationItem);
    return this;
  }

  /**
   * Get customerInformation
   * @return customerInformation
  */
  @Valid 
  @Schema(name = "customerInformation", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerInformation")
  public List<@Valid AccountDetailsResponseBodyInnerCustomerInformationInner> getCustomerInformation() {
    return customerInformation;
  }

  public void setCustomerInformation(List<@Valid AccountDetailsResponseBodyInnerCustomerInformationInner> customerInformation) {
    this.customerInformation = customerInformation;
  }

  public AccountDetailsResponseBodyInner accountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
    return this;
  }

  /**
   * 
   * @return accountNumber
  */
  @Size(max = 19) 
  @Schema(name = "accountNumber", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountNumber")
  public String getAccountNumber() {
    return accountNumber;
  }

  public void setAccountNumber(String accountNumber) {
    this.accountNumber = accountNumber;
  }

  public AccountDetailsResponseBodyInner accountName(String accountName) {
    this.accountName = accountName;
    return this;
  }

  /**
   * Display name or short name of the account specified.
   * @return accountName
  */
  @Size(max = 50) 
  @Schema(name = "accountName", description = "Display name or short name of the account specified.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountName")
  public String getAccountName() {
    return accountName;
  }

  public void setAccountName(String accountName) {
    this.accountName = accountName;
  }

  public AccountDetailsResponseBodyInner accountType(String accountType) {
    this.accountType = accountType;
    return this;
  }

  /**
   * Groups the products based on their type, eg, Checking, Savings, CD etc,.
   * @return accountType
  */
  @Size(max = 6) 
  @Schema(name = "accountType", description = "Groups the products based on their type, eg, Checking, Savings, CD etc,.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountType")
  public String getAccountType() {
    return accountType;
  }

  public void setAccountType(String accountType) {
    this.accountType = accountType;
  }

  public AccountDetailsResponseBodyInner currency(String currency) {
    this.currency = currency;
    return this;
  }

  /**
   * Identifies the currency. E.g. USD, GBP etc
   * @return currency
  */
  @Size(max = 3) 
  @Schema(name = "currency", description = "Identifies the currency. E.g. USD, GBP etc", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("currency")
  public String getCurrency() {
    return currency;
  }

  public void setCurrency(String currency) {
    this.currency = currency;
  }

  public AccountDetailsResponseBodyInner workingBalance(String workingBalance) {
    this.workingBalance = workingBalance;
    return this;
  }

  /**
   * Real-time balance including all authorised transactions posted against the account and, unless it is a nostro or internal account, unauthorised debit entries.
   * @return workingBalance
  */
  
  @Schema(name = "workingBalance", description = "Real-time balance including all authorised transactions posted against the account and, unless it is a nostro or internal account, unauthorised debit entries.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("workingBalance")
  public String getWorkingBalance() {
    return workingBalance;
  }

  public void setWorkingBalance(String workingBalance) {
    this.workingBalance = workingBalance;
  }

  public AccountDetailsResponseBodyInner accountOpenedDate(String accountOpenedDate) {
    this.accountOpenedDate = accountOpenedDate;
    return this;
  }

  /**
   * 
   * @return accountOpenedDate
  */
  @Size(max = 11) 
  @Schema(name = "accountOpenedDate", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountOpenedDate")
  public String getAccountOpenedDate() {
    return accountOpenedDate;
  }

  public void setAccountOpenedDate(String accountOpenedDate) {
    this.accountOpenedDate = accountOpenedDate;
  }

  public AccountDetailsResponseBodyInner acCUCounter(String acCUCounter) {
    this.acCUCounter = acCUCounter;
    return this;
  }

  /**
   * 
   * @return acCUCounter
  */
  @Size(max = 17) 
  @Schema(name = "ACCUCounter", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ACCUCounter")
  public String getAcCUCounter() {
    return acCUCounter;
  }

  public void setAcCUCounter(String acCUCounter) {
    this.acCUCounter = acCUCounter;
  }

  public AccountDetailsResponseBodyInner acCUMoreIndicator(String acCUMoreIndicator) {
    this.acCUMoreIndicator = acCUMoreIndicator;
    return this;
  }

  /**
   * 
   * @return acCUMoreIndicator
  */
  
  @Schema(name = "ACCUMoreIndicator", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("ACCUMoreIndicator")
  public String getAcCUMoreIndicator() {
    return acCUMoreIndicator;
  }

  public void setAcCUMoreIndicator(String acCUMoreIndicator) {
    this.acCUMoreIndicator = acCUMoreIndicator;
  }

  public AccountDetailsResponseBodyInner cashierPhone(String cashierPhone) {
    this.cashierPhone = cashierPhone;
    return this;
  }

  /**
   * 
   * @return cashierPhone
  */
  @Size(max = 15) 
  @Schema(name = "cashierPhone", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cashierPhone")
  public String getCashierPhone() {
    return cashierPhone;
  }

  public void setCashierPhone(String cashierPhone) {
    this.cashierPhone = cashierPhone;
  }

  public AccountDetailsResponseBodyInner cashierName(String cashierName) {
    this.cashierName = cashierName;
    return this;
  }

  /**
   * 
   * @return cashierName
  */
  
  @Schema(name = "cashierName", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cashierName")
  public String getCashierName() {
    return cashierName;
  }

  public void setCashierName(String cashierName) {
    this.cashierName = cashierName;
  }

  public AccountDetailsResponseBodyInner dateOfCapture(String dateOfCapture) {
    this.dateOfCapture = dateOfCapture;
    return this;
  }

  /**
   * 
   * @return dateOfCapture
  */
  
  @Schema(name = "dateOfCapture", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dateOfCapture")
  public String getDateOfCapture() {
    return dateOfCapture;
  }

  public void setDateOfCapture(String dateOfCapture) {
    this.dateOfCapture = dateOfCapture;
  }

  public AccountDetailsResponseBodyInner dormancyStatus(String dormancyStatus) {
    this.dormancyStatus = dormancyStatus;
    return this;
  }

  /**
   * Indicates the Dormancy status
   * @return dormancyStatus
  */
  @Size(max = 19) 
  @Schema(name = "dormancyStatus", description = "Indicates the Dormancy status", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dormancyStatus")
  public String getDormancyStatus() {
    return dormancyStatus;
  }

  public void setDormancyStatus(String dormancyStatus) {
    this.dormancyStatus = dormancyStatus;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AccountDetailsResponseBodyInner accountDetailsResponseBodyInner = (AccountDetailsResponseBodyInner) o;
    return Objects.equals(this.customerInformation, accountDetailsResponseBodyInner.customerInformation) &&
        Objects.equals(this.accountNumber, accountDetailsResponseBodyInner.accountNumber) &&
        Objects.equals(this.accountName, accountDetailsResponseBodyInner.accountName) &&
        Objects.equals(this.accountType, accountDetailsResponseBodyInner.accountType) &&
        Objects.equals(this.currency, accountDetailsResponseBodyInner.currency) &&
        Objects.equals(this.workingBalance, accountDetailsResponseBodyInner.workingBalance) &&
        Objects.equals(this.accountOpenedDate, accountDetailsResponseBodyInner.accountOpenedDate) &&
        Objects.equals(this.acCUCounter, accountDetailsResponseBodyInner.acCUCounter) &&
        Objects.equals(this.acCUMoreIndicator, accountDetailsResponseBodyInner.acCUMoreIndicator) &&
        Objects.equals(this.cashierPhone, accountDetailsResponseBodyInner.cashierPhone) &&
        Objects.equals(this.cashierName, accountDetailsResponseBodyInner.cashierName) &&
        Objects.equals(this.dateOfCapture, accountDetailsResponseBodyInner.dateOfCapture) &&
        Objects.equals(this.dormancyStatus, accountDetailsResponseBodyInner.dormancyStatus);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customerInformation, accountNumber, accountName, accountType, currency, workingBalance, accountOpenedDate, acCUCounter, acCUMoreIndicator, cashierPhone, cashierName, dateOfCapture, dormancyStatus);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AccountDetailsResponseBodyInner {\n");
    sb.append("    customerInformation: ").append(toIndentedString(customerInformation)).append("\n");
    sb.append("    accountNumber: ").append(toIndentedString(accountNumber)).append("\n");
    sb.append("    accountName: ").append(toIndentedString(accountName)).append("\n");
    sb.append("    accountType: ").append(toIndentedString(accountType)).append("\n");
    sb.append("    currency: ").append(toIndentedString(currency)).append("\n");
    sb.append("    workingBalance: ").append(toIndentedString(workingBalance)).append("\n");
    sb.append("    accountOpenedDate: ").append(toIndentedString(accountOpenedDate)).append("\n");
    sb.append("    acCUCounter: ").append(toIndentedString(acCUCounter)).append("\n");
    sb.append("    acCUMoreIndicator: ").append(toIndentedString(acCUMoreIndicator)).append("\n");
    sb.append("    cashierPhone: ").append(toIndentedString(cashierPhone)).append("\n");
    sb.append("    cashierName: ").append(toIndentedString(cashierName)).append("\n");
    sb.append("    dateOfCapture: ").append(toIndentedString(dateOfCapture)).append("\n");
    sb.append("    dormancyStatus: ").append(toIndentedString(dormancyStatus)).append("\n");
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

