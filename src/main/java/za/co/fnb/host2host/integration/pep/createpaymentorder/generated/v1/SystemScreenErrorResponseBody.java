package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.SystemScreenErrorResponseBodyErrorDetailsInner;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * SystemScreenErrorResponseBody
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class SystemScreenErrorResponseBody {

  @Valid
  private List<@Valid SystemScreenErrorResponseBodyErrorDetailsInner> errorDetails = new ArrayList<>();

  private String type;

  public SystemScreenErrorResponseBody errorDetails(List<@Valid SystemScreenErrorResponseBodyErrorDetailsInner> errorDetails) {
    this.errorDetails = errorDetails;
    return this;
  }

  public SystemScreenErrorResponseBody addErrorDetailsItem(SystemScreenErrorResponseBodyErrorDetailsInner errorDetailsItem) {
    if (this.errorDetails == null) {
      this.errorDetails = new ArrayList<>();
    }
    this.errorDetails.add(errorDetailsItem);
    return this;
  }

  /**
   * Get errorDetails
   * @return errorDetails
  */
  @Valid 
  @Schema(name = "errorDetails", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("errorDetails")
  public List<@Valid SystemScreenErrorResponseBodyErrorDetailsInner> getErrorDetails() {
    return errorDetails;
  }

  public void setErrorDetails(List<@Valid SystemScreenErrorResponseBodyErrorDetailsInner> errorDetails) {
    this.errorDetails = errorDetails;
  }

  public SystemScreenErrorResponseBody type(String type) {
    this.type = type;
    return this;
  }

  /**
   * The identifier of error type: System
   * @return type
  */
  
  @Schema(name = "type", description = "The identifier of error type: System", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("type")
  public String getType() {
    return type;
  }

  public void setType(String type) {
    this.type = type;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    SystemScreenErrorResponseBody systemScreenErrorResponseBody = (SystemScreenErrorResponseBody) o;
    return Objects.equals(this.errorDetails, systemScreenErrorResponseBody.errorDetails) &&
        Objects.equals(this.type, systemScreenErrorResponseBody.type);
  }

  @Override
  public int hashCode() {
    return Objects.hash(errorDetails, type);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class SystemScreenErrorResponseBody {\n");
    sb.append("    errorDetails: ").append(toIndentedString(errorDetails)).append("\n");
    sb.append("    type: ").append(toIndentedString(type)).append("\n");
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

