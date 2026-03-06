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
 * CreatePaymentOrderBodyContextValuesInner
 */

@JsonTypeName("createPaymentOrderBody_contextValues_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyContextValuesInner {

  private String contextValue;

  public CreatePaymentOrderBodyContextValuesInner contextValue(String contextValue) {
    this.contextValue = contextValue;
    return this;
  }

  /**
   * Field value returned by the payment engine (TPH) for information or further processing.
   * @return contextValue
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "contextValue", description = "Field value returned by the payment engine (TPH) for information or further processing.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contextValue")
  public String getContextValue() {
    return contextValue;
  }

  public void setContextValue(String contextValue) {
    this.contextValue = contextValue;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyContextValuesInner createPaymentOrderBodyContextValuesInner = (CreatePaymentOrderBodyContextValuesInner) o;
    return Objects.equals(this.contextValue, createPaymentOrderBodyContextValuesInner.contextValue);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contextValue);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyContextValuesInner {\n");
    sb.append("    contextValue: ").append(toIndentedString(contextValue)).append("\n");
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

