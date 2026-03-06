package za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import za.co.fnb.host2host.integration.pep.getaccountdetails.generated.v1.QueryHeaderAudit;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * QueryHeader
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T11:17:45.197619Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class QueryHeader {

  private QueryHeaderAudit audit;

  private String status;

  private Integer pageSize;

  private Integer pageStart;

  private Integer totalSize;

  private String pageToken;

  public QueryHeader audit(QueryHeaderAudit audit) {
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
  public QueryHeaderAudit getAudit() {
    return audit;
  }

  public void setAudit(QueryHeaderAudit audit) {
    this.audit = audit;
  }

  public QueryHeader status(String status) {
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

  public QueryHeader pageSize(Integer pageSize) {
    this.pageSize = pageSize;
    return this;
  }

  /**
   * The total number of records per page
   * @return pageSize
  */
  
  @Schema(name = "page_size", description = "The total number of records per page", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("page_size")
  public Integer getPageSize() {
    return pageSize;
  }

  public void setPageSize(Integer pageSize) {
    this.pageSize = pageSize;
  }

  public QueryHeader pageStart(Integer pageStart) {
    this.pageStart = pageStart;
    return this;
  }

  /**
   * The record from which the response should be displayed
   * @return pageStart
  */
  
  @Schema(name = "page_start", description = "The record from which the response should be displayed", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("page_start")
  public Integer getPageStart() {
    return pageStart;
  }

  public void setPageStart(Integer pageStart) {
    this.pageStart = pageStart;
  }

  public QueryHeader totalSize(Integer totalSize) {
    this.totalSize = totalSize;
    return this;
  }

  /**
   * The total number of records present
   * @return totalSize
  */
  
  @Schema(name = "total_size", description = "The total number of records present", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("total_size")
  public Integer getTotalSize() {
    return totalSize;
  }

  public void setTotalSize(Integer totalSize) {
    this.totalSize = totalSize;
  }

  public QueryHeader pageToken(String pageToken) {
    this.pageToken = pageToken;
    return this;
  }

  /**
   * Unique id expected to get as part of response from Transact on every enquiry request
   * @return pageToken
  */
  
  @Schema(name = "page_token", description = "Unique id expected to get as part of response from Transact on every enquiry request", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("page_token")
  public String getPageToken() {
    return pageToken;
  }

  public void setPageToken(String pageToken) {
    this.pageToken = pageToken;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    QueryHeader queryHeader = (QueryHeader) o;
    return Objects.equals(this.audit, queryHeader.audit) &&
        Objects.equals(this.status, queryHeader.status) &&
        Objects.equals(this.pageSize, queryHeader.pageSize) &&
        Objects.equals(this.pageStart, queryHeader.pageStart) &&
        Objects.equals(this.totalSize, queryHeader.totalSize) &&
        Objects.equals(this.pageToken, queryHeader.pageToken);
  }

  @Override
  public int hashCode() {
    return Objects.hash(audit, status, pageSize, pageStart, totalSize, pageToken);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class QueryHeader {\n");
    sb.append("    audit: ").append(toIndentedString(audit)).append("\n");
    sb.append("    status: ").append(toIndentedString(status)).append("\n");
    sb.append("    pageSize: ").append(toIndentedString(pageSize)).append("\n");
    sb.append("    pageStart: ").append(toIndentedString(pageStart)).append("\n");
    sb.append("    totalSize: ").append(toIndentedString(totalSize)).append("\n");
    sb.append("    pageToken: ").append(toIndentedString(pageToken)).append("\n");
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

