package za.co.fnb.host2host.integration.pep.generated;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonTypeName;
import java.math.BigDecimal;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * OrUpdateCustomerBodyRelationshipDetailsInner
 */

@JsonTypeName("OrUpdateCustomerBody_relationshipDetails_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-03T10:01:13.680584Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class OrUpdateCustomerBodyRelationshipDetailsInner {

  private BigDecimal jointRelationCode;

  private BigDecimal jointCustomer;

  private BigDecimal reverseJointRelationCode;

  private BigDecimal jointRelationRoleId;

  private String jointRelationRoleNote;

  public OrUpdateCustomerBodyRelationshipDetailsInner jointRelationCode(BigDecimal jointRelationCode) {
    this.jointRelationCode = jointRelationCode;
    return this;
  }

  /**
   * The identifier of the relationship between joint holder and owner 
   * minimum: 0
   * maximum: 3
   * @return jointRelationCode
  */
  @Valid @DecimalMin("0") @DecimalMax("3") 
  @Schema(name = "jointRelationCode", description = "The identifier of the relationship between joint holder and owner ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("jointRelationCode")
  public BigDecimal getJointRelationCode() {
    return jointRelationCode;
  }

  public void setJointRelationCode(BigDecimal jointRelationCode) {
    this.jointRelationCode = jointRelationCode;
  }

  public OrUpdateCustomerBodyRelationshipDetailsInner jointCustomer(BigDecimal jointCustomer) {
    this.jointCustomer = jointCustomer;
    return this;
  }

  /**
   * Joint or related customer id
   * minimum: 0
   * maximum: 1E+1
   * @return jointCustomer
  */
  @Valid @DecimalMin("0") @DecimalMax("1E+1") 
  @Schema(name = "jointCustomer", description = "Joint or related customer id", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("jointCustomer")
  public BigDecimal getJointCustomer() {
    return jointCustomer;
  }

  public void setJointCustomer(BigDecimal jointCustomer) {
    this.jointCustomer = jointCustomer;
  }

  public OrUpdateCustomerBodyRelationshipDetailsInner reverseJointRelationCode(BigDecimal reverseJointRelationCode) {
    this.reverseJointRelationCode = reverseJointRelationCode;
    return this;
  }

  /**
   * Relationship code for the Related Customer
   * minimum: 0
   * maximum: 3
   * @return reverseJointRelationCode
  */
  @Valid @DecimalMin("0") @DecimalMax("3") 
  @Schema(name = "reverseJointRelationCode", description = "Relationship code for the Related Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reverseJointRelationCode")
  public BigDecimal getReverseJointRelationCode() {
    return reverseJointRelationCode;
  }

  public void setReverseJointRelationCode(BigDecimal reverseJointRelationCode) {
    this.reverseJointRelationCode = reverseJointRelationCode;
  }

  public OrUpdateCustomerBodyRelationshipDetailsInner jointRelationRoleId(BigDecimal jointRelationRoleId) {
    this.jointRelationRoleId = jointRelationRoleId;
    return this;
  }

  /**
   * Role of joint customer with the main customer
   * minimum: 0
   * maximum: 2E+1
   * @return jointRelationRoleId
  */
  @Valid @DecimalMin("0") @DecimalMax("2E+1") 
  @Schema(name = "jointRelationRoleId", description = "Role of joint customer with the main customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("jointRelationRoleId")
  public BigDecimal getJointRelationRoleId() {
    return jointRelationRoleId;
  }

  public void setJointRelationRoleId(BigDecimal jointRelationRoleId) {
    this.jointRelationRoleId = jointRelationRoleId;
  }

  public OrUpdateCustomerBodyRelationshipDetailsInner jointRelationRoleNote(String jointRelationRoleNote) {
    this.jointRelationRoleNote = jointRelationRoleNote;
    return this;
  }

  /**
   * Additional notes about the role
   * @return jointRelationRoleNote
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "jointRelationRoleNote", description = "Additional notes about the role", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("jointRelationRoleNote")
  public String getJointRelationRoleNote() {
    return jointRelationRoleNote;
  }

  public void setJointRelationRoleNote(String jointRelationRoleNote) {
    this.jointRelationRoleNote = jointRelationRoleNote;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    OrUpdateCustomerBodyRelationshipDetailsInner orUpdateCustomerBodyRelationshipDetailsInner = (OrUpdateCustomerBodyRelationshipDetailsInner) o;
    return Objects.equals(this.jointRelationCode, orUpdateCustomerBodyRelationshipDetailsInner.jointRelationCode) &&
        Objects.equals(this.jointCustomer, orUpdateCustomerBodyRelationshipDetailsInner.jointCustomer) &&
        Objects.equals(this.reverseJointRelationCode, orUpdateCustomerBodyRelationshipDetailsInner.reverseJointRelationCode) &&
        Objects.equals(this.jointRelationRoleId, orUpdateCustomerBodyRelationshipDetailsInner.jointRelationRoleId) &&
        Objects.equals(this.jointRelationRoleNote, orUpdateCustomerBodyRelationshipDetailsInner.jointRelationRoleNote);
  }

  @Override
  public int hashCode() {
    return Objects.hash(jointRelationCode, jointCustomer, reverseJointRelationCode, jointRelationRoleId, jointRelationRoleNote);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class OrUpdateCustomerBodyRelationshipDetailsInner {\n");
    sb.append("    jointRelationCode: ").append(toIndentedString(jointRelationCode)).append("\n");
    sb.append("    jointCustomer: ").append(toIndentedString(jointCustomer)).append("\n");
    sb.append("    reverseJointRelationCode: ").append(toIndentedString(reverseJointRelationCode)).append("\n");
    sb.append("    jointRelationRoleId: ").append(toIndentedString(jointRelationRoleId)).append("\n");
    sb.append("    jointRelationRoleNote: ").append(toIndentedString(jointRelationRoleNote)).append("\n");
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

