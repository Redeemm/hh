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
 * CreatePaymentOrderBodyAdditionalInformationsInner
 */

@JsonTypeName("createPaymentOrderBody_additionalInformations_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyAdditionalInformationsInner {

  private String additionalInformation;

  public CreatePaymentOrderBodyAdditionalInformationsInner additionalInformation(String additionalInformation) {
    this.additionalInformation = additionalInformation;
    return this;
  }

  /**
   * Additional Information provided to add context
   * @return additionalInformation
  */
  @Size(min = 0, max = 65) 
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
    CreatePaymentOrderBodyAdditionalInformationsInner createPaymentOrderBodyAdditionalInformationsInner = (CreatePaymentOrderBodyAdditionalInformationsInner) o;
    return Objects.equals(this.additionalInformation, createPaymentOrderBodyAdditionalInformationsInner.additionalInformation);
  }

  @Override
  public int hashCode() {
    return Objects.hash(additionalInformation);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyAdditionalInformationsInner {\n");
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

