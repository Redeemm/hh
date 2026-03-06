package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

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
 * CreatePaymentOrderBodyChargesInner
 */

@JsonTypeName("createPaymentOrderBody_charges_inner")
@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class CreatePaymentOrderBodyChargesInner {

  private String chargeType;

  private String chargeName;

  private String chargeCurrency;

  private BigDecimal chargeAmount;

  private String chargeAccountCurrencyAmount;

  public CreatePaymentOrderBodyChargesInner chargeType(String chargeType) {
    this.chargeType = chargeType;
    return this;
  }

  /**
   * Indicates the charge types which are applicable for the transaction. Example: CORRBKCHG
   * @return chargeType
  */
  @Size(min = 0, max = 20) 
  @Schema(name = "chargeType", description = "Indicates the charge types which are applicable for the transaction. Example: CORRBKCHG", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeType")
  public String getChargeType() {
    return chargeType;
  }

  public void setChargeType(String chargeType) {
    this.chargeType = chargeType;
  }

  public CreatePaymentOrderBodyChargesInner chargeName(String chargeName) {
    this.chargeName = chargeName;
    return this;
  }

  /**
   * The description of the charge to be taken for payment
   * @return chargeName
  */
  @Size(min = 0, max = 50) 
  @Schema(name = "chargeName", description = "The description of the charge to be taken for payment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeName")
  public String getChargeName() {
    return chargeName;
  }

  public void setChargeName(String chargeName) {
    this.chargeName = chargeName;
  }

  public CreatePaymentOrderBodyChargesInner chargeCurrency(String chargeCurrency) {
    this.chargeCurrency = chargeCurrency;
    return this;
  }

  /**
   * Indicates the currency code of the charge account from where the fee is deducted
   * @return chargeCurrency
  */
  @Size(min = 0, max = 14) 
  @Schema(name = "chargeCurrency", description = "Indicates the currency code of the charge account from where the fee is deducted", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeCurrency")
  public String getChargeCurrency() {
    return chargeCurrency;
  }

  public void setChargeCurrency(String chargeCurrency) {
    this.chargeCurrency = chargeCurrency;
  }

  public CreatePaymentOrderBodyChargesInner chargeAmount(BigDecimal chargeAmount) {
    this.chargeAmount = chargeAmount;
    return this;
  }

  /**
   * Retrieves the Charge Amount after redeem
   * minimum: 0
   * maximum: 19
   * @return chargeAmount
  */
  @Valid @DecimalMin("0") @DecimalMax("19") 
  @Schema(name = "chargeAmount", description = "Retrieves the Charge Amount after redeem", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeAmount")
  public BigDecimal getChargeAmount() {
    return chargeAmount;
  }

  public void setChargeAmount(BigDecimal chargeAmount) {
    this.chargeAmount = chargeAmount;
  }

  public CreatePaymentOrderBodyChargesInner chargeAccountCurrencyAmount(String chargeAccountCurrencyAmount) {
    this.chargeAccountCurrencyAmount = chargeAccountCurrencyAmount;
    return this;
  }

  /**
   * Holds the charge to be applied for the corresponding charge type for the order in the currency of the charge account
   * @return chargeAccountCurrencyAmount
  */
  @Size(min = 0, max = 27) 
  @Schema(name = "chargeAccountCurrencyAmount", description = "Holds the charge to be applied for the corresponding charge type for the order in the currency of the charge account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeAccountCurrencyAmount")
  public String getChargeAccountCurrencyAmount() {
    return chargeAccountCurrencyAmount;
  }

  public void setChargeAccountCurrencyAmount(String chargeAccountCurrencyAmount) {
    this.chargeAccountCurrencyAmount = chargeAccountCurrencyAmount;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    CreatePaymentOrderBodyChargesInner createPaymentOrderBodyChargesInner = (CreatePaymentOrderBodyChargesInner) o;
    return Objects.equals(this.chargeType, createPaymentOrderBodyChargesInner.chargeType) &&
        Objects.equals(this.chargeName, createPaymentOrderBodyChargesInner.chargeName) &&
        Objects.equals(this.chargeCurrency, createPaymentOrderBodyChargesInner.chargeCurrency) &&
        Objects.equals(this.chargeAmount, createPaymentOrderBodyChargesInner.chargeAmount) &&
        Objects.equals(this.chargeAccountCurrencyAmount, createPaymentOrderBodyChargesInner.chargeAccountCurrencyAmount);
  }

  @Override
  public int hashCode() {
    return Objects.hash(chargeType, chargeName, chargeCurrency, chargeAmount, chargeAccountCurrencyAmount);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class CreatePaymentOrderBodyChargesInner {\n");
    sb.append("    chargeType: ").append(toIndentedString(chargeType)).append("\n");
    sb.append("    chargeName: ").append(toIndentedString(chargeName)).append("\n");
    sb.append("    chargeCurrency: ").append(toIndentedString(chargeCurrency)).append("\n");
    sb.append("    chargeAmount: ").append(toIndentedString(chargeAmount)).append("\n");
    sb.append("    chargeAccountCurrencyAmount: ").append(toIndentedString(chargeAccountCurrencyAmount)).append("\n");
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

