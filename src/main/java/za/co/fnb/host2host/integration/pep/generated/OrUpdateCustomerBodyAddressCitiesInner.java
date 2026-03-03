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
 * OrUpdateCustomerBodyAddressCitiesInner
 */

@JsonTypeName("OrUpdateCustomerBody_addressCities_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyAddressCitiesInner {

  private String addressCity;

  public OrUpdateCustomerBodyAddressCitiesInner addressCity(String addressCity) {
    this.addressCity = addressCity;
    return this;
  }

  /**
   * The town and/or city component of the base address of a customer
   * @return addressCity
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "addressCity", description = "The town and/or city component of the base address of a customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("addressCity")
  public String getAddressCity() {
    return addressCity;
  }

  public void setAddressCity(String addressCity) {
    this.addressCity = addressCity;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyAddressCitiesInner orUpdateCustomerBodyAddressCitiesInner = (OrUpdateCustomerBodyAddressCitiesInner) o;
    return Objects.equals(this.addressCity, orUpdateCustomerBodyAddressCitiesInner.addressCity);
  }

  @Override
  public int hashCode() {
    return Objects.hash(addressCity);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyAddressCitiesInner {\n");
    sb.append("    addressCity: ").append(toIndentedString(addressCity)).append("\n");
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

