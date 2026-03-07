package za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentStatusResponseBodyInner
 */

@JsonTypeName("PaymentStatusResponseBody_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:57:12.862707Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PaymentStatusResponseBodyInner {

  private String companyId;

  private String requestedExecutionDate;

  private String ftNumber;

  private String sendersReferenceIncoming;

  private String transactionCurrency;

  private String transactionAmount;

  private String statusCode;

  private String statusDescription;

  private String errorCode;

  private String additionalInformation;

  public PaymentStatusResponseBodyInner companyId(String companyId) {
    this.companyId = companyId;
    return this;
  }

  /**
   * Identifier of the lead company of the underlying Entity/Company/Branch for the respective contract for customer data protection purposes. Example US0010001.
   * @return companyId
  */
  @Size(max = 3) 
  @Schema(name = "companyId", description = "Identifier of the lead company of the underlying Entity/Company/Branch for the respective contract for customer data protection purposes. Example US0010001.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("companyId")
  public String getCompanyId() {
    return companyId;
  }

  public void setCompanyId(String companyId) {
    this.companyId = companyId;
  }

  public PaymentStatusResponseBodyInner requestedExecutionDate(String requestedExecutionDate) {
    this.requestedExecutionDate = requestedExecutionDate;
    return this;
  }

  /**
   * Indicates the date at which the payment needs to be executed as requested by the Requestor
   * @return requestedExecutionDate
  */
  @Size(max = 11) 
  @Schema(name = "requestedExecutionDate", description = "Indicates the date at which the payment needs to be executed as requested by the Requestor", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requestedExecutionDate")
  public String getRequestedExecutionDate() {
    return requestedExecutionDate;
  }

  public void setRequestedExecutionDate(String requestedExecutionDate) {
    this.requestedExecutionDate = requestedExecutionDate;
  }

  public PaymentStatusResponseBodyInner ftNumber(String ftNumber) {
    this.ftNumber = ftNumber;
    return this;
  }

  /**
   * Deprecated - Transaction reference
   * @return ftNumber
  */
  @Size(max = 16) 
  @Schema(name = "FtNumber", description = "Deprecated - Transaction reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("FtNumber")
  public String getFtNumber() {
    return ftNumber;
  }

  public void setFtNumber(String ftNumber) {
    this.ftNumber = ftNumber;
  }

  public PaymentStatusResponseBodyInner sendersReferenceIncoming(String sendersReferenceIncoming) {
    this.sendersReferenceIncoming = sendersReferenceIncoming;
    return this;
  }

  /**
   * Deprecated - Sender reference incoming
   * @return sendersReferenceIncoming
  */
  @Size(max = 35) 
  @Schema(name = "sendersReferenceIncoming", description = "Deprecated - Sender reference incoming", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sendersReferenceIncoming")
  public String getSendersReferenceIncoming() {
    return sendersReferenceIncoming;
  }

  public void setSendersReferenceIncoming(String sendersReferenceIncoming) {
    this.sendersReferenceIncoming = sendersReferenceIncoming;
  }

  public PaymentStatusResponseBodyInner transactionCurrency(String transactionCurrency) {
    this.transactionCurrency = transactionCurrency;
    return this;
  }

  /**
   * Indicates the currency of the transaction. For example GBP, USD etc.
   * @return transactionCurrency
  */
  @Size(max = 3) 
  @Schema(name = "transactionCurrency", description = "Indicates the currency of the transaction. For example GBP, USD etc.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("transactionCurrency")
  public String getTransactionCurrency() {
    return transactionCurrency;
  }

  public void setTransactionCurrency(String transactionCurrency) {
    this.transactionCurrency = transactionCurrency;
  }

  public PaymentStatusResponseBodyInner transactionAmount(String transactionAmount) {
    this.transactionAmount = transactionAmount;
    return this;
  }

  /**
   * 
   * @return transactionAmount
  */
  @Size(max = 17) 
  @Schema(name = "transactionAmount", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("transactionAmount")
  public String getTransactionAmount() {
    return transactionAmount;
  }

  public void setTransactionAmount(String transactionAmount) {
    this.transactionAmount = transactionAmount;
  }

  public PaymentStatusResponseBodyInner statusCode(String statusCode) {
    this.statusCode = statusCode;
    return this;
  }

  /**
   * Status code, as defined by the institution
   * @return statusCode
  */
  @Size(max = 4) 
  @Schema(name = "statusCode", description = "Status code, as defined by the institution", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("statusCode")
  public String getStatusCode() {
    return statusCode;
  }

  public void setStatusCode(String statusCode) {
    this.statusCode = statusCode;
  }

  public PaymentStatusResponseBodyInner statusDescription(String statusDescription) {
    this.statusDescription = statusDescription;
    return this;
  }

  /**
   * Specifies status description to be sent to the monitoring system in case of non succesful event.
   * @return statusDescription
  */
  @Size(max = 4) 
  @Schema(name = "statusDescription", description = "Specifies status description to be sent to the monitoring system in case of non succesful event.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("statusDescription")
  public String getStatusDescription() {
    return statusDescription;
  }

  public void setStatusDescription(String statusDescription) {
    this.statusDescription = statusDescription;
  }

  public PaymentStatusResponseBodyInner errorCode(String errorCode) {
    this.errorCode = errorCode;
    return this;
  }

  /**
   * Indicates the error code which is encountered during payment processing as returned by payment system 
   * @return errorCode
  */
  @Size(max = 16) 
  @Schema(name = "errorCode", description = "Indicates the error code which is encountered during payment processing as returned by payment system ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("errorCode")
  public String getErrorCode() {
    return errorCode;
  }

  public void setErrorCode(String errorCode) {
    this.errorCode = errorCode;
  }

  public PaymentStatusResponseBodyInner additionalInformation(String additionalInformation) {
    this.additionalInformation = additionalInformation;
    return this;
  }

  /**
   * Additional Information provided to add context
   * @return additionalInformation
  */
  @Size(max = 16) 
  @Schema(name = "additionalInformation", description = "Additional Information provided to add context", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("additionalInformation")
  public String getAdditionalInformation() {
    return additionalInformation;
  }

  public void setAdditionalInformation(String additionalInformation) {
    this.additionalInformation = additionalInformation;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentStatusResponseBodyInner paymentStatusResponseBodyInner = (PaymentStatusResponseBodyInner) o;
    return Objects.equals(this.companyId, paymentStatusResponseBodyInner.companyId) &&
        Objects.equals(this.requestedExecutionDate, paymentStatusResponseBodyInner.requestedExecutionDate) &&
        Objects.equals(this.ftNumber, paymentStatusResponseBodyInner.ftNumber) &&
        Objects.equals(this.sendersReferenceIncoming, paymentStatusResponseBodyInner.sendersReferenceIncoming) &&
        Objects.equals(this.transactionCurrency, paymentStatusResponseBodyInner.transactionCurrency) &&
        Objects.equals(this.transactionAmount, paymentStatusResponseBodyInner.transactionAmount) &&
        Objects.equals(this.statusCode, paymentStatusResponseBodyInner.statusCode) &&
        Objects.equals(this.statusDescription, paymentStatusResponseBodyInner.statusDescription) &&
        Objects.equals(this.errorCode, paymentStatusResponseBodyInner.errorCode) &&
        Objects.equals(this.additionalInformation, paymentStatusResponseBodyInner.additionalInformation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(companyId, requestedExecutionDate, ftNumber, sendersReferenceIncoming, transactionCurrency, transactionAmount, statusCode, statusDescription, errorCode, additionalInformation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentStatusResponseBodyInner {\n");
    sb.append("    companyId: ").append(toIndentedString(companyId)).append("\n");
    sb.append("    requestedExecutionDate: ").append(toIndentedString(requestedExecutionDate)).append("\n");
    sb.append("    ftNumber: ").append(toIndentedString(ftNumber)).append("\n");
    sb.append("    sendersReferenceIncoming: ").append(toIndentedString(sendersReferenceIncoming)).append("\n");
    sb.append("    transactionCurrency: ").append(toIndentedString(transactionCurrency)).append("\n");
    sb.append("    transactionAmount: ").append(toIndentedString(transactionAmount)).append("\n");
    sb.append("    statusCode: ").append(toIndentedString(statusCode)).append("\n");
    sb.append("    statusDescription: ").append(toIndentedString(statusDescription)).append("\n");
    sb.append("    errorCode: ").append(toIndentedString(errorCode)).append("\n");
    sb.append("    additionalInformation: ").append(toIndentedString(additionalInformation)).append("\n");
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

