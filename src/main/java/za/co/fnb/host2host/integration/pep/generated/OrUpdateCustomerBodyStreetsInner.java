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
 * OrUpdateCustomerBodyStreetsInner
 */

@JsonTypeName("OrUpdateCustomerBody_streets_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyStreetsInner {

  private String street;

  public OrUpdateCustomerBodyStreetsInner street(String street) {
    this.street = street;
    return this;
  }

  /**
   * Contains the first line of customer's base address, example building number, street number etc.
   * @return street
  */
  @Size(min = 0, max = 70) 
  @Schema(name = "street", description = "Contains the first line of customer's base address, example building number, street number etc.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("street")
  public String getStreet() {
    return street;
  }

  public void setStreet(String street) {
    this.street = street;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyStreetsInner orUpdateCustomerBodyStreetsInner = (OrUpdateCustomerBodyStreetsInner) o;
    return Objects.equals(this.street, orUpdateCustomerBodyStreetsInner.street);
  }

  @Override
  public int hashCode() {
    return Objects.hash(street);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyStreetsInner {\n");
    sb.append("    street: ").append(toIndentedString(street)).append("\n");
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

