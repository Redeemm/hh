package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * ScreenHeaderAudit
 */

@JsonTypeName("ScreenHeader_audit")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class ScreenHeaderAudit {

  private Integer t24Time;

  private String versionNumber;

  private BigDecimal requestParseTime;

  private BigDecimal responseParseTime;

  public ScreenHeaderAudit t24Time(Integer t24Time) {
    this.t24Time = t24Time;
    return this;
  }

  /**
   * Time taken to response by T24
   * @return t24Time
  */
  
  @Schema(name = "T24_time", description = "Time taken to response by T24", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("T24_time")
  public Integer getT24Time() {
    return t24Time;
  }

  public void setT24Time(Integer t24Time) {
    this.t24Time = t24Time;
  }

  public ScreenHeaderAudit versionNumber(String versionNumber) {
    this.versionNumber = versionNumber;
    return this;
  }

  /**
   * The CURR.NO. of the record
   * @return versionNumber
  */
  
  @Schema(name = "versionNumber", description = "The CURR.NO. of the record", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("versionNumber")
  public String getVersionNumber() {
    return versionNumber;
  }

  public void setVersionNumber(String versionNumber) {
    this.versionNumber = versionNumber;
  }

  public ScreenHeaderAudit requestParseTime(BigDecimal requestParseTime) {
    this.requestParseTime = requestParseTime;
    return this;
  }

  /**
   * Time taken to parse the request by IRIS
   * @return requestParseTime
  */
  @Valid 
  @Schema(name = "requestParse_time", description = "Time taken to parse the request by IRIS", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requestParse_time")
  public BigDecimal getRequestParseTime() {
    return requestParseTime;
  }

  public void setRequestParseTime(BigDecimal requestParseTime) {
    this.requestParseTime = requestParseTime;
  }

  public ScreenHeaderAudit responseParseTime(BigDecimal responseParseTime) {
    this.responseParseTime = responseParseTime;
    return this;
  }

  /**
   * Time taken to parse the response by IRIS
   * @return responseParseTime
  */
  @Valid 
  @Schema(name = "responseParse_time", description = "Time taken to parse the response by IRIS", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("responseParse_time")
  public BigDecimal getResponseParseTime() {
    return responseParseTime;
  }

  public void setResponseParseTime(BigDecimal responseParseTime) {
    this.responseParseTime = responseParseTime;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    ScreenHeaderAudit screenHeaderAudit = (ScreenHeaderAudit) o;
    return Objects.equals(this.t24Time, screenHeaderAudit.t24Time) &&
        Objects.equals(this.versionNumber, screenHeaderAudit.versionNumber) &&
        Objects.equals(this.requestParseTime, screenHeaderAudit.requestParseTime) &&
        Objects.equals(this.responseParseTime, screenHeaderAudit.responseParseTime);
  }

  @Override
  public int hashCode() {
    return Objects.hash(t24Time, versionNumber, requestParseTime, responseParseTime);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class ScreenHeaderAudit {\n");
    sb.append("    t24Time: ").append(toIndentedString(t24Time)).append("\n");
    sb.append("    versionNumber: ").append(toIndentedString(versionNumber)).append("\n");
    sb.append("    requestParseTime: ").append(toIndentedString(requestParseTime)).append("\n");
    sb.append("    responseParseTime: ").append(toIndentedString(responseParseTime)).append("\n");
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

