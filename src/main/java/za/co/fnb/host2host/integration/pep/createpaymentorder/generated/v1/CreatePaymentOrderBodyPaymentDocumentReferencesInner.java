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
 * CreatePaymentOrderBodyPaymentDocumentReferencesInner
 */

@JsonTypeName("createPaymentOrderBody_paymentDocumentReferences_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyPaymentDocumentReferencesInner {

  private String paymentDocumentReference;

  public CreatePaymentOrderBodyPaymentDocumentReferencesInner paymentDocumentReference(String paymentDocumentReference) {
    this.paymentDocumentReference = paymentDocumentReference;
    return this;
  }

  /**
   * Contains the reference of the document.
   * @return paymentDocumentReference
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "paymentDocumentReference", description = "Contains the reference of the document.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("paymentDocumentReference")
  public String getPaymentDocumentReference() {
    return paymentDocumentReference;
  }

  public void setPaymentDocumentReference(String paymentDocumentReference) {
    this.paymentDocumentReference = paymentDocumentReference;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyPaymentDocumentReferencesInner createPaymentOrderBodyPaymentDocumentReferencesInner = (CreatePaymentOrderBodyPaymentDocumentReferencesInner) o;
    return Objects.equals(this.paymentDocumentReference, createPaymentOrderBodyPaymentDocumentReferencesInner.paymentDocumentReference);
  }

  @Override
  public int hashCode() {
    return Objects.hash(paymentDocumentReference);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyPaymentDocumentReferencesInner {\n");
    sb.append("    paymentDocumentReference: ").append(toIndentedString(paymentDocumentReference)).append("\n");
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

