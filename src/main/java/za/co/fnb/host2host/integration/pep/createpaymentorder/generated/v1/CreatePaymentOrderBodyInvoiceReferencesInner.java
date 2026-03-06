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
 * CreatePaymentOrderBodyInvoiceReferencesInner
 */

@JsonTypeName("createPaymentOrderBody_invoiceReferences_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyInvoiceReferencesInner {

  private String invoiceReference;

  public CreatePaymentOrderBodyInvoiceReferencesInner invoiceReference(String invoiceReference) {
    this.invoiceReference = invoiceReference;
    return this;
  }

  /**
   * It provides the reference of the invoice 
   * @return invoiceReference
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "invoiceReference", description = "It provides the reference of the invoice ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("invoiceReference")
  public String getInvoiceReference() {
    return invoiceReference;
  }

  public void setInvoiceReference(String invoiceReference) {
    this.invoiceReference = invoiceReference;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyInvoiceReferencesInner createPaymentOrderBodyInvoiceReferencesInner = (CreatePaymentOrderBodyInvoiceReferencesInner) o;
    return Objects.equals(this.invoiceReference, createPaymentOrderBodyInvoiceReferencesInner.invoiceReference);
  }

  @Override
  public int hashCode() {
    return Objects.hash(invoiceReference);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyInvoiceReferencesInner {\n");
    sb.append("    invoiceReference: ").append(toIndentedString(invoiceReference)).append("\n");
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

