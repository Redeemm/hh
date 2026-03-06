package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.OverrideBodyOverrideDetailsInner;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OverrideBody
 */

@JsonTypeName("overrideBody")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OverrideBody {

  @Valid
  private List<@Valid OverrideBodyOverrideDetailsInner> overrideDetails = new ArrayList<>();

  public OverrideBody overrideDetails(List<@Valid OverrideBodyOverrideDetailsInner> overrideDetails) {
    this.overrideDetails = overrideDetails;
    return this;
  }

  public OverrideBody addOverrideDetailsItem(OverrideBodyOverrideDetailsInner overrideDetailsItem) {
    if (this.overrideDetails == null) {
      this.overrideDetails = new ArrayList<>();
    }
    this.overrideDetails.add(overrideDetailsItem);
    return this;
  }

  /**
   * Get overrideDetails
   * @return overrideDetails
  */
  @Valid 
  @Schema(name = "overrideDetails", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("overrideDetails")
  public List<@Valid OverrideBodyOverrideDetailsInner> getOverrideDetails() {
    return overrideDetails;
  }

  public void setOverrideDetails(List<@Valid OverrideBodyOverrideDetailsInner> overrideDetails) {
    this.overrideDetails = overrideDetails;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OverrideBody overrideBody = (OverrideBody) o;
    return Objects.equals(this.overrideDetails, overrideBody.overrideDetails);
  }

  @Override
  public int hashCode() {
    return Objects.hash(overrideDetails);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OverrideBody {\n");
    sb.append("    overrideDetails: ").append(toIndentedString(overrideDetails)).append("\n");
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

