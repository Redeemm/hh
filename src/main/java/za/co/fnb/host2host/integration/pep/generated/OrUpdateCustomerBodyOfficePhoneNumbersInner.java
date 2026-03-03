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
 * OrUpdateCustomerBodyOfficePhoneNumbersInner
 */

@JsonTypeName("OrUpdateCustomerBody_officePhoneNumbers_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyOfficePhoneNumbersInner {

  private String officePhoneNumber;

  public OrUpdateCustomerBodyOfficePhoneNumbersInner officePhoneNumber(String officePhoneNumber) {
    this.officePhoneNumber = officePhoneNumber;
    return this;
  }

  /**
   * The office phone number of the customer
   * @return officePhoneNumber
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "officePhoneNumber", description = "The office phone number of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("officePhoneNumber")
  public String getOfficePhoneNumber() {
    return officePhoneNumber;
  }

  public void setOfficePhoneNumber(String officePhoneNumber) {
    this.officePhoneNumber = officePhoneNumber;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyOfficePhoneNumbersInner orUpdateCustomerBodyOfficePhoneNumbersInner = (OrUpdateCustomerBodyOfficePhoneNumbersInner) o;
    return Objects.equals(this.officePhoneNumber, orUpdateCustomerBodyOfficePhoneNumbersInner.officePhoneNumber);
  }

  @Override
  public int hashCode() {
    return Objects.hash(officePhoneNumber);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyOfficePhoneNumbersInner {\n");
    sb.append("    officePhoneNumber: ").append(toIndentedString(officePhoneNumber)).append("\n");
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

