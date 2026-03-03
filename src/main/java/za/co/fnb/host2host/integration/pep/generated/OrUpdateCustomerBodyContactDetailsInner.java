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
 * OrUpdateCustomerBodyContactDetailsInner
 */

@JsonTypeName("OrUpdateCustomerBody_contactDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyContactDetailsInner {

  private String contactType;

  private String iddPrefixPhone;

  private String contactData;

  public OrUpdateCustomerBodyContactDetailsInner contactType(String contactType) {
    this.contactType = contactType;
    return this;
  }

  /**
   * Types of contacts available to users to communicate
   * @return contactType
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "contactType", description = "Types of contacts available to users to communicate", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactType")
  public String getContactType() {
    return contactType;
  }

  public void setContactType(String contactType) {
    this.contactType = contactType;
  }

  public OrUpdateCustomerBodyContactDetailsInner iddPrefixPhone(String iddPrefixPhone) {
    this.iddPrefixPhone = iddPrefixPhone;
    return this;
  }

  /**
   * Identifies the international calling prefix code of the phone or mobile number.
   * @return iddPrefixPhone
  */
  @Size(min = 0, max = 16) 
  @Schema(name = "iddPrefixPhone", description = "Identifies the international calling prefix code of the phone or mobile number.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("iddPrefixPhone")
  public String getIddPrefixPhone() {
    return iddPrefixPhone;
  }

  public void setIddPrefixPhone(String iddPrefixPhone) {
    this.iddPrefixPhone = iddPrefixPhone;
  }

  public OrUpdateCustomerBodyContactDetailsInner contactData(String contactData) {
    this.contactData = contactData;
    return this;
  }

  /**
   * Indicates the contact data of customer used for communication such as phone or mobile or e-mail address.
   * @return contactData
  */
  @Size(min = 0, max = 254) 
  @Schema(name = "contactData", description = "Indicates the contact data of customer used for communication such as phone or mobile or e-mail address.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contactData")
  public String getContactData() {
    return contactData;
  }

  public void setContactData(String contactData) {
    this.contactData = contactData;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyContactDetailsInner orUpdateCustomerBodyContactDetailsInner = (OrUpdateCustomerBodyContactDetailsInner) o;
    return Objects.equals(this.contactType, orUpdateCustomerBodyContactDetailsInner.contactType) &&
        Objects.equals(this.iddPrefixPhone, orUpdateCustomerBodyContactDetailsInner.iddPrefixPhone) &&
        Objects.equals(this.contactData, orUpdateCustomerBodyContactDetailsInner.contactData);
  }

  @Override
  public int hashCode() {
    return Objects.hash(contactType, iddPrefixPhone, contactData);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyContactDetailsInner {\n");
    sb.append("    contactType: ").append(toIndentedString(contactType)).append("\n");
    sb.append("    iddPrefixPhone: ").append(toIndentedString(iddPrefixPhone)).append("\n");
    sb.append("    contactData: ").append(toIndentedString(contactData)).append("\n");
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

