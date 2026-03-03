package za.co.fnb.host2host.integration.pep.generated;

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
 * OrUpdateCustomerBodyCustomerNamesInner
 */

@JsonTypeName("OrUpdateCustomerBody_customerNames_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyCustomerNamesInner {

  private String customerName;

  private String customerNameAdditional;

  public OrUpdateCustomerBodyCustomerNamesInner customerName(String customerName) {
    this.customerName = customerName;
    return this;
  }

  /**
   * Name of the customer
   * @return customerName
  */
  @Size(min = 0, max = 70) 
  @Schema(name = "customerName", description = "Name of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerName")
  public String getCustomerName() {
    return customerName;
  }

  public void setCustomerName(String customerName) {
    this.customerName = customerName;
  }

  public OrUpdateCustomerBodyCustomerNamesInner customerNameAdditional(String customerNameAdditional) {
    this.customerNameAdditional = customerNameAdditional;
    return this;
  }

  /**
   * Continuation/Extension to the Customer Name.
   * @return customerNameAdditional
  */
  @Size(min = 0, max = 70) 
  @Schema(name = "customerNameAdditional", description = "Continuation/Extension to the Customer Name.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("customerNameAdditional")
  public String getCustomerNameAdditional() {
    return customerNameAdditional;
  }

  public void setCustomerNameAdditional(String customerNameAdditional) {
    this.customerNameAdditional = customerNameAdditional;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyCustomerNamesInner orUpdateCustomerBodyCustomerNamesInner = (OrUpdateCustomerBodyCustomerNamesInner) o;
    return Objects.equals(this.customerName, orUpdateCustomerBodyCustomerNamesInner.customerName) &&
        Objects.equals(this.customerNameAdditional, orUpdateCustomerBodyCustomerNamesInner.customerNameAdditional);
  }

  @Override
  public int hashCode() {
    return Objects.hash(customerName, customerNameAdditional);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyCustomerNamesInner {\n");
    sb.append("    customerName: ").append(toIndentedString(customerName)).append("\n");
    sb.append("    customerNameAdditional: ").append(toIndentedString(customerNameAdditional)).append("\n");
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

