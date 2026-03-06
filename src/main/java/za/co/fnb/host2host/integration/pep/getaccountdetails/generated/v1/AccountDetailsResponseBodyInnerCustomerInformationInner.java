package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * AccountDetailsResponseBodyInnerCustomerInformationInner
 */

@JsonTypeName("AccountDetailsResponseBody_inner_customerInformation_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class AccountDetailsResponseBodyInnerCustomerInformationInner {

  @Valid
  private List<String> customerNumber = new ArrayList<>();

  @Valid
  private List<String> companyId = new ArrayList<>();

  @Valid
  private List<String> customerUCN = new ArrayList<>();

  @Valid
  private List<String> customerName = new ArrayList<>();

  @Valid
  private List<String> customerType = new ArrayList<>();

  @Valid
  private List<String> customerTypeDescription = new ArrayList<>();

  @Valid
  private List<String> customerIdType = new ArrayList<>();

  @Valid
  private List<String> customerIdNumber = new ArrayList<>();

  @Valid
  private List<String> customerRelationshipCode = new ArrayList<>();

  @Valid
  private List<String> customerKycInd = new ArrayList<>();

  @Valid
  private List<String> accountOfficer = new ArrayList<>();

  @Valid
  private List<String> dateOfBirth = new ArrayList<>();

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerNumber(List<String> customerNumber) {
    this.customerNumber = customerNumber;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerNumberItem(String customerNumberItem) {
    if (this.customerNumber == null) {
      this.customerNumber = new ArrayList<>();
    }
    this.customerNumber.add(customerNumberItem);
    return this;
  }

  /**
   * 
   * @return customerNumber
  */
  
  @Schema(name = "customerNumber", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerNumber")
  public List<String> getCustomerNumber() {
    return customerNumber;
  }

  public void setCustomerNumber(List<String> customerNumber) {
    this.customerNumber = customerNumber;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner companyId(List<String> companyId) {
    this.companyId = companyId;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCompanyIdItem(String companyIdItem) {
    if (this.companyId == null) {
      this.companyId = new ArrayList<>();
    }
    this.companyId.add(companyIdItem);
    return this;
  }

  /**
   * Identifier of the lead company of the underlying Entity/Company/Branch for the respective contract for customer data protection purposes. Example US0010001.
   * @return companyId
  */
  
  @Schema(name = "companyId", description = "Identifier of the lead company of the underlying Entity/Company/Branch for the respective contract for customer data protection purposes. Example US0010001.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("companyId")
  public List<String> getCompanyId() {
    return companyId;
  }

  public void setCompanyId(List<String> companyId) {
    this.companyId = companyId;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerUCN(List<String> customerUCN) {
    this.customerUCN = customerUCN;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerUCNItem(String customerUCNItem) {
    if (this.customerUCN == null) {
      this.customerUCN = new ArrayList<>();
    }
    this.customerUCN.add(customerUCNItem);
    return this;
  }

  /**
   * 
   * @return customerUCN
  */
  
  @Schema(name = "customerUCN", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerUCN")
  public List<String> getCustomerUCN() {
    return customerUCN;
  }

  public void setCustomerUCN(List<String> customerUCN) {
    this.customerUCN = customerUCN;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerName(List<String> customerName) {
    this.customerName = customerName;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerNameItem(String customerNameItem) {
    if (this.customerName == null) {
      this.customerName = new ArrayList<>();
    }
    this.customerName.add(customerNameItem);
    return this;
  }

  /**
   * Name of the customer
   * @return customerName
  */
  
  @Schema(name = "customerName", description = "Name of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerName")
  public List<String> getCustomerName() {
    return customerName;
  }

  public void setCustomerName(List<String> customerName) {
    this.customerName = customerName;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerType(List<String> customerType) {
    this.customerType = customerType;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerTypeItem(String customerTypeItem) {
    if (this.customerType == null) {
      this.customerType = new ArrayList<>();
    }
    this.customerType.add(customerTypeItem);
    return this;
  }

  /**
   * Contains the type of customer, for example ACTIVE, PROSPECT.
   * @return customerType
  */
  
  @Schema(name = "customerType", description = "Contains the type of customer, for example ACTIVE, PROSPECT.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerType")
  public List<String> getCustomerType() {
    return customerType;
  }

  public void setCustomerType(List<String> customerType) {
    this.customerType = customerType;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerTypeDescription(List<String> customerTypeDescription) {
    this.customerTypeDescription = customerTypeDescription;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerTypeDescriptionItem(String customerTypeDescriptionItem) {
    if (this.customerTypeDescription == null) {
      this.customerTypeDescription = new ArrayList<>();
    }
    this.customerTypeDescription.add(customerTypeDescriptionItem);
    return this;
  }

  /**
   * 
   * @return customerTypeDescription
  */
  
  @Schema(name = "customerTypeDescription", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerTypeDescription")
  public List<String> getCustomerTypeDescription() {
    return customerTypeDescription;
  }

  public void setCustomerTypeDescription(List<String> customerTypeDescription) {
    this.customerTypeDescription = customerTypeDescription;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerIdType(List<String> customerIdType) {
    this.customerIdType = customerIdType;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerIdTypeItem(String customerIdTypeItem) {
    if (this.customerIdType == null) {
      this.customerIdType = new ArrayList<>();
    }
    this.customerIdType.add(customerIdTypeItem);
    return this;
  }

  /**
   * 
   * @return customerIdType
  */
  
  @Schema(name = "customerIdType", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerIdType")
  public List<String> getCustomerIdType() {
    return customerIdType;
  }

  public void setCustomerIdType(List<String> customerIdType) {
    this.customerIdType = customerIdType;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerIdNumber(List<String> customerIdNumber) {
    this.customerIdNumber = customerIdNumber;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerIdNumberItem(String customerIdNumberItem) {
    if (this.customerIdNumber == null) {
      this.customerIdNumber = new ArrayList<>();
    }
    this.customerIdNumber.add(customerIdNumberItem);
    return this;
  }

  /**
   * 
   * @return customerIdNumber
  */
  
  @Schema(name = "customerIdNumber", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerIdNumber")
  public List<String> getCustomerIdNumber() {
    return customerIdNumber;
  }

  public void setCustomerIdNumber(List<String> customerIdNumber) {
    this.customerIdNumber = customerIdNumber;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerRelationshipCode(List<String> customerRelationshipCode) {
    this.customerRelationshipCode = customerRelationshipCode;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerRelationshipCodeItem(String customerRelationshipCodeItem) {
    if (this.customerRelationshipCode == null) {
      this.customerRelationshipCode = new ArrayList<>();
    }
    this.customerRelationshipCode.add(customerRelationshipCodeItem);
    return this;
  }

  /**
   * 
   * @return customerRelationshipCode
  */
  
  @Schema(name = "customerRelationshipCode", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerRelationshipCode")
  public List<String> getCustomerRelationshipCode() {
    return customerRelationshipCode;
  }

  public void setCustomerRelationshipCode(List<String> customerRelationshipCode) {
    this.customerRelationshipCode = customerRelationshipCode;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner customerKycInd(List<String> customerKycInd) {
    this.customerKycInd = customerKycInd;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addCustomerKycIndItem(String customerKycIndItem) {
    if (this.customerKycInd == null) {
      this.customerKycInd = new ArrayList<>();
    }
    this.customerKycInd.add(customerKycIndItem);
    return this;
  }

  /**
   * 
   * @return customerKycInd
  */
  
  @Schema(name = "customerKycInd", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerKycInd")
  public List<String> getCustomerKycInd() {
    return customerKycInd;
  }

  public void setCustomerKycInd(List<String> customerKycInd) {
    this.customerKycInd = customerKycInd;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner accountOfficer(List<String> accountOfficer) {
    this.accountOfficer = accountOfficer;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addAccountOfficerItem(String accountOfficerItem) {
    if (this.accountOfficer == null) {
      this.accountOfficer = new ArrayList<>();
    }
    this.accountOfficer.add(accountOfficerItem);
    return this;
  }

  /**
   * Identifier of Department Account Officer
   * @return accountOfficer
  */
  
  @Schema(name = "accountOfficer", description = "Identifier of Department Account Officer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountOfficer")
  public List<String> getAccountOfficer() {
    return accountOfficer;
  }

  public void setAccountOfficer(List<String> accountOfficer) {
    this.accountOfficer = accountOfficer;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner dateOfBirth(List<String> dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
    return this;
  }

  public AccountDetailsResponseBodyInnerCustomerInformationInner addDateOfBirthItem(String dateOfBirthItem) {
    if (this.dateOfBirth == null) {
      this.dateOfBirth = new ArrayList<>();
    }
    this.dateOfBirth.add(dateOfBirthItem);
    return this;
  }

  /**
   * The date of birth of an individual customer
   * @return dateOfBirth
  */
  
  @Schema(name = "dateOfBirth", description = "The date of birth of an individual customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("dateOfBirth")
  public List<String> getDateOfBirth() {
    return dateOfBirth;
  }

  public void setDateOfBirth(List<String> dateOfBirth) {
    this.dateOfBirth = dateOfBirth;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    AccountDetailsResponseBodyInnerCustomerInformationInner accountDetailsResponseBodyInnerCustomerInformationInner = (AccountDetailsResponseBodyInnerCustomerInformationInner) o;
    return Objects.equals(this.customerNumber, accountDetailsResponseBodyInnerCustomerInformationInner.customerNumber) &&
        Objects.equals(this.companyId, accountDetailsResponseBodyInnerCustomerInformationInner.companyId) &&
        Objects.equals(this.customerUCN, accountDetailsResponseBodyInnerCustomerInformationInner.customerUCN) &&
        Objects.equals(this.customerName, accountDetailsResponseBodyInnerCustomerInformationInner.customerName) &&
        Objects.equals(this.customerType, accountDetailsResponseBodyInnerCustomerInformationInner.customerType) &&
        Objects.equals(this.customerTypeDescription, accountDetailsResponseBodyInnerCustomerInformationInner.customerTypeDescription) &&
        Objects.equals(this.customerIdType, accountDetailsResponseBodyInnerCustomerInformationInner.customerIdType) &&
        Objects.equals(this.customerIdNumber, accountDetailsResponseBodyInnerCustomerInformationInner.customerIdNumber) &&
        Objects.equals(this.customerRelationshipCode, accountDetailsResponseBodyInnerCustomerInformationInner.customerRelationshipCode) &&
        Objects.equals(this.customerKycInd, accountDetailsResponseBodyInnerCustomerInformationInner.customerKycInd) &&
        Objects.equals(this.accountOfficer, accountDetailsResponseBodyInnerCustomerInformationInner.accountOfficer) &&
        Objects.equals(this.dateOfBirth, accountDetailsResponseBodyInnerCustomerInformationInner.dateOfBirth);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customerNumber, companyId, customerUCN, customerName, customerType, customerTypeDescription, customerIdType, customerIdNumber, customerRelationshipCode, customerKycInd, accountOfficer, dateOfBirth);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class AccountDetailsResponseBodyInnerCustomerInformationInner {\n");
    sb.append("    customerNumber: ").append(toIndentedString(customerNumber)).append("\n");
    sb.append("    companyId: ").append(toIndentedString(companyId)).append("\n");
    sb.append("    customerUCN: ").append(toIndentedString(customerUCN)).append("\n");
    sb.append("    customerName: ").append(toIndentedString(customerName)).append("\n");
    sb.append("    customerType: ").append(toIndentedString(customerType)).append("\n");
    sb.append("    customerTypeDescription: ").append(toIndentedString(customerTypeDescription)).append("\n");
    sb.append("    customerIdType: ").append(toIndentedString(customerIdType)).append("\n");
    sb.append("    customerIdNumber: ").append(toIndentedString(customerIdNumber)).append("\n");
    sb.append("    customerRelationshipCode: ").append(toIndentedString(customerRelationshipCode)).append("\n");
    sb.append("    customerKycInd: ").append(toIndentedString(customerKycInd)).append("\n");
    sb.append("    accountOfficer: ").append(toIndentedString(accountOfficer)).append("\n");
    sb.append("    dateOfBirth: ").append(toIndentedString(dateOfBirth)).append("\n");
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

