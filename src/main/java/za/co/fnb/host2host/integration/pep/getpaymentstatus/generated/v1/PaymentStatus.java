package za.co.fnb.host2host.integration.pep.getpaymentstatus.generated.v1;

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
 * PaymentStatus
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:57:12.862707Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PaymentStatus {

  private String ftNumber;

  private String sendersReferenceIncoming;

  private Integer pageSize;

  private Integer pageStart;

  private String pageToken;

  private String credentials;

  private String companyId;

  private String deviceId;

  private String userRole;

  private Boolean disablePagination;

  public PaymentStatus ftNumber(String ftNumber) {
    this.ftNumber = ftNumber;
    return this;
  }

  /**
   * Deprecated - Transaction reference
   * @return ftNumber
  */
  
  @Schema(name = "FTNumber", description = "Deprecated - Transaction reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("FTNumber")
  public String getFtNumber() {
    return ftNumber;
  }

  public void setFtNumber(String ftNumber) {
    this.ftNumber = ftNumber;
  }

  public PaymentStatus sendersReferenceIncoming(String sendersReferenceIncoming) {
    this.sendersReferenceIncoming = sendersReferenceIncoming;
    return this;
  }

  /**
   * Deprecated - Sender reference incoming
   * @return sendersReferenceIncoming
  */
  
  @Schema(name = "SendersReferenceIncoming", description = "Deprecated - Sender reference incoming", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("SendersReferenceIncoming")
  public String getSendersReferenceIncoming() {
    return sendersReferenceIncoming;
  }

  public void setSendersReferenceIncoming(String sendersReferenceIncoming) {
    this.sendersReferenceIncoming = sendersReferenceIncoming;
  }

  public PaymentStatus pageSize(Integer pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  /**
   * 
   * @return pageSize
  */
  
  @Schema(name = "pageSize", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("pageSize")
  public Integer getPageSize() {
    return pageSize;
  }

  public void setPageSize(Integer pageSize) {
    this.pageSize = pageSize;
  }

  public PaymentStatus pageStart(Integer pageStart) {
    this.pageStart = pageStart;
    return this;
  }

  /**
   * 
   * @return pageStart
  */
  
  @Schema(name = "pageStart", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("pageStart")
  public Integer getPageStart() {
    return pageStart;
  }

  public void setPageStart(Integer pageStart) {
    this.pageStart = pageStart;
  }

  public PaymentStatus pageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  /**
   * 
   * @return pageToken
  */
  
  @Schema(name = "pageToken", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("pageToken")
  public String getPageToken() {
    return pageToken;
  }

  public void setPageToken(String pageToken) {
    this.pageToken = pageToken;
  }

  public PaymentStatus credentials(String credentials) {
    this.credentials = credentials;
    return this;
  }

  /**
   * Username and password to authenticate the API against core-banking.
   * @return credentials
  */
  
  @Schema(name = "credentials", description = "Username and password to authenticate the API against core-banking.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("credentials")
  public String getCredentials() {
    return credentials;
  }

  public void setCredentials(String credentials) {
    this.credentials = credentials;
  }

  public PaymentStatus companyId(String companyId) {
    this.companyId = companyId;
    return this;
  }

  /**
   * Identifier of the lead company of the underlying Entity/Company/Branch for the respective contract for customer data protection purposes. Example US0010001.
   * @return companyId
  */
  
  @Schema(name = "companyId", description = "Identifier of the lead company of the underlying Entity/Company/Branch for the respective contract for customer data protection purposes. Example US0010001.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("companyId")
  public String getCompanyId() {
    return companyId;
  }

  public void setCompanyId(String companyId) {
    this.companyId = companyId;
  }

  public PaymentStatus deviceId(String deviceId) {
    this.deviceId = deviceId;
    return this;
  }

  /**
   * Identifies the device type
   * @return deviceId
  */
  
  @Schema(name = "deviceId", description = "Identifies the device type", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("deviceId")
  public String getDeviceId() {
    return deviceId;
  }

  public void setDeviceId(String deviceId) {
    this.deviceId = deviceId;
  }

  public PaymentStatus userRole(String userRole) {
    this.userRole = userRole;
    return this;
  }

  /**
   * User who initiated the transaction
   * @return userRole
  */
  
  @Schema(name = "userRole", description = "User who initiated the transaction", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("userRole")
  public String getUserRole() {
    return userRole;
  }

  public void setUserRole(String userRole) {
    this.userRole = userRole;
  }

  public PaymentStatus disablePagination(Boolean disablePagination) {
    this.disablePagination = disablePagination;
    return this;
  }

  /**
   * Indicates the pagination header attributes availability. If set to 'true', it fetches all the data
   * @return disablePagination
  */
  
  @Schema(name = "disablePagination", description = "Indicates the pagination header attributes availability. If set to 'true', it fetches all the data", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("disablePagination")
  public Boolean getDisablePagination() {
    return disablePagination;
  }

  public void setDisablePagination(Boolean disablePagination) {
    this.disablePagination = disablePagination;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentStatus paymentStatus = (PaymentStatus) o;
    return Objects.equals(this.ftNumber, paymentStatus.ftNumber) &&
        Objects.equals(this.sendersReferenceIncoming, paymentStatus.sendersReferenceIncoming) &&
        Objects.equals(this.pageSize, paymentStatus.pageSize) &&
        Objects.equals(this.pageStart, paymentStatus.pageStart) &&
        Objects.equals(this.pageToken, paymentStatus.pageToken) &&
        Objects.equals(this.credentials, paymentStatus.credentials) &&
        Objects.equals(this.companyId, paymentStatus.companyId) &&
        Objects.equals(this.deviceId, paymentStatus.deviceId) &&
        Objects.equals(this.userRole, paymentStatus.userRole) &&
        Objects.equals(this.disablePagination, paymentStatus.disablePagination);
  }

  @Override
  public int hashCode() {
    return Objects.hash(ftNumber, sendersReferenceIncoming, pageSize, pageStart, pageToken, credentials, companyId, deviceId, userRole, disablePagination);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentStatus {\n");
    sb.append("    ftNumber: ").append(toIndentedString(ftNumber)).append("\n");
    sb.append("    sendersReferenceIncoming: ").append(toIndentedString(sendersReferenceIncoming)).append("\n");
    sb.append("    pageSize: ").append(toIndentedString(pageSize)).append("\n");
    sb.append("    pageStart: ").append(toIndentedString(pageStart)).append("\n");
    sb.append("    pageToken: ").append(toIndentedString(pageToken)).append("\n");
    sb.append("    credentials: ").append(toIndentedString(credentials)).append("\n");
    sb.append("    companyId: ").append(toIndentedString(companyId)).append("\n");
    sb.append("    deviceId: ").append(toIndentedString(deviceId)).append("\n");
    sb.append("    userRole: ").append(toIndentedString(userRole)).append("\n");
    sb.append("    disablePagination: ").append(toIndentedString(disablePagination)).append("\n");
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

