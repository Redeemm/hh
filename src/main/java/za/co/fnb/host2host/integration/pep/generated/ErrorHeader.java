package za.co.fnb.host2host.integration.pep.generated;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.generated.ScreenHeaderAudit;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ErrorHeader
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class ErrorHeader {

  private String id;

  private String status;

  private String transactionStatus;

  private String uniqueIdentifier;

  private ScreenHeaderAudit audit;

  public ErrorHeader id(String id) {
    this.id = id;
    return this;
  }

  /**
   * The Identifier of the record created
   * @return id
  */
  
  @Schema(name = "id", description = "The Identifier of the record created", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("id")
  public String getId() {
    return id;
  }

  public void setId(String id) {
    this.id = id;
  }

  public ErrorHeader status(String status) {
    this.status = status;
    return this;
  }

  /**
   * Status of the API(success/failed)
   * @return status
  */
  
  @Schema(name = "status", description = "Status of the API(success/failed)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("status")
  public String getStatus() {
    return status;
  }

  public void setStatus(String status) {
    this.status = status;
  }

  public ErrorHeader transactionStatus(String transactionStatus) {
    this.transactionStatus = transactionStatus;
    return this;
  }

  /**
   * The status of the transaction
   * @return transactionStatus
  */
  
  @Schema(name = "transactionStatus", description = "The status of the transaction", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("transactionStatus")
  public String getTransactionStatus() {
    return transactionStatus;
  }

  public void setTransactionStatus(String transactionStatus) {
    this.transactionStatus = transactionStatus;
  }

  public ErrorHeader uniqueIdentifier(String uniqueIdentifier) {
    this.uniqueIdentifier = uniqueIdentifier;
    return this;
  }

  /**
   * The unique identifier/Message Reference of the record created.
   * @return uniqueIdentifier
  */
  
  @Schema(name = "uniqueIdentifier", description = "The unique identifier/Message Reference of the record created.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("uniqueIdentifier")
  public String getUniqueIdentifier() {
    return uniqueIdentifier;
  }

  public void setUniqueIdentifier(String uniqueIdentifier) {
    this.uniqueIdentifier = uniqueIdentifier;
  }

  public ErrorHeader audit(ScreenHeaderAudit audit) {
    this.audit = audit;
    return this;
  }

  /**
   * Get audit
   * @return audit
  */
  @Valid 
  @Schema(name = "audit", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("audit")
  public ScreenHeaderAudit getAudit() {
    return audit;
  }

  public void setAudit(ScreenHeaderAudit audit) {
    this.audit = audit;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ErrorHeader errorHeader = (ErrorHeader) o;
    return Objects.equals(this.id, errorHeader.id) &&
        Objects.equals(this.status, errorHeader.status) &&
        Objects.equals(this.transactionStatus, errorHeader.transactionStatus) &&
        Objects.equals(this.uniqueIdentifier, errorHeader.uniqueIdentifier) &&
        Objects.equals(this.audit, errorHeader.audit);
  }

  @Override
  public int hashCode() {
    return Objects.hash(id, status, transactionStatus, uniqueIdentifier, audit);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ErrorHeader {\n");
    sb.append("    id: ").append(toIndentedString(id)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    transactionStatus: ").append(toIndentedString(transactionStatus)).append("\n");
    sb.append("    uniqueIdentifier: ").append(toIndentedString(uniqueIdentifier)).append("\n");
    sb.append("    audit: ").append(toIndentedString(audit)).append("\n");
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

