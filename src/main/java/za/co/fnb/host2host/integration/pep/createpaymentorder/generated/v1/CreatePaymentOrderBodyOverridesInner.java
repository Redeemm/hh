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
 * CreatePaymentOrderBodyOverridesInner
 */

@JsonTypeName("createPaymentOrderBody_overrides_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyOverridesInner {

  private String override;

  public CreatePaymentOrderBodyOverridesInner override(String override) {
    this.override = override;
    return this;
  }

  /**
   * The override message is captured  that was generated at the time of commitment of the transaction to the database.
   * @return override
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "override", description = "The override message is captured  that was generated at the time of commitment of the transaction to the database.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("override")
  public String getOverride() {
    return override;
  }

  public void setOverride(String override) {
    this.override = override;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyOverridesInner createPaymentOrderBodyOverridesInner = (CreatePaymentOrderBodyOverridesInner) o;
    return Objects.equals(this.override, createPaymentOrderBodyOverridesInner.override);
  }

  @Override
  public int hashCode() {
    return Objects.hash(override);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyOverridesInner {\n");
    sb.append("    override: ").append(toIndentedString(override)).append("\n");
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

