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
 * OrUpdateCustomerBodyCommunicationDevicesInner
 */

@JsonTypeName("OrUpdateCustomerBody_communicationDevices_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyCommunicationDevicesInner {

  private String phoneNumber;

  private String smsNumber;

  private String email;

  private String communicationType;

  private String preferredChannel;

  public OrUpdateCustomerBodyCommunicationDevicesInner phoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
    return this;
  }

  /**
   * The phone number of the customer or prospect
   * @return phoneNumber
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "phoneNumber", description = "The phone number of the customer or prospect", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("phoneNumber")
  public String getPhoneNumber() {
    return phoneNumber;
  }

  public void setPhoneNumber(String phoneNumber) {
    this.phoneNumber = phoneNumber;
  }

  public OrUpdateCustomerBodyCommunicationDevicesInner smsNumber(String smsNumber) {
    this.smsNumber = smsNumber;
    return this;
  }

  /**
   * The mobile SMS number of the customer
   * @return smsNumber
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "smsNumber", description = "The mobile SMS number of the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("smsNumber")
  public String getSmsNumber() {
    return smsNumber;
  }

  public void setSmsNumber(String smsNumber) {
    this.smsNumber = smsNumber;
  }

  public OrUpdateCustomerBodyCommunicationDevicesInner email(String email) {
    this.email = email;
    return this;
  }

  /**
   * Email Identifier of the Customer
   * @return email
  */
  @Size(min = 0, max = 50) 
  @Schema(name = "email", description = "Email Identifier of the Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("email")
  public String getEmail() {
    return email;
  }

  public void setEmail(String email) {
    this.email = email;
  }

  public OrUpdateCustomerBodyCommunicationDevicesInner communicationType(String communicationType) {
    this.communicationType = communicationType;
    return this;
  }

  /**
   * Communication type to the customer, as defined by the institution. E.g. Proposal, Alert, Campaign, New Product Update, Robinson List, Statement.
   * @return communicationType
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "communicationType", description = "Communication type to the customer, as defined by the institution. E.g. Proposal, Alert, Campaign, New Product Update, Robinson List, Statement.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("communicationType")
  public String getCommunicationType() {
    return communicationType;
  }

  public void setCommunicationType(String communicationType) {
    this.communicationType = communicationType;
  }

  public OrUpdateCustomerBodyCommunicationDevicesInner preferredChannel(String preferredChannel) {
    this.preferredChannel = preferredChannel;
    return this;
  }

  /**
   * Preferred method of contact to the customer
   * @return preferredChannel
  */
  @Size(min = 0, max = 20) 
  @Schema(name = "preferredChannel", description = "Preferred method of contact to the customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("preferredChannel")
  public String getPreferredChannel() {
    return preferredChannel;
  }

  public void setPreferredChannel(String preferredChannel) {
    this.preferredChannel = preferredChannel;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyCommunicationDevicesInner orUpdateCustomerBodyCommunicationDevicesInner = (OrUpdateCustomerBodyCommunicationDevicesInner) o;
    return Objects.equals(this.phoneNumber, orUpdateCustomerBodyCommunicationDevicesInner.phoneNumber) &&
        Objects.equals(this.smsNumber, orUpdateCustomerBodyCommunicationDevicesInner.smsNumber) &&
        Objects.equals(this.email, orUpdateCustomerBodyCommunicationDevicesInner.email) &&
        Objects.equals(this.communicationType, orUpdateCustomerBodyCommunicationDevicesInner.communicationType) &&
        Objects.equals(this.preferredChannel, orUpdateCustomerBodyCommunicationDevicesInner.preferredChannel);
  }

  @Override
  public int hashCode() {
    return Objects.hash(phoneNumber, smsNumber, email, communicationType, preferredChannel);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyCommunicationDevicesInner {\n");
    sb.append("    phoneNumber: ").append(toIndentedString(phoneNumber)).append("\n");
    sb.append("    smsNumber: ").append(toIndentedString(smsNumber)).append("\n");
    sb.append("    email: ").append(toIndentedString(email)).append("\n");
    sb.append("    communicationType: ").append(toIndentedString(communicationType)).append("\n");
    sb.append("    preferredChannel: ").append(toIndentedString(preferredChannel)).append("\n");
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

