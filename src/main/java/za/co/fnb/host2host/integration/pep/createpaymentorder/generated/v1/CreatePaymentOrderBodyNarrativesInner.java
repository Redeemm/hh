package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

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
 * CreatePaymentOrderBodyNarrativesInner
 */

@JsonTypeName("createPaymentOrderBody_narratives_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyNarrativesInner {

  private String narrative;

  public CreatePaymentOrderBodyNarrativesInner narrative(String narrative) {
    this.narrative = narrative;
    return this;
  }

  /**
   * The additional text printed on descriptive statements in addition to the standard narrative and/or reference
   * @return narrative
  */
  @Size(min = 0, max = 65) 
  @Schema(name = "narrative", description = "The additional text printed on descriptive statements in addition to the standard narrative and/or reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("narrative")
  public String getNarrative() {
    return narrative;
  }

  public void setNarrative(String narrative) {
    this.narrative = narrative;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyNarrativesInner createPaymentOrderBodyNarrativesInner = (CreatePaymentOrderBodyNarrativesInner) o;
    return Objects.equals(this.narrative, createPaymentOrderBodyNarrativesInner.narrative);
  }

  @Override
  public int hashCode() {
    return Objects.hash(narrative);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyNarrativesInner {\n");
    sb.append("    narrative: ").append(toIndentedString(narrative)).append("\n");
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

