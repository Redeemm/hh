package za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1;

import java.net.URI;
import java.util.Objects;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.annotation.JsonCreator;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import org.springframework.format.annotation.DateTimeFormat;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyAccountWithInstitutionAddressesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyAdditionalInformationsInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyBeneficiaryAddressesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyChargesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyContextNamesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyContextValuesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyInvoiceReferencesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyMessageTypeInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyNarrativesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyOrderingPostAddrLineInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyOverridesInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyReasonsInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodyRemittanceInformationsInner;
import za.co.fnb.host2host.integration.pep.createpaymentorder.generated.v1.CreatePaymentOrderBodySignatoriesInner;
import java.time.OffsetDateTime;
import jakarta.validation.Valid;
import jakarta.validation.constraints.*;
import io.swagger.v3.oas.annotations.media.Schema;


import java.util.*;
import jakarta.annotation.Generated;

/**
 * PaymentOrderResponseBody
 */

@Generated(value = "org.openapitools.codegen.languages.SpringCodegen", date = "2026-03-04T10:51:13.949777Z[Africa/Accra]", comments = "Generator version: 7.5.0")
public class PaymentOrderResponseBody {

  @Valid
  private List<@Valid CreatePaymentOrderBodyNarrativesInner> narratives = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyAdditionalInformationsInner> additionalInformations = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyRemittanceInformationsInner> remittanceInformations = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyBeneficiaryAddressesInner> beneficiaryAddresses = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodySignatoriesInner> signatories = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyInvoiceReferencesInner> invoiceReferences = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyChargesInner> charges = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyOverridesInner> overrides = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyReasonsInner> reasons = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyAccountWithInstitutionAddressesInner> accountWithInstitutionAddresses = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyOrderingPostAddrLineInner> orderingPostAddrLine = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyContextNamesInner> contextNames = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyContextValuesInner> contextValues = new ArrayList<>();

  @Valid
  private List<@Valid CreatePaymentOrderBodyMessageTypeInner> messageType = new ArrayList<>();

  private String paymentOrderProductId;

  private String debitAccountId;

  private String debitAccountIBAN;

  private String debitCurrency;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate debitValueDate;

  private String creditAccountId;

  private String creditAccountIBAN;

  private String orderingCustomerId;

  private String orderingCustomerName;

  private String paymentCurrencyId;

  private BigDecimal amount;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate executionDate;

  private String treasuryRate;

  private String forexSpread;

  private String orderingPaymentFxCustomerRate;

  private String orderingPortfolio;

  private String creditPortfolio;

  private String orderingReference;

  private String chargeBearer;

  private String beneficiaryId;

  private String beneficiaryAccountId;

  private String beneficiaryBIC;

  private String beneficiaryName;

  private String accountWithBankBIC;

  private String beneficiaryBankClearingCode;

  private String accountWithBankClearingCode;

  private String clearingChannel;

  private String structuredCreditorReference;

  private String beneficiaryCountryCode;

  private String beneficiaryIBAN;

  private String accountWithBankIBAN;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate requiredCreditValueDate;

  private String purpose;

  private String structuredCommunicationCode;

  private String structuredIssuer;

  private String endToEndReference;

  private String instructionIdReference;

  private String termsAndConditions;

  private String indicativeRate;

  private String chargeAccountId;

  private String chargeAccountCurrencyId;

  @DateTimeFormat(iso = DateTimeFormat.ISO.DATE)
  private LocalDate creditValueDate;

  private String psDCompliant;

  private String totalDebitAmount;

  private String localInstrumentCode;

  private String recordStatus;

  private String bulkReference;

  private String bulkTypeId;

  private String action;

  private String cancelReason;

  private String cancelRemark;

  private String initiationTime;

  private String orderInitiationType;

  private String beneficiaryPhoneNumber;

  private String beneficiaryEmailId;

  private String accountWithBankCountryId;

  private String paymentRequestedForexCustomerRate;

  private String accountType;

  private String requestedAmount;

  private String requestedCurrency;

  private String preAuthorizationReference;

  private String sourceType;

  private String cutOffTime;

  private String simulatedAt;

  private String simulationChecked;

  private String lockedEventReference;

  private String simulationProduct;

  private String debtorAgent;

  private String messagePriority;

  private String country;

  private String intermediaryFiBicCode;

  private String intermediaryFiRoutingNo;

  private String creditorName;

  public PaymentOrderResponseBody narratives(List<@Valid CreatePaymentOrderBodyNarrativesInner> narratives) {
    this.narratives = narratives;
    return this;
  }

  public PaymentOrderResponseBody addNarrativesItem(CreatePaymentOrderBodyNarrativesInner narrativesItem) {
    if (this.narratives == null) {
      this.narratives = new ArrayList<>();
    }
    this.narratives.add(narrativesItem);
    return this;
  }

  /**
   * The additional text printed on descriptive statements in addition to the standard narrative and/or reference
   * @return narratives
  */
  @Valid 
  @Schema(name = "narratives", description = "The additional text printed on descriptive statements in addition to the standard narrative and/or reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("narratives")
  public List<@Valid CreatePaymentOrderBodyNarrativesInner> getNarratives() {
    return narratives;
  }

  public void setNarratives(List<@Valid CreatePaymentOrderBodyNarrativesInner> narratives) {
    this.narratives = narratives;
  }

  public PaymentOrderResponseBody additionalInformations(List<@Valid CreatePaymentOrderBodyAdditionalInformationsInner> additionalInformations) {
    this.additionalInformations = additionalInformations;
    return this;
  }

  public PaymentOrderResponseBody addAdditionalInformationsItem(CreatePaymentOrderBodyAdditionalInformationsInner additionalInformationsItem) {
    if (this.additionalInformations == null) {
      this.additionalInformations = new ArrayList<>();
    }
    this.additionalInformations.add(additionalInformationsItem);
    return this;
  }

  /**
   * Additional Information provided to add context
   * @return additionalInformations
  */
  @Valid 
  @Schema(name = "additionalInformations", description = "Additional Information provided to add context", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("additionalInformations")
  public List<@Valid CreatePaymentOrderBodyAdditionalInformationsInner> getAdditionalInformations() {
    return additionalInformations;
  }

  public void setAdditionalInformations(List<@Valid CreatePaymentOrderBodyAdditionalInformationsInner> additionalInformations) {
    this.additionalInformations = additionalInformations;
  }

  public PaymentOrderResponseBody remittanceInformations(List<@Valid CreatePaymentOrderBodyRemittanceInformationsInner> remittanceInformations) {
    this.remittanceInformations = remittanceInformations;
    return this;
  }

  public PaymentOrderResponseBody addRemittanceInformationsItem(CreatePaymentOrderBodyRemittanceInformationsInner remittanceInformationsItem) {
    if (this.remittanceInformations == null) {
      this.remittanceInformations = new ArrayList<>();
    }
    this.remittanceInformations.add(remittanceInformationsItem);
    return this;
  }

  /**
   * Indicates the remittance information that is supplied to enable the matching/reconciliation of an entry with the items that the payment is intended to settle, such as commercial invoices in an accounts' receivable system, in an unstructured form.
   * @return remittanceInformations
  */
  @Valid 
  @Schema(name = "remittanceInformations", description = "Indicates the remittance information that is supplied to enable the matching/reconciliation of an entry with the items that the payment is intended to settle, such as commercial invoices in an accounts' receivable system, in an unstructured form.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("remittanceInformations")
  public List<@Valid CreatePaymentOrderBodyRemittanceInformationsInner> getRemittanceInformations() {
    return remittanceInformations;
  }

  public void setRemittanceInformations(List<@Valid CreatePaymentOrderBodyRemittanceInformationsInner> remittanceInformations) {
    this.remittanceInformations = remittanceInformations;
  }

  public PaymentOrderResponseBody beneficiaryAddresses(List<@Valid CreatePaymentOrderBodyBeneficiaryAddressesInner> beneficiaryAddresses) {
    this.beneficiaryAddresses = beneficiaryAddresses;
    return this;
  }

  public PaymentOrderResponseBody addBeneficiaryAddressesItem(CreatePaymentOrderBodyBeneficiaryAddressesInner beneficiaryAddressesItem) {
    if (this.beneficiaryAddresses == null) {
      this.beneficiaryAddresses = new ArrayList<>();
    }
    this.beneficiaryAddresses.add(beneficiaryAddressesItem);
    return this;
  }

  /**
   * The address of the Beneficiary if the customer number of the Beneficiary is not known
   * @return beneficiaryAddresses
  */
  @Valid 
  @Schema(name = "beneficiaryAddresses", description = "The address of the Beneficiary if the customer number of the Beneficiary is not known", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryAddresses")
  public List<@Valid CreatePaymentOrderBodyBeneficiaryAddressesInner> getBeneficiaryAddresses() {
    return beneficiaryAddresses;
  }

  public void setBeneficiaryAddresses(List<@Valid CreatePaymentOrderBodyBeneficiaryAddressesInner> beneficiaryAddresses) {
    this.beneficiaryAddresses = beneficiaryAddresses;
  }

  public PaymentOrderResponseBody signatories(List<@Valid CreatePaymentOrderBodySignatoriesInner> signatories) {
    this.signatories = signatories;
    return this;
  }

  public PaymentOrderResponseBody addSignatoriesItem(CreatePaymentOrderBodySignatoriesInner signatoriesItem) {
    if (this.signatories == null) {
      this.signatories = new ArrayList<>();
    }
    this.signatories.add(signatoriesItem);
    return this;
  }

  /**
   * 
   * @return signatories
  */
  @Valid 
  @Schema(name = "signatories", description = "", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("signatories")
  public List<@Valid CreatePaymentOrderBodySignatoriesInner> getSignatories() {
    return signatories;
  }

  public void setSignatories(List<@Valid CreatePaymentOrderBodySignatoriesInner> signatories) {
    this.signatories = signatories;
  }

  public PaymentOrderResponseBody invoiceReferences(List<@Valid CreatePaymentOrderBodyInvoiceReferencesInner> invoiceReferences) {
    this.invoiceReferences = invoiceReferences;
    return this;
  }

  public PaymentOrderResponseBody addInvoiceReferencesItem(CreatePaymentOrderBodyInvoiceReferencesInner invoiceReferencesItem) {
    if (this.invoiceReferences == null) {
      this.invoiceReferences = new ArrayList<>();
    }
    this.invoiceReferences.add(invoiceReferencesItem);
    return this;
  }

  /**
   * It provides the reference of the invoice 
   * @return invoiceReferences
  */
  @Valid 
  @Schema(name = "invoiceReferences", description = "It provides the reference of the invoice ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("invoiceReferences")
  public List<@Valid CreatePaymentOrderBodyInvoiceReferencesInner> getInvoiceReferences() {
    return invoiceReferences;
  }

  public void setInvoiceReferences(List<@Valid CreatePaymentOrderBodyInvoiceReferencesInner> invoiceReferences) {
    this.invoiceReferences = invoiceReferences;
  }

  public PaymentOrderResponseBody charges(List<@Valid CreatePaymentOrderBodyChargesInner> charges) {
    this.charges = charges;
    return this;
  }

  public PaymentOrderResponseBody addChargesItem(CreatePaymentOrderBodyChargesInner chargesItem) {
    if (this.charges == null) {
      this.charges = new ArrayList<>();
    }
    this.charges.add(chargesItem);
    return this;
  }

  /**
   * Defines the charges collected for a transaction
   * @return charges
  */
  @Valid 
  @Schema(name = "charges", description = "Defines the charges collected for a transaction", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("charges")
  public List<@Valid CreatePaymentOrderBodyChargesInner> getCharges() {
    return charges;
  }

  public void setCharges(List<@Valid CreatePaymentOrderBodyChargesInner> charges) {
    this.charges = charges;
  }

  public PaymentOrderResponseBody overrides(List<@Valid CreatePaymentOrderBodyOverridesInner> overrides) {
    this.overrides = overrides;
    return this;
  }

  public PaymentOrderResponseBody addOverridesItem(CreatePaymentOrderBodyOverridesInner overridesItem) {
    if (this.overrides == null) {
      this.overrides = new ArrayList<>();
    }
    this.overrides.add(overridesItem);
    return this;
  }

  /**
   * The override message is captured  that was generated at the time of commitment of the transaction to the database.
   * @return overrides
  */
  @Valid 
  @Schema(name = "overrides", description = "The override message is captured  that was generated at the time of commitment of the transaction to the database.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("overrides")
  public List<@Valid CreatePaymentOrderBodyOverridesInner> getOverrides() {
    return overrides;
  }

  public void setOverrides(List<@Valid CreatePaymentOrderBodyOverridesInner> overrides) {
    this.overrides = overrides;
  }

  public PaymentOrderResponseBody reasons(List<@Valid CreatePaymentOrderBodyReasonsInner> reasons) {
    this.reasons = reasons;
    return this;
  }

  public PaymentOrderResponseBody addReasonsItem(CreatePaymentOrderBodyReasonsInner reasonsItem) {
    if (this.reasons == null) {
      this.reasons = new ArrayList<>();
    }
    this.reasons.add(reasonsItem);
    return this;
  }

  /**
   * Contains the reason for the creation of the Mandate
   * @return reasons
  */
  @Valid 
  @Schema(name = "reasons", description = "Contains the reason for the creation of the Mandate", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("reasons")
  public List<@Valid CreatePaymentOrderBodyReasonsInner> getReasons() {
    return reasons;
  }

  public void setReasons(List<@Valid CreatePaymentOrderBodyReasonsInner> reasons) {
    this.reasons = reasons;
  }

  public PaymentOrderResponseBody accountWithInstitutionAddresses(List<@Valid CreatePaymentOrderBodyAccountWithInstitutionAddressesInner> accountWithInstitutionAddresses) {
    this.accountWithInstitutionAddresses = accountWithInstitutionAddresses;
    return this;
  }

  public PaymentOrderResponseBody addAccountWithInstitutionAddressesItem(CreatePaymentOrderBodyAccountWithInstitutionAddressesInner accountWithInstitutionAddressesItem) {
    if (this.accountWithInstitutionAddresses == null) {
      this.accountWithInstitutionAddresses = new ArrayList<>();
    }
    this.accountWithInstitutionAddresses.add(accountWithInstitutionAddressesItem);
    return this;
  }

  /**
   * Contains the additional address lines of the account with institution.
   * @return accountWithInstitutionAddresses
  */
  @Valid 
  @Schema(name = "accountWithInstitutionAddresses", description = "Contains the additional address lines of the account with institution.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountWithInstitutionAddresses")
  public List<@Valid CreatePaymentOrderBodyAccountWithInstitutionAddressesInner> getAccountWithInstitutionAddresses() {
    return accountWithInstitutionAddresses;
  }

  public void setAccountWithInstitutionAddresses(List<@Valid CreatePaymentOrderBodyAccountWithInstitutionAddressesInner> accountWithInstitutionAddresses) {
    this.accountWithInstitutionAddresses = accountWithInstitutionAddresses;
  }

  public PaymentOrderResponseBody orderingPostAddrLine(List<@Valid CreatePaymentOrderBodyOrderingPostAddrLineInner> orderingPostAddrLine) {
    this.orderingPostAddrLine = orderingPostAddrLine;
    return this;
  }

  public PaymentOrderResponseBody addOrderingPostAddrLineItem(CreatePaymentOrderBodyOrderingPostAddrLineInner orderingPostAddrLineItem) {
    if (this.orderingPostAddrLine == null) {
      this.orderingPostAddrLine = new ArrayList<>();
    }
    this.orderingPostAddrLine.add(orderingPostAddrLineItem);
    return this;
  }

  /**
   * Get orderingPostAddrLine
   * @return orderingPostAddrLine
  */
  @Valid 
  @Schema(name = "orderingPostAddrLine", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderingPostAddrLine")
  public List<@Valid CreatePaymentOrderBodyOrderingPostAddrLineInner> getOrderingPostAddrLine() {
    return orderingPostAddrLine;
  }

  public void setOrderingPostAddrLine(List<@Valid CreatePaymentOrderBodyOrderingPostAddrLineInner> orderingPostAddrLine) {
    this.orderingPostAddrLine = orderingPostAddrLine;
  }

  public PaymentOrderResponseBody contextNames(List<@Valid CreatePaymentOrderBodyContextNamesInner> contextNames) {
    this.contextNames = contextNames;
    return this;
  }

  public PaymentOrderResponseBody addContextNamesItem(CreatePaymentOrderBodyContextNamesInner contextNamesItem) {
    if (this.contextNames == null) {
      this.contextNames = new ArrayList<>();
    }
    this.contextNames.add(contextNamesItem);
    return this;
  }

  /**
   * Field name returned by the payment engine (TPH) for information or further processing.
   * @return contextNames
  */
  @Valid 
  @Schema(name = "contextNames", description = "Field name returned by the payment engine (TPH) for information or further processing.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contextNames")
  public List<@Valid CreatePaymentOrderBodyContextNamesInner> getContextNames() {
    return contextNames;
  }

  public void setContextNames(List<@Valid CreatePaymentOrderBodyContextNamesInner> contextNames) {
    this.contextNames = contextNames;
  }

  public PaymentOrderResponseBody contextValues(List<@Valid CreatePaymentOrderBodyContextValuesInner> contextValues) {
    this.contextValues = contextValues;
    return this;
  }

  public PaymentOrderResponseBody addContextValuesItem(CreatePaymentOrderBodyContextValuesInner contextValuesItem) {
    if (this.contextValues == null) {
      this.contextValues = new ArrayList<>();
    }
    this.contextValues.add(contextValuesItem);
    return this;
  }

  /**
   * Field value returned by the payment engine (TPH) for information or further processing.
   * @return contextValues
  */
  @Valid 
  @Schema(name = "contextValues", description = "Field value returned by the payment engine (TPH) for information or further processing.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("contextValues")
  public List<@Valid CreatePaymentOrderBodyContextValuesInner> getContextValues() {
    return contextValues;
  }

  public void setContextValues(List<@Valid CreatePaymentOrderBodyContextValuesInner> contextValues) {
    this.contextValues = contextValues;
  }

  public PaymentOrderResponseBody messageType(List<@Valid CreatePaymentOrderBodyMessageTypeInner> messageType) {
    this.messageType = messageType;
    return this;
  }

  public PaymentOrderResponseBody addMessageTypeItem(CreatePaymentOrderBodyMessageTypeInner messageTypeItem) {
    if (this.messageType == null) {
      this.messageType = new ArrayList<>();
    }
    this.messageType.add(messageTypeItem);
    return this;
  }

  /**
   * Defines the type of swift messages that are sent or received for a transaction
   * @return messageType
  */
  @Valid 
  @Schema(name = "messageType", description = "Defines the type of swift messages that are sent or received for a transaction", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("messageType")
  public List<@Valid CreatePaymentOrderBodyMessageTypeInner> getMessageType() {
    return messageType;
  }

  public void setMessageType(List<@Valid CreatePaymentOrderBodyMessageTypeInner> messageType) {
    this.messageType = messageType;
  }

  public PaymentOrderResponseBody paymentOrderProductId(String paymentOrderProductId) {
    this.paymentOrderProductId = paymentOrderProductId;
    return this;
  }

  /**
   * Indicates the payment order product for which payment is initiated
   * @return paymentOrderProductId
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "paymentOrderProductId", description = "Indicates the payment order product for which payment is initiated", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("paymentOrderProductId")
  public String getPaymentOrderProductId() {
    return paymentOrderProductId;
  }

  public void setPaymentOrderProductId(String paymentOrderProductId) {
    this.paymentOrderProductId = paymentOrderProductId;
  }

  public PaymentOrderResponseBody debitAccountId(String debitAccountId) {
    this.debitAccountId = debitAccountId;
    return this;
  }

  /**
   * Indicates the debit account number of the payment or transaction.
   * @return debitAccountId
  */
  @Size(min = 0, max = 34) 
  @Schema(name = "debitAccountId", description = "Indicates the debit account number of the payment or transaction.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debitAccountId")
  public String getDebitAccountId() {
    return debitAccountId;
  }

  public void setDebitAccountId(String debitAccountId) {
    this.debitAccountId = debitAccountId;
  }

  public PaymentOrderResponseBody debitAccountIBAN(String debitAccountIBAN) {
    this.debitAccountIBAN = debitAccountIBAN;
    return this;
  }

  /**
   * International Bank Account Number (IBAN) of the debtor account, required only for International transfers/payments outside the Bank. For example: GB98 MIDL07009312345678, FR7630006000011234567890189
   * @return debitAccountIBAN
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "debitAccountIBAN", description = "International Bank Account Number (IBAN) of the debtor account, required only for International transfers/payments outside the Bank. For example: GB98 MIDL07009312345678, FR7630006000011234567890189", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debitAccountIBAN")
  public String getDebitAccountIBAN() {
    return debitAccountIBAN;
  }

  public void setDebitAccountIBAN(String debitAccountIBAN) {
    this.debitAccountIBAN = debitAccountIBAN;
  }

  public PaymentOrderResponseBody debitCurrency(String debitCurrency) {
    this.debitCurrency = debitCurrency;
    return this;
  }

  /**
   * Currency of the debit account. For example: USD, EUR etc.
   * @return debitCurrency
  */
  @Size(min = 0, max = 13) 
  @Schema(name = "debitCurrency", description = "Currency of the debit account. For example: USD, EUR etc.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debitCurrency")
  public String getDebitCurrency() {
    return debitCurrency;
  }

  public void setDebitCurrency(String debitCurrency) {
    this.debitCurrency = debitCurrency;
  }

  public PaymentOrderResponseBody debitValueDate(LocalDate debitValueDate) {
    this.debitValueDate = debitValueDate;
    return this;
  }

  /**
   * Date on which the amount will be debited for settlement
   * @return debitValueDate
  */
  @Valid 
  @Schema(name = "debitValueDate", description = "Date on which the amount will be debited for settlement", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debitValueDate")
  public LocalDate getDebitValueDate() {
    return debitValueDate;
  }

  public void setDebitValueDate(LocalDate debitValueDate) {
    this.debitValueDate = debitValueDate;
  }

  public PaymentOrderResponseBody creditAccountId(String creditAccountId) {
    this.creditAccountId = creditAccountId;
    return this;
  }

  /**
   * Credit account identifier of the payment or transaction
   * @return creditAccountId
  */
  @Size(min = 0, max = 19) 
  @Schema(name = "creditAccountId", description = "Credit account identifier of the payment or transaction", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("creditAccountId")
  public String getCreditAccountId() {
    return creditAccountId;
  }

  public void setCreditAccountId(String creditAccountId) {
    this.creditAccountId = creditAccountId;
  }

  public PaymentOrderResponseBody creditAccountIBAN(String creditAccountIBAN) {
    this.creditAccountIBAN = creditAccountIBAN;
    return this;
  }

  /**
   * Indicates the IBAN of the credit account
   * @return creditAccountIBAN
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "creditAccountIBAN", description = "Indicates the IBAN of the credit account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("creditAccountIBAN")
  public String getCreditAccountIBAN() {
    return creditAccountIBAN;
  }

  public void setCreditAccountIBAN(String creditAccountIBAN) {
    this.creditAccountIBAN = creditAccountIBAN;
  }

  public PaymentOrderResponseBody orderingCustomerId(String orderingCustomerId) {
    this.orderingCustomerId = orderingCustomerId;
    return this;
  }

  /**
   * Indicates the customer id for the ordering customer
   * @return orderingCustomerId
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "orderingCustomerId", description = "Indicates the customer id for the ordering customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderingCustomerId")
  public String getOrderingCustomerId() {
    return orderingCustomerId;
  }

  public void setOrderingCustomerId(String orderingCustomerId) {
    this.orderingCustomerId = orderingCustomerId;
  }

  public PaymentOrderResponseBody orderingCustomerName(String orderingCustomerName) {
    this.orderingCustomerName = orderingCustomerName;
    return this;
  }

  /**
   * Indicates the name of Ordering Customer
   * @return orderingCustomerName
  */
  @Size(min = 0, max = 140) 
  @Schema(name = "orderingCustomerName", description = "Indicates the name of Ordering Customer", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderingCustomerName")
  public String getOrderingCustomerName() {
    return orderingCustomerName;
  }

  public void setOrderingCustomerName(String orderingCustomerName) {
    this.orderingCustomerName = orderingCustomerName;
  }

  public PaymentOrderResponseBody paymentCurrencyId(String paymentCurrencyId) {
    this.paymentCurrencyId = paymentCurrencyId;
    return this;
  }

  /**
   * The currency of payment.
   * @return paymentCurrencyId
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "paymentCurrencyId", description = "The currency of payment.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("paymentCurrencyId")
  public String getPaymentCurrencyId() {
    return paymentCurrencyId;
  }

  public void setPaymentCurrencyId(String paymentCurrencyId) {
    this.paymentCurrencyId = paymentCurrencyId;
  }

  public PaymentOrderResponseBody amount(BigDecimal amount) {
    this.amount = amount;
    return this;
  }

  /**
   * This is the payment amount
   * minimum: 0
   * maximum: 19
   * @return amount
  */
  @Valid @DecimalMin("0") @DecimalMax("19") 
  @Schema(name = "amount", description = "This is the payment amount", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("amount")
  public BigDecimal getAmount() {
    return amount;
  }

  public void setAmount(BigDecimal amount) {
    this.amount = amount;
  }

  public PaymentOrderResponseBody executionDate(LocalDate executionDate) {
    this.executionDate = executionDate;
    return this;
  }

  /**
   * Date on which the transaction or payment gets processed, i.e. the processing date of the transaction.
   * @return executionDate
  */
  @Valid 
  @Schema(name = "executionDate", description = "Date on which the transaction or payment gets processed, i.e. the processing date of the transaction.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("executionDate")
  public LocalDate getExecutionDate() {
    return executionDate;
  }

  public void setExecutionDate(LocalDate executionDate) {
    this.executionDate = executionDate;
  }

  public PaymentOrderResponseBody treasuryRate(String treasuryRate) {
    this.treasuryRate = treasuryRate;
    return this;
  }

  /**
   * The Treasury rate for the conversion between payment currency and the ordering currency
   * @return treasuryRate
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "treasuryRate", description = "The Treasury rate for the conversion between payment currency and the ordering currency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("treasuryRate")
  public String getTreasuryRate() {
    return treasuryRate;
  }

  public void setTreasuryRate(String treasuryRate) {
    this.treasuryRate = treasuryRate;
  }

  public PaymentOrderResponseBody forexSpread(String forexSpread) {
    this.forexSpread = forexSpread;
    return this;
  }

  /**
   * The spread that is applied to the published internal exchange rates to derive the final exchange rate or the customer rate for the transaction for currency conversion between ordering currency and payment currency
   * @return forexSpread
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "forexSpread", description = "The spread that is applied to the published internal exchange rates to derive the final exchange rate or the customer rate for the transaction for currency conversion between ordering currency and payment currency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("forexSpread")
  public String getForexSpread() {
    return forexSpread;
  }

  public void setForexSpread(String forexSpread) {
    this.forexSpread = forexSpread;
  }

  public PaymentOrderResponseBody orderingPaymentFxCustomerRate(String orderingPaymentFxCustomerRate) {
    this.orderingPaymentFxCustomerRate = orderingPaymentFxCustomerRate;
    return this;
  }

  /**
   * The customer rate for the conversion between payment currency and ordering currency
   * @return orderingPaymentFxCustomerRate
  */
  @Size(min = 0, max = 29) 
  @Schema(name = "orderingPaymentFxCustomerRate", description = "The customer rate for the conversion between payment currency and ordering currency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderingPaymentFxCustomerRate")
  public String getOrderingPaymentFxCustomerRate() {
    return orderingPaymentFxCustomerRate;
  }

  public void setOrderingPaymentFxCustomerRate(String orderingPaymentFxCustomerRate) {
    this.orderingPaymentFxCustomerRate = orderingPaymentFxCustomerRate;
  }

  public PaymentOrderResponseBody orderingPortfolio(String orderingPortfolio) {
    this.orderingPortfolio = orderingPortfolio;
    return this;
  }

  /**
   * Indicates the portfolio id for the debit side if the account belongs to a specific portfolio
   * @return orderingPortfolio
  */
  @Size(min = 0, max = 18) 
  @Schema(name = "orderingPortfolio", description = "Indicates the portfolio id for the debit side if the account belongs to a specific portfolio", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderingPortfolio")
  public String getOrderingPortfolio() {
    return orderingPortfolio;
  }

  public void setOrderingPortfolio(String orderingPortfolio) {
    this.orderingPortfolio = orderingPortfolio;
  }

  public PaymentOrderResponseBody creditPortfolio(String creditPortfolio) {
    this.creditPortfolio = creditPortfolio;
    return this;
  }

  /**
   * Indicates the portfolio id for the credit side if the account belongs to a specific portfolio
   * @return creditPortfolio
  */
  @Size(min = 0, max = 18) 
  @Schema(name = "creditPortfolio", description = "Indicates the portfolio id for the credit side if the account belongs to a specific portfolio", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("creditPortfolio")
  public String getCreditPortfolio() {
    return creditPortfolio;
  }

  public void setCreditPortfolio(String creditPortfolio) {
    this.creditPortfolio = creditPortfolio;
  }

  public PaymentOrderResponseBody orderingReference(String orderingReference) {
    this.orderingReference = orderingReference;
    return this;
  }

  /**
   * The reference related to the ordering details
   * @return orderingReference
  */
  @Size(min = 0, max = 18) 
  @Schema(name = "orderingReference", description = "The reference related to the ordering details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderingReference")
  public String getOrderingReference() {
    return orderingReference;
  }

  public void setOrderingReference(String orderingReference) {
    this.orderingReference = orderingReference;
  }

  public PaymentOrderResponseBody chargeBearer(String chargeBearer) {
    this.chargeBearer = chargeBearer;
    return this;
  }

  /**
   * Bearer of the charges of the order. For example: BEN(All transaction charges are to be borne by the beneficiary customer.), OUR(All transaction charges are to be borne by the ordering customer.), SHA(Transaction charges on the Sender's side are to be borne by the ordering customer, transaction charges on the Receiver's side are to be borne by the beneficiary customer.)
   * @return chargeBearer
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "chargeBearer", description = "Bearer of the charges of the order. For example: BEN(All transaction charges are to be borne by the beneficiary customer.), OUR(All transaction charges are to be borne by the ordering customer.), SHA(Transaction charges on the Sender's side are to be borne by the ordering customer, transaction charges on the Receiver's side are to be borne by the beneficiary customer.)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeBearer")
  public String getChargeBearer() {
    return chargeBearer;
  }

  public void setChargeBearer(String chargeBearer) {
    this.chargeBearer = chargeBearer;
  }

  public PaymentOrderResponseBody beneficiaryId(String beneficiaryId) {
    this.beneficiaryId = beneficiaryId;
    return this;
  }

  /**
   * Indicates the reference of the financial institution that allows access to the beneficiary information
   * @return beneficiaryId
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "beneficiaryId", description = "Indicates the reference of the financial institution that allows access to the beneficiary information", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryId")
  public String getBeneficiaryId() {
    return beneficiaryId;
  }

  public void setBeneficiaryId(String beneficiaryId) {
    this.beneficiaryId = beneficiaryId;
  }

  public PaymentOrderResponseBody beneficiaryAccountId(String beneficiaryAccountId) {
    this.beneficiaryAccountId = beneficiaryAccountId;
    return this;
  }

  /**
   * Unique account identifier of the beneficiary account number.
   * @return beneficiaryAccountId
  */
  @Size(min = 0, max = 34) 
  @Schema(name = "beneficiaryAccountId", description = "Unique account identifier of the beneficiary account number.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryAccountId")
  public String getBeneficiaryAccountId() {
    return beneficiaryAccountId;
  }

  public void setBeneficiaryAccountId(String beneficiaryAccountId) {
    this.beneficiaryAccountId = beneficiaryAccountId;
  }

  public PaymentOrderResponseBody beneficiaryBIC(String beneficiaryBIC) {
    this.beneficiaryBIC = beneficiaryBIC;
    return this;
  }

  /**
   * BIC (Bank Identifier Code) of the beneficiary customer 
   * @return beneficiaryBIC
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "beneficiaryBIC", description = "BIC (Bank Identifier Code) of the beneficiary customer ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryBIC")
  public String getBeneficiaryBIC() {
    return beneficiaryBIC;
  }

  public void setBeneficiaryBIC(String beneficiaryBIC) {
    this.beneficiaryBIC = beneficiaryBIC;
  }

  public PaymentOrderResponseBody beneficiaryName(String beneficiaryName) {
    this.beneficiaryName = beneficiaryName;
    return this;
  }

  /**
   * Short title or short name of the beneficiary
   * @return beneficiaryName
  */
  @Size(min = 0, max = 70) 
  @Schema(name = "beneficiaryName", description = "Short title or short name of the beneficiary", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryName")
  public String getBeneficiaryName() {
    return beneficiaryName;
  }

  public void setBeneficiaryName(String beneficiaryName) {
    this.beneficiaryName = beneficiaryName;
  }

  public PaymentOrderResponseBody accountWithBankBIC(String accountWithBankBIC) {
    this.accountWithBankBIC = accountWithBankBIC;
    return this;
  }

  /**
   * This is the BIC code of the institution where beneficiary holds an account
   * @return accountWithBankBIC
  */
  @Size(min = 0, max = 27) 
  @Schema(name = "accountWithBankBIC", description = "This is the BIC code of the institution where beneficiary holds an account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountWithBankBIC")
  public String getAccountWithBankBIC() {
    return accountWithBankBIC;
  }

  public void setAccountWithBankBIC(String accountWithBankBIC) {
    this.accountWithBankBIC = accountWithBankBIC;
  }

  public PaymentOrderResponseBody beneficiaryBankClearingCode(String beneficiaryBankClearingCode) {
    this.beneficiaryBankClearingCode = beneficiaryBankClearingCode;
    return this;
  }

  /**
   * Clearing code or sort code of the beneficiary bank
   * @return beneficiaryBankClearingCode
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "beneficiaryBankClearingCode", description = "Clearing code or sort code of the beneficiary bank", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryBankClearingCode")
  public String getBeneficiaryBankClearingCode() {
    return beneficiaryBankClearingCode;
  }

  public void setBeneficiaryBankClearingCode(String beneficiaryBankClearingCode) {
    this.beneficiaryBankClearingCode = beneficiaryBankClearingCode;
  }

  public PaymentOrderResponseBody accountWithBankClearingCode(String accountWithBankClearingCode) {
    this.accountWithBankClearingCode = accountWithBankClearingCode;
    return this;
  }

  /**
   * This is the national clearing code or sort code of the institution where beneficiary holds an account
   * @return accountWithBankClearingCode
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "accountWithBankClearingCode", description = "This is the national clearing code or sort code of the institution where beneficiary holds an account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountWithBankClearingCode")
  public String getAccountWithBankClearingCode() {
    return accountWithBankClearingCode;
  }

  public void setAccountWithBankClearingCode(String accountWithBankClearingCode) {
    this.accountWithBankClearingCode = accountWithBankClearingCode;
  }

  public PaymentOrderResponseBody clearingChannel(String clearingChannel) {
    this.clearingChannel = clearingChannel;
    return this;
  }

  /**
   * Indicates the clearing channel for the payment in the ISO format of the Clearing System Identifiers
   * @return clearingChannel
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "clearingChannel", description = "Indicates the clearing channel for the payment in the ISO format of the Clearing System Identifiers", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("clearingChannel")
  public String getClearingChannel() {
    return clearingChannel;
  }

  public void setClearingChannel(String clearingChannel) {
    this.clearingChannel = clearingChannel;
  }

  public PaymentOrderResponseBody structuredCreditorReference(String structuredCreditorReference) {
    this.structuredCreditorReference = structuredCreditorReference;
    return this;
  }

  /**
   * Contains description of the credit account reference
   * @return structuredCreditorReference
  */
  @Size(min = 0, max = 65) 
  @Schema(name = "structuredCreditorReference", description = "Contains description of the credit account reference", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("structuredCreditorReference")
  public String getStructuredCreditorReference() {
    return structuredCreditorReference;
  }

  public void setStructuredCreditorReference(String structuredCreditorReference) {
    this.structuredCreditorReference = structuredCreditorReference;
  }

  public PaymentOrderResponseBody beneficiaryCountryCode(String beneficiaryCountryCode) {
    this.beneficiaryCountryCode = beneficiaryCountryCode;
    return this;
  }

  /**
   * Creditor country code details
   * @return beneficiaryCountryCode
  */
  @Size(min = 0, max = 22) 
  @Schema(name = "beneficiaryCountryCode", description = "Creditor country code details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryCountryCode")
  public String getBeneficiaryCountryCode() {
    return beneficiaryCountryCode;
  }

  public void setBeneficiaryCountryCode(String beneficiaryCountryCode) {
    this.beneficiaryCountryCode = beneficiaryCountryCode;
  }

  public PaymentOrderResponseBody beneficiaryIBAN(String beneficiaryIBAN) {
    this.beneficiaryIBAN = beneficiaryIBAN;
    return this;
  }

  /**
   * International Bank Account Number (IBAN) of the beneficiary account, required only for International transfers/payments outside the Bank. For example: GB98 MIDL07009312345678, FR7630006000011234567890189
   * @return beneficiaryIBAN
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "beneficiaryIBAN", description = "International Bank Account Number (IBAN) of the beneficiary account, required only for International transfers/payments outside the Bank. For example: GB98 MIDL07009312345678, FR7630006000011234567890189", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryIBAN")
  public String getBeneficiaryIBAN() {
    return beneficiaryIBAN;
  }

  public void setBeneficiaryIBAN(String beneficiaryIBAN) {
    this.beneficiaryIBAN = beneficiaryIBAN;
  }

  public PaymentOrderResponseBody accountWithBankIBAN(String accountWithBankIBAN) {
    this.accountWithBankIBAN = accountWithBankIBAN;
    return this;
  }

  /**
   * This is the IBAN of the institution where beneficiary holds an account
   * @return accountWithBankIBAN
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "accountWithBankIBAN", description = "This is the IBAN of the institution where beneficiary holds an account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountWithBankIBAN")
  public String getAccountWithBankIBAN() {
    return accountWithBankIBAN;
  }

  public void setAccountWithBankIBAN(String accountWithBankIBAN) {
    this.accountWithBankIBAN = accountWithBankIBAN;
  }

  public PaymentOrderResponseBody requiredCreditValueDate(LocalDate requiredCreditValueDate) {
    this.requiredCreditValueDate = requiredCreditValueDate;
    return this;
  }

  /**
   * The credit value date i.e. tentative date on which the payment system will process the payment
   * @return requiredCreditValueDate
  */
  @Valid 
  @Schema(name = "requiredCreditValueDate", description = "The credit value date i.e. tentative date on which the payment system will process the payment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requiredCreditValueDate")
  public LocalDate getRequiredCreditValueDate() {
    return requiredCreditValueDate;
  }

  public void setRequiredCreditValueDate(LocalDate requiredCreditValueDate) {
    this.requiredCreditValueDate = requiredCreditValueDate;
  }

  public PaymentOrderResponseBody purpose(String purpose) {
    this.purpose = purpose;
    return this;
  }

  /**
   * Purpose identifier of the payment or transaction, for SEPA payments in general.
   * @return purpose
  */
  @Size(min = 0, max = 65) 
  @Schema(name = "purpose", description = "Purpose identifier of the payment or transaction, for SEPA payments in general.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("purpose")
  public String getPurpose() {
    return purpose;
  }

  public void setPurpose(String purpose) {
    this.purpose = purpose;
  }

  public PaymentOrderResponseBody structuredCommunicationCode(String structuredCommunicationCode) {
    this.structuredCommunicationCode = structuredCommunicationCode;
    return this;
  }

  /**
   * Creditor reference in a coded form i.e - RADM (RemittanceAdviceMessage) - RPIN (RelatedPaymentInstruction) - FXDR (ForeignExchangeDealReference) - DISP (DispatchAdvice) - PUOR (PurchaseOrder) - SCOR (StructuredCommunicationReference)
   * @return structuredCommunicationCode
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "structuredCommunicationCode", description = "Creditor reference in a coded form i.e - RADM (RemittanceAdviceMessage) - RPIN (RelatedPaymentInstruction) - FXDR (ForeignExchangeDealReference) - DISP (DispatchAdvice) - PUOR (PurchaseOrder) - SCOR (StructuredCommunicationReference)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("structuredCommunicationCode")
  public String getStructuredCommunicationCode() {
    return structuredCommunicationCode;
  }

  public void setStructuredCommunicationCode(String structuredCommunicationCode) {
    this.structuredCommunicationCode = structuredCommunicationCode;
  }

  public PaymentOrderResponseBody structuredIssuer(String structuredIssuer) {
    this.structuredIssuer = structuredIssuer;
    return this;
  }

  /**
   * Entity that assigns the identification
   * @return structuredIssuer
  */
  @Size(min = 0, max = 65) 
  @Schema(name = "structuredIssuer", description = "Entity that assigns the identification", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("structuredIssuer")
  public String getStructuredIssuer() {
    return structuredIssuer;
  }

  public void setStructuredIssuer(String structuredIssuer) {
    this.structuredIssuer = structuredIssuer;
  }

  public PaymentOrderResponseBody endToEndReference(String endToEndReference) {
    this.endToEndReference = endToEndReference;
    return this;
  }

  /**
   * Indicates the end to end reference for the payment. This field can be provided by the person who instructs the payment and this flows through the lifecycle of the payment.
   * @return endToEndReference
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "endToEndReference", description = "Indicates the end to end reference for the payment. This field can be provided by the person who instructs the payment and this flows through the lifecycle of the payment.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("endToEndReference")
  public String getEndToEndReference() {
    return endToEndReference;
  }

  public void setEndToEndReference(String endToEndReference) {
    this.endToEndReference = endToEndReference;
  }

  public PaymentOrderResponseBody instructionIdReference(String instructionIdReference) {
    this.instructionIdReference = instructionIdReference;
    return this;
  }

  /**
   * Indicates the SEPA purpose of the SEPA Payment
   * @return instructionIdReference
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "instructionIdReference", description = "Indicates the SEPA purpose of the SEPA Payment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("instructionIdReference")
  public String getInstructionIdReference() {
    return instructionIdReference;
  }

  public void setInstructionIdReference(String instructionIdReference) {
    this.instructionIdReference = instructionIdReference;
  }

  public PaymentOrderResponseBody termsAndConditions(String termsAndConditions) {
    this.termsAndConditions = termsAndConditions;
    return this;
  }

  /**
   * Specifies the terms and conditions in the text format for the payment instruction, if any.
   * @return termsAndConditions
  */
  @Size(min = 0, max = 120) 
  @Schema(name = "termsAndConditions", description = "Specifies the terms and conditions in the text format for the payment instruction, if any.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("termsAndConditions")
  public String getTermsAndConditions() {
    return termsAndConditions;
  }

  public void setTermsAndConditions(String termsAndConditions) {
    this.termsAndConditions = termsAndConditions;
  }

  public PaymentOrderResponseBody indicativeRate(String indicativeRate) {
    this.indicativeRate = indicativeRate;
    return this;
  }

  /**
   * The indicative rate at the time of submitting a payment initiation request. Actual rate with which the payment will be processed will be calculated/ fetched during payment processing. 
   * @return indicativeRate
  */
  @Size(min = 0, max = 14) 
  @Schema(name = "indicativeRate", description = "The indicative rate at the time of submitting a payment initiation request. Actual rate with which the payment will be processed will be calculated/ fetched during payment processing. ", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("indicativeRate")
  public String getIndicativeRate() {
    return indicativeRate;
  }

  public void setIndicativeRate(String indicativeRate) {
    this.indicativeRate = indicativeRate;
  }

  public PaymentOrderResponseBody chargeAccountId(String chargeAccountId) {
    this.chargeAccountId = chargeAccountId;
    return this;
  }

  /**
   * Indicates the account to which the charges has to be levied. Used when charges are to be taken from a separate account
   * @return chargeAccountId
  */
  @Size(min = 0, max = 34) 
  @Schema(name = "chargeAccountId", description = "Indicates the account to which the charges has to be levied. Used when charges are to be taken from a separate account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeAccountId")
  public String getChargeAccountId() {
    return chargeAccountId;
  }

  public void setChargeAccountId(String chargeAccountId) {
    this.chargeAccountId = chargeAccountId;
  }

  public PaymentOrderResponseBody chargeAccountCurrencyId(String chargeAccountCurrencyId) {
    this.chargeAccountCurrencyId = chargeAccountCurrencyId;
    return this;
  }

  /**
   * When a charge account is specified, this field indicates the currency of the charge account
   * @return chargeAccountCurrencyId
  */
  @Size(min = 0, max = 23) 
  @Schema(name = "chargeAccountCurrencyId", description = "When a charge account is specified, this field indicates the currency of the charge account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("chargeAccountCurrencyId")
  public String getChargeAccountCurrencyId() {
    return chargeAccountCurrencyId;
  }

  public void setChargeAccountCurrencyId(String chargeAccountCurrencyId) {
    this.chargeAccountCurrencyId = chargeAccountCurrencyId;
  }

  public PaymentOrderResponseBody creditValueDate(LocalDate creditValueDate) {
    this.creditValueDate = creditValueDate;
    return this;
  }

  /**
   * Reference quoted by the credit account for a payment
   * @return creditValueDate
  */
  @Valid 
  @Schema(name = "creditValueDate", description = "Reference quoted by the credit account for a payment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("creditValueDate")
  public LocalDate getCreditValueDate() {
    return creditValueDate;
  }

  public void setCreditValueDate(LocalDate creditValueDate) {
    this.creditValueDate = creditValueDate;
  }

  public PaymentOrderResponseBody psDCompliant(String psDCompliant) {
    this.psDCompliant = psDCompliant;
    return this;
  }

  /**
   * Defines whether the transaction is PSD (Payment Services Directive) compliant or not.
   * @return psDCompliant
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "PSDCompliant", description = "Defines whether the transaction is PSD (Payment Services Directive) compliant or not.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("PSDCompliant")
  public String getPsDCompliant() {
    return psDCompliant;
  }

  public void setPsDCompliant(String psDCompliant) {
    this.psDCompliant = psDCompliant;
  }

  public PaymentOrderResponseBody totalDebitAmount(String totalDebitAmount) {
    this.totalDebitAmount = totalDebitAmount;
    return this;
  }

  /**
   * The total debit amount including the charges associated for the payment
   * @return totalDebitAmount
  */
  @Size(min = 0, max = 19) 
  @Schema(name = "totalDebitAmount", description = "The total debit amount including the charges associated for the payment", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("totalDebitAmount")
  public String getTotalDebitAmount() {
    return totalDebitAmount;
  }

  public void setTotalDebitAmount(String totalDebitAmount) {
    this.totalDebitAmount = totalDebitAmount;
  }

  public PaymentOrderResponseBody localInstrumentCode(String localInstrumentCode) {
    this.localInstrumentCode = localInstrumentCode;
    return this;
  }

  /**
   * List of transfer type has been mentioned locally in a record
   * @return localInstrumentCode
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "localInstrumentCode", description = "List of transfer type has been mentioned locally in a record", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("localInstrumentCode")
  public String getLocalInstrumentCode() {
    return localInstrumentCode;
  }

  public void setLocalInstrumentCode(String localInstrumentCode) {
    this.localInstrumentCode = localInstrumentCode;
  }

  public PaymentOrderResponseBody recordStatus(String recordStatus) {
    this.recordStatus = recordStatus;
    return this;
  }

  /**
   * General status of the record. Possible values: - null - authorised - IHLD - input, on hold - INAU - input, not authorised - INA2 - input, authorised, pending second authorisation - INAO - input, not authorised with blocking overrides - RNAU - reversed, not authorised - RNAO - reversed, not authorised with blocking overrides
   * @return recordStatus
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "recordStatus", description = "General status of the record. Possible values: - null - authorised - IHLD - input, on hold - INAU - input, not authorised - INA2 - input, authorised, pending second authorisation - INAO - input, not authorised with blocking overrides - RNAU - reversed, not authorised - RNAO - reversed, not authorised with blocking overrides", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("recordStatus")
  public String getRecordStatus() {
    return recordStatus;
  }

  public void setRecordStatus(String recordStatus) {
    this.recordStatus = recordStatus;
  }

  public PaymentOrderResponseBody bulkReference(String bulkReference) {
    this.bulkReference = bulkReference;
    return this;
  }

  /**
   * Contains bulk master reference for the payment.
   * @return bulkReference
  */
  @Size(min = 0, max = 13) 
  @Schema(name = "bulkReference", description = "Contains bulk master reference for the payment.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("bulkReference")
  public String getBulkReference() {
    return bulkReference;
  }

  public void setBulkReference(String bulkReference) {
    this.bulkReference = bulkReference;
  }

  public PaymentOrderResponseBody bulkTypeId(String bulkTypeId) {
    this.bulkTypeId = bulkTypeId;
    return this;
  }

  /**
   * Identifier of the bulk update type record that holds default conditions required for Bulk Master creation. SINGLE and MULTI are two record references used by payment order application for processing payments induced through Bulk Master.
   * @return bulkTypeId
  */
  @Size(min = 0, max = 10) 
  @Schema(name = "bulkTypeId", description = "Identifier of the bulk update type record that holds default conditions required for Bulk Master creation. SINGLE and MULTI are two record references used by payment order application for processing payments induced through Bulk Master.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("bulkTypeId")
  public String getBulkTypeId() {
    return bulkTypeId;
  }

  public void setBulkTypeId(String bulkTypeId) {
    this.bulkTypeId = bulkTypeId;
  }

  public PaymentOrderResponseBody action(String action) {
    this.action = action;
    return this;
  }

  /**
   * Refers to view or cancel options.
   * @return action
  */
  @Size(min = 0, max = 6) 
  @Schema(name = "action", description = "Refers to view or cancel options.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("action")
  public String getAction() {
    return action;
  }

  public void setAction(String action) {
    this.action = action;
  }

  public PaymentOrderResponseBody cancelReason(String cancelReason) {
    this.cancelReason = cancelReason;
    return this;
  }

  /**
   * Contains the reason for which the payment is cancelled.
   * @return cancelReason
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "cancelReason", description = "Contains the reason for which the payment is cancelled.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cancelReason")
  public String getCancelReason() {
    return cancelReason;
  }

  public void setCancelReason(String cancelReason) {
    this.cancelReason = cancelReason;
  }

  public PaymentOrderResponseBody cancelRemark(String cancelRemark) {
    this.cancelRemark = cancelRemark;
    return this;
  }

  /**
   * Contains the remarks given for cancellation.
   * @return cancelRemark
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "cancelRemark", description = "Contains the remarks given for cancellation.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cancelRemark")
  public String getCancelRemark() {
    return cancelRemark;
  }

  public void setCancelRemark(String cancelRemark) {
    this.cancelRemark = cancelRemark;
  }

  public PaymentOrderResponseBody initiationTime(String initiationTime) {
    this.initiationTime = initiationTime;
    return this;
  }

  /**
   * Initiation of the payment time details
   * @return initiationTime
  */
  @Size(min = 0, max = 14) 
  @Schema(name = "initiationTime", description = "Initiation of the payment time details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("initiationTime")
  public String getInitiationTime() {
    return initiationTime;
  }

  public void setInitiationTime(String initiationTime) {
    this.initiationTime = initiationTime;
  }

  public PaymentOrderResponseBody orderInitiationType(String orderInitiationType) {
    this.orderInitiationType = orderInitiationType;
    return this;
  }

  /**
   * It indicates whether the payment was initiated by bank user, corporate or private client
   * @return orderInitiationType
  */
  @Size(min = 0, max = 19) 
  @Schema(name = "orderInitiationType", description = "It indicates whether the payment was initiated by bank user, corporate or private client", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("orderInitiationType")
  public String getOrderInitiationType() {
    return orderInitiationType;
  }

  public void setOrderInitiationType(String orderInitiationType) {
    this.orderInitiationType = orderInitiationType;
  }

  public PaymentOrderResponseBody beneficiaryPhoneNumber(String beneficiaryPhoneNumber) {
    this.beneficiaryPhoneNumber = beneficiaryPhoneNumber;
    return this;
  }

  /**
   * Contains phone number of the beneficiary.
   * @return beneficiaryPhoneNumber
  */
  @Size(min = 0, max = 22) 
  @Schema(name = "beneficiaryPhoneNumber", description = "Contains phone number of the beneficiary.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryPhoneNumber")
  public String getBeneficiaryPhoneNumber() {
    return beneficiaryPhoneNumber;
  }

  public void setBeneficiaryPhoneNumber(String beneficiaryPhoneNumber) {
    this.beneficiaryPhoneNumber = beneficiaryPhoneNumber;
  }

  public PaymentOrderResponseBody beneficiaryEmailId(String beneficiaryEmailId) {
    this.beneficiaryEmailId = beneficiaryEmailId;
    return this;
  }

  /**
   * Contains email id of the beneficary.
   * @return beneficiaryEmailId
  */
  @Size(min = 0, max = 18) 
  @Schema(name = "beneficiaryEmailId", description = "Contains email id of the beneficary.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("beneficiaryEmailId")
  public String getBeneficiaryEmailId() {
    return beneficiaryEmailId;
  }

  public void setBeneficiaryEmailId(String beneficiaryEmailId) {
    this.beneficiaryEmailId = beneficiaryEmailId;
  }

  public PaymentOrderResponseBody accountWithBankCountryId(String accountWithBankCountryId) {
    this.accountWithBankCountryId = accountWithBankCountryId;
    return this;
  }

  /**
   * The country of the beneficiary institution i.e. where the final creditor holds an account
   * @return accountWithBankCountryId
  */
  @Size(min = 0, max = 24) 
  @Schema(name = "accountWithBankCountryId", description = "The country of the beneficiary institution i.e. where the final creditor holds an account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountWithBankCountryId")
  public String getAccountWithBankCountryId() {
    return accountWithBankCountryId;
  }

  public void setAccountWithBankCountryId(String accountWithBankCountryId) {
    this.accountWithBankCountryId = accountWithBankCountryId;
  }

  public PaymentOrderResponseBody paymentRequestedForexCustomerRate(String paymentRequestedForexCustomerRate) {
    this.paymentRequestedForexCustomerRate = paymentRequestedForexCustomerRate;
    return this;
  }

  /**
   * It indicates the customer rate for the conversion between payment currency and ordering currency
   * @return paymentRequestedForexCustomerRate
  */
  @Size(min = 0, max = 33) 
  @Schema(name = "paymentRequestedForexCustomerRate", description = "It indicates the customer rate for the conversion between payment currency and ordering currency", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("paymentRequestedForexCustomerRate")
  public String getPaymentRequestedForexCustomerRate() {
    return paymentRequestedForexCustomerRate;
  }

  public void setPaymentRequestedForexCustomerRate(String paymentRequestedForexCustomerRate) {
    this.paymentRequestedForexCustomerRate = paymentRequestedForexCustomerRate;
  }

  public PaymentOrderResponseBody accountType(String accountType) {
    this.accountType = accountType;
    return this;
  }

  /**
   * Groups the products based on their type, eg, Checking, Savings, CD etc,.
   * @return accountType
  */
  @Size(min = 0, max = 35) 
  @Schema(name = "accountType", description = "Groups the products based on their type, eg, Checking, Savings, CD etc,.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("accountType")
  public String getAccountType() {
    return accountType;
  }

  public void setAccountType(String accountType) {
    this.accountType = accountType;
  }

  public PaymentOrderResponseBody requestedAmount(String requestedAmount) {
    this.requestedAmount = requestedAmount;
    return this;
  }

  /**
   * Requested amount for funds authorisation
   * @return requestedAmount
  */
  @Size(min = 0, max = 19) 
  @Schema(name = "requestedAmount", description = "Requested amount for funds authorisation", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requestedAmount")
  public String getRequestedAmount() {
    return requestedAmount;
  }

  public void setRequestedAmount(String requestedAmount) {
    this.requestedAmount = requestedAmount;
  }

  public PaymentOrderResponseBody requestedCurrency(String requestedCurrency) {
    this.requestedCurrency = requestedCurrency;
    return this;
  }

  /**
   * The currency the amount is requested in.
   * @return requestedCurrency
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "requestedCurrency", description = "The currency the amount is requested in.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("requestedCurrency")
  public String getRequestedCurrency() {
    return requestedCurrency;
  }

  public void setRequestedCurrency(String requestedCurrency) {
    this.requestedCurrency = requestedCurrency;
  }

  public PaymentOrderResponseBody preAuthorizationReference(String preAuthorizationReference) {
    this.preAuthorizationReference = preAuthorizationReference;
    return this;
  }

  /**
   * Contains the pre authorization reference for manually authorized funds.
   * @return preAuthorizationReference
  */
  @Size(min = 0, max = 25) 
  @Schema(name = "preAuthorizationReference", description = "Contains the pre authorization reference for manually authorized funds.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("preAuthorizationReference")
  public String getPreAuthorizationReference() {
    return preAuthorizationReference;
  }

  public void setPreAuthorizationReference(String preAuthorizationReference) {
    this.preAuthorizationReference = preAuthorizationReference;
  }

  public PaymentOrderResponseBody sourceType(String sourceType) {
    this.sourceType = sourceType;
    return this;
  }

  /**
   * Indicates source type to determine base amount. Possible values are BALANCE (base amount of a property), ACTIVITY ( transaction amount against an activity) or PROPERTY (this type is currently not supported)
   * @return sourceType
  */
  @Size(min = 0, max = 10) 
  @Schema(name = "sourceType", description = "Indicates source type to determine base amount. Possible values are BALANCE (base amount of a property), ACTIVITY ( transaction amount against an activity) or PROPERTY (this type is currently not supported)", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("sourceType")
  public String getSourceType() {
    return sourceType;
  }

  public void setSourceType(String sourceType) {
    this.sourceType = sourceType;
  }

  public PaymentOrderResponseBody cutOffTime(String cutOffTime) {
    this.cutOffTime = cutOffTime;
    return this;
  }

  /**
   * The Cut off time when all executions for the day are consolidated to create a trade
   * @return cutOffTime
  */
  @Size(min = 0, max = 10) 
  @Schema(name = "cutOffTime", description = "The Cut off time when all executions for the day are consolidated to create a trade", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("cutOffTime")
  public String getCutOffTime() {
    return cutOffTime;
  }

  public void setCutOffTime(String cutOffTime) {
    this.cutOffTime = cutOffTime;
  }

  public PaymentOrderResponseBody simulatedAt(String simulatedAt) {
    this.simulatedAt = simulatedAt;
    return this;
  }

  /**
   * Time when payment transaction was simulated
   * @return simulatedAt
  */
  @Size(min = 0, max = 11) 
  @Schema(name = "simulatedAt", description = "Time when payment transaction was simulated", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("simulatedAt")
  public String getSimulatedAt() {
    return simulatedAt;
  }

  public void setSimulatedAt(String simulatedAt) {
    this.simulatedAt = simulatedAt;
  }

  public PaymentOrderResponseBody simulationChecked(String simulationChecked) {
    this.simulationChecked = simulationChecked;
    return this;
  }

  /**
   * Indicates if simulation is performed for the payment order
   * @return simulationChecked
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "simulationChecked", description = "Indicates if simulation is performed for the payment order", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("simulationChecked")
  public String getSimulationChecked() {
    return simulationChecked;
  }

  public void setSimulationChecked(String simulationChecked) {
    this.simulationChecked = simulationChecked;
  }

  public PaymentOrderResponseBody lockedEventReference(String lockedEventReference) {
    this.lockedEventReference = lockedEventReference;
    return this;
  }

  /**
   * Captures the AC.LOCKED.EVENTS id if in case the funds is available and reserved.
   * @return lockedEventReference
  */
  @Size(min = 0, max = 20) 
  @Schema(name = "lockedEventReference", description = "Captures the AC.LOCKED.EVENTS id if in case the funds is available and reserved.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("lockedEventReference")
  public String getLockedEventReference() {
    return lockedEventReference;
  }

  public void setLockedEventReference(String lockedEventReference) {
    this.lockedEventReference = lockedEventReference;
  }

  public PaymentOrderResponseBody simulationProduct(String simulationProduct) {
    this.simulationProduct = simulationProduct;
    return this;
  }

  /**
   * Contains the payment order product which is referred during simulation from channels.
   * @return simulationProduct
  */
  @Size(min = 0, max = 17) 
  @Schema(name = "simulationProduct", description = "Contains the payment order product which is referred during simulation from channels.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("simulationProduct")
  public String getSimulationProduct() {
    return simulationProduct;
  }

  public void setSimulationProduct(String simulationProduct) {
    this.simulationProduct = simulationProduct;
  }

  public PaymentOrderResponseBody debtorAgent(String debtorAgent) {
    this.debtorAgent = debtorAgent;
    return this;
  }

  /**
   * Debtor agent details
   * @return debtorAgent
  */
  @Size(min = 0, max = 11) 
  @Schema(name = "debtorAgent", description = "Debtor agent details", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("debtorAgent")
  public String getDebtorAgent() {
    return debtorAgent;
  }

  public void setDebtorAgent(String debtorAgent) {
    this.debtorAgent = debtorAgent;
  }

  public PaymentOrderResponseBody messagePriority(String messagePriority) {
    this.messagePriority = messagePriority;
    return this;
  }

  /**
   * Contains the priority code of the payment message
   * @return messagePriority
  */
  @Size(min = 0, max = 15) 
  @Schema(name = "messagePriority", description = "Contains the priority code of the payment message", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("messagePriority")
  public String getMessagePriority() {
    return messagePriority;
  }

  public void setMessagePriority(String messagePriority) {
    this.messagePriority = messagePriority;
  }

  public PaymentOrderResponseBody country(String country) {
    this.country = country;
    return this;
  }

  /**
   * Identifies the country of the customer.
   * @return country
  */
  @Size(min = 0, max = 7) 
  @Schema(name = "country", description = "Identifies the country of the customer.", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("country")
  public String getCountry() {
    return country;
  }

  public void setCountry(String country) {
    this.country = country;
  }

  public PaymentOrderResponseBody intermediaryFiBicCode(String intermediaryFiBicCode) {
    this.intermediaryFiBicCode = intermediaryFiBicCode;
    return this;
  }

  /**
   * BIC code of Intermediary Financial institution
   * @return intermediaryFiBicCode
  */
  @Size(min = 0, max = 21) 
  @Schema(name = "intermediaryFiBicCode", description = "BIC code of Intermediary Financial institution", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("intermediaryFiBicCode")
  public String getIntermediaryFiBicCode() {
    return intermediaryFiBicCode;
  }

  public void setIntermediaryFiBicCode(String intermediaryFiBicCode) {
    this.intermediaryFiBicCode = intermediaryFiBicCode;
  }

  public PaymentOrderResponseBody intermediaryFiRoutingNo(String intermediaryFiRoutingNo) {
    this.intermediaryFiRoutingNo = intermediaryFiRoutingNo;
    return this;
  }

  /**
   * Routing number of Intermediary Financial institution
   * @return intermediaryFiRoutingNo
  */
  @Size(min = 0, max = 23) 
  @Schema(name = "intermediaryFiRoutingNo", description = "Routing number of Intermediary Financial institution", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("intermediaryFiRoutingNo")
  public String getIntermediaryFiRoutingNo() {
    return intermediaryFiRoutingNo;
  }

  public void setIntermediaryFiRoutingNo(String intermediaryFiRoutingNo) {
    this.intermediaryFiRoutingNo = intermediaryFiRoutingNo;
  }

  public PaymentOrderResponseBody creditorName(String creditorName) {
    this.creditorName = creditorName;
    return this;
  }

  /**
   * Name or short title of the credit account
   * @return creditorName
  */
  @Size(min = 0, max = 12) 
  @Schema(name = "creditorName", description = "Name or short title of the credit account", requiredMode = Schema.RequiredMode.NOT_REQUIRED)
  @JsonProperty("creditorName")
  public String getCreditorName() {
    return creditorName;
  }

  public void setCreditorName(String creditorName) {
    this.creditorName = creditorName;
  }

  @Override
  public boolean equals(Object o) {
    if (this == o) {
      return true;
    }
    if (o == null || getClass() != o.getClass()) {
      return false;
    }
    PaymentOrderResponseBody paymentOrderResponseBody = (PaymentOrderResponseBody) o;
    return Objects.equals(this.narratives, paymentOrderResponseBody.narratives) &&
        Objects.equals(this.additionalInformations, paymentOrderResponseBody.additionalInformations) &&
        Objects.equals(this.remittanceInformations, paymentOrderResponseBody.remittanceInformations) &&
        Objects.equals(this.beneficiaryAddresses, paymentOrderResponseBody.beneficiaryAddresses) &&
        Objects.equals(this.signatories, paymentOrderResponseBody.signatories) &&
        Objects.equals(this.invoiceReferences, paymentOrderResponseBody.invoiceReferences) &&
        Objects.equals(this.charges, paymentOrderResponseBody.charges) &&
        Objects.equals(this.overrides, paymentOrderResponseBody.overrides) &&
        Objects.equals(this.reasons, paymentOrderResponseBody.reasons) &&
        Objects.equals(this.accountWithInstitutionAddresses, paymentOrderResponseBody.accountWithInstitutionAddresses) &&
        Objects.equals(this.orderingPostAddrLine, paymentOrderResponseBody.orderingPostAddrLine) &&
        Objects.equals(this.contextNames, paymentOrderResponseBody.contextNames) &&
        Objects.equals(this.contextValues, paymentOrderResponseBody.contextValues) &&
        Objects.equals(this.messageType, paymentOrderResponseBody.messageType) &&
        Objects.equals(this.paymentOrderProductId, paymentOrderResponseBody.paymentOrderProductId) &&
        Objects.equals(this.debitAccountId, paymentOrderResponseBody.debitAccountId) &&
        Objects.equals(this.debitAccountIBAN, paymentOrderResponseBody.debitAccountIBAN) &&
        Objects.equals(this.debitCurrency, paymentOrderResponseBody.debitCurrency) &&
        Objects.equals(this.debitValueDate, paymentOrderResponseBody.debitValueDate) &&
        Objects.equals(this.creditAccountId, paymentOrderResponseBody.creditAccountId) &&
        Objects.equals(this.creditAccountIBAN, paymentOrderResponseBody.creditAccountIBAN) &&
        Objects.equals(this.orderingCustomerId, paymentOrderResponseBody.orderingCustomerId) &&
        Objects.equals(this.orderingCustomerName, paymentOrderResponseBody.orderingCustomerName) &&
        Objects.equals(this.paymentCurrencyId, paymentOrderResponseBody.paymentCurrencyId) &&
        Objects.equals(this.amount, paymentOrderResponseBody.amount) &&
        Objects.equals(this.executionDate, paymentOrderResponseBody.executionDate) &&
        Objects.equals(this.treasuryRate, paymentOrderResponseBody.treasuryRate) &&
        Objects.equals(this.forexSpread, paymentOrderResponseBody.forexSpread) &&
        Objects.equals(this.orderingPaymentFxCustomerRate, paymentOrderResponseBody.orderingPaymentFxCustomerRate) &&
        Objects.equals(this.orderingPortfolio, paymentOrderResponseBody.orderingPortfolio) &&
        Objects.equals(this.creditPortfolio, paymentOrderResponseBody.creditPortfolio) &&
        Objects.equals(this.orderingReference, paymentOrderResponseBody.orderingReference) &&
        Objects.equals(this.chargeBearer, paymentOrderResponseBody.chargeBearer) &&
        Objects.equals(this.beneficiaryId, paymentOrderResponseBody.beneficiaryId) &&
        Objects.equals(this.beneficiaryAccountId, paymentOrderResponseBody.beneficiaryAccountId) &&
        Objects.equals(this.beneficiaryBIC, paymentOrderResponseBody.beneficiaryBIC) &&
        Objects.equals(this.beneficiaryName, paymentOrderResponseBody.beneficiaryName) &&
        Objects.equals(this.accountWithBankBIC, paymentOrderResponseBody.accountWithBankBIC) &&
        Objects.equals(this.beneficiaryBankClearingCode, paymentOrderResponseBody.beneficiaryBankClearingCode) &&
        Objects.equals(this.accountWithBankClearingCode, paymentOrderResponseBody.accountWithBankClearingCode) &&
        Objects.equals(this.clearingChannel, paymentOrderResponseBody.clearingChannel) &&
        Objects.equals(this.structuredCreditorReference, paymentOrderResponseBody.structuredCreditorReference) &&
        Objects.equals(this.beneficiaryCountryCode, paymentOrderResponseBody.beneficiaryCountryCode) &&
        Objects.equals(this.beneficiaryIBAN, paymentOrderResponseBody.beneficiaryIBAN) &&
        Objects.equals(this.accountWithBankIBAN, paymentOrderResponseBody.accountWithBankIBAN) &&
        Objects.equals(this.requiredCreditValueDate, paymentOrderResponseBody.requiredCreditValueDate) &&
        Objects.equals(this.purpose, paymentOrderResponseBody.purpose) &&
        Objects.equals(this.structuredCommunicationCode, paymentOrderResponseBody.structuredCommunicationCode) &&
        Objects.equals(this.structuredIssuer, paymentOrderResponseBody.structuredIssuer) &&
        Objects.equals(this.endToEndReference, paymentOrderResponseBody.endToEndReference) &&
        Objects.equals(this.instructionIdReference, paymentOrderResponseBody.instructionIdReference) &&
        Objects.equals(this.termsAndConditions, paymentOrderResponseBody.termsAndConditions) &&
        Objects.equals(this.indicativeRate, paymentOrderResponseBody.indicativeRate) &&
        Objects.equals(this.chargeAccountId, paymentOrderResponseBody.chargeAccountId) &&
        Objects.equals(this.chargeAccountCurrencyId, paymentOrderResponseBody.chargeAccountCurrencyId) &&
        Objects.equals(this.creditValueDate, paymentOrderResponseBody.creditValueDate) &&
        Objects.equals(this.psDCompliant, paymentOrderResponseBody.psDCompliant) &&
        Objects.equals(this.totalDebitAmount, paymentOrderResponseBody.totalDebitAmount) &&
        Objects.equals(this.localInstrumentCode, paymentOrderResponseBody.localInstrumentCode) &&
        Objects.equals(this.recordStatus, paymentOrderResponseBody.recordStatus) &&
        Objects.equals(this.bulkReference, paymentOrderResponseBody.bulkReference) &&
        Objects.equals(this.bulkTypeId, paymentOrderResponseBody.bulkTypeId) &&
        Objects.equals(this.action, paymentOrderResponseBody.action) &&
        Objects.equals(this.cancelReason, paymentOrderResponseBody.cancelReason) &&
        Objects.equals(this.cancelRemark, paymentOrderResponseBody.cancelRemark) &&
        Objects.equals(this.initiationTime, paymentOrderResponseBody.initiationTime) &&
        Objects.equals(this.orderInitiationType, paymentOrderResponseBody.orderInitiationType) &&
        Objects.equals(this.beneficiaryPhoneNumber, paymentOrderResponseBody.beneficiaryPhoneNumber) &&
        Objects.equals(this.beneficiaryEmailId, paymentOrderResponseBody.beneficiaryEmailId) &&
        Objects.equals(this.accountWithBankCountryId, paymentOrderResponseBody.accountWithBankCountryId) &&
        Objects.equals(this.paymentRequestedForexCustomerRate, paymentOrderResponseBody.paymentRequestedForexCustomerRate) &&
        Objects.equals(this.accountType, paymentOrderResponseBody.accountType) &&
        Objects.equals(this.requestedAmount, paymentOrderResponseBody.requestedAmount) &&
        Objects.equals(this.requestedCurrency, paymentOrderResponseBody.requestedCurrency) &&
        Objects.equals(this.preAuthorizationReference, paymentOrderResponseBody.preAuthorizationReference) &&
        Objects.equals(this.sourceType, paymentOrderResponseBody.sourceType) &&
        Objects.equals(this.cutOffTime, paymentOrderResponseBody.cutOffTime) &&
        Objects.equals(this.simulatedAt, paymentOrderResponseBody.simulatedAt) &&
        Objects.equals(this.simulationChecked, paymentOrderResponseBody.simulationChecked) &&
        Objects.equals(this.lockedEventReference, paymentOrderResponseBody.lockedEventReference) &&
        Objects.equals(this.simulationProduct, paymentOrderResponseBody.simulationProduct) &&
        Objects.equals(this.debtorAgent, paymentOrderResponseBody.debtorAgent) &&
        Objects.equals(this.messagePriority, paymentOrderResponseBody.messagePriority) &&
        Objects.equals(this.country, paymentOrderResponseBody.country) &&
        Objects.equals(this.intermediaryFiBicCode, paymentOrderResponseBody.intermediaryFiBicCode) &&
        Objects.equals(this.intermediaryFiRoutingNo, paymentOrderResponseBody.intermediaryFiRoutingNo) &&
        Objects.equals(this.creditorName, paymentOrderResponseBody.creditorName);
  }

  @Override
  public int hashCode() {
    return Objects.hash(narratives, additionalInformations, remittanceInformations, beneficiaryAddresses, signatories, invoiceReferences, charges, overrides, reasons, accountWithInstitutionAddresses, orderingPostAddrLine, contextNames, contextValues, messageType, paymentOrderProductId, debitAccountId, debitAccountIBAN, debitCurrency, debitValueDate, creditAccountId, creditAccountIBAN, orderingCustomerId, orderingCustomerName, paymentCurrencyId, amount, executionDate, treasuryRate, forexSpread, orderingPaymentFxCustomerRate, orderingPortfolio, creditPortfolio, orderingReference, chargeBearer, beneficiaryId, beneficiaryAccountId, beneficiaryBIC, beneficiaryName, accountWithBankBIC, beneficiaryBankClearingCode, accountWithBankClearingCode, clearingChannel, structuredCreditorReference, beneficiaryCountryCode, beneficiaryIBAN, accountWithBankIBAN, requiredCreditValueDate, purpose, structuredCommunicationCode, structuredIssuer, endToEndReference, instructionIdReference, termsAndConditions, indicativeRate, chargeAccountId, chargeAccountCurrencyId, creditValueDate, psDCompliant, totalDebitAmount, localInstrumentCode, recordStatus, bulkReference, bulkTypeId, action, cancelReason, cancelRemark, initiationTime, orderInitiationType, beneficiaryPhoneNumber, beneficiaryEmailId, accountWithBankCountryId, paymentRequestedForexCustomerRate, accountType, requestedAmount, requestedCurrency, preAuthorizationReference, sourceType, cutOffTime, simulatedAt, simulationChecked, lockedEventReference, simulationProduct, debtorAgent, messagePriority, country, intermediaryFiBicCode, intermediaryFiRoutingNo, creditorName);
  }

  @Override
  public String toString() {
    StringBuilder sb = new StringBuilder();
    sb.append("class PaymentOrderResponseBody {\n");
    sb.append("    narratives: ").append(toIndentedString(narratives)).append("\n");
    sb.append("    additionalInformations: ").append(toIndentedString(additionalInformations)).append("\n");
    sb.append("    remittanceInformations: ").append(toIndentedString(remittanceInformations)).append("\n");
    sb.append("    beneficiaryAddresses: ").append(toIndentedString(beneficiaryAddresses)).append("\n");
    sb.append("    signatories: ").append(toIndentedString(signatories)).append("\n");
    sb.append("    invoiceReferences: ").append(toIndentedString(invoiceReferences)).append("\n");
    sb.append("    charges: ").append(toIndentedString(charges)).append("\n");
    sb.append("    overrides: ").append(toIndentedString(overrides)).append("\n");
    sb.append("    reasons: ").append(toIndentedString(reasons)).append("\n");
    sb.append("    accountWithInstitutionAddresses: ").append(toIndentedString(accountWithInstitutionAddresses)).append("\n");
    sb.append("    orderingPostAddrLine: ").append(toIndentedString(orderingPostAddrLine)).append("\n");
    sb.append("    contextNames: ").append(toIndentedString(contextNames)).append("\n");
    sb.append("    contextValues: ").append(toIndentedString(contextValues)).append("\n");
    sb.append("    messageType: ").append(toIndentedString(messageType)).append("\n");
    sb.append("    paymentOrderProductId: ").append(toIndentedString(paymentOrderProductId)).append("\n");
    sb.append("    debitAccountId: ").append(toIndentedString(debitAccountId)).append("\n");
    sb.append("    debitAccountIBAN: ").append(toIndentedString(debitAccountIBAN)).append("\n");
    sb.append("    debitCurrency: ").append(toIndentedString(debitCurrency)).append("\n");
    sb.append("    debitValueDate: ").append(toIndentedString(debitValueDate)).append("\n");
    sb.append("    creditAccountId: ").append(toIndentedString(creditAccountId)).append("\n");
    sb.append("    creditAccountIBAN: ").append(toIndentedString(creditAccountIBAN)).append("\n");
    sb.append("    orderingCustomerId: ").append(toIndentedString(orderingCustomerId)).append("\n");
    sb.append("    orderingCustomerName: ").append(toIndentedString(orderingCustomerName)).append("\n");
    sb.append("    paymentCurrencyId: ").append(toIndentedString(paymentCurrencyId)).append("\n");
    sb.append("    amount: ").append(toIndentedString(amount)).append("\n");
    sb.append("    executionDate: ").append(toIndentedString(executionDate)).append("\n");
    sb.append("    treasuryRate: ").append(toIndentedString(treasuryRate)).append("\n");
    sb.append("    forexSpread: ").append(toIndentedString(forexSpread)).append("\n");
    sb.append("    orderingPaymentFxCustomerRate: ").append(toIndentedString(orderingPaymentFxCustomerRate)).append("\n");
    sb.append("    orderingPortfolio: ").append(toIndentedString(orderingPortfolio)).append("\n");
    sb.append("    creditPortfolio: ").append(toIndentedString(creditPortfolio)).append("\n");
    sb.append("    orderingReference: ").append(toIndentedString(orderingReference)).append("\n");
    sb.append("    chargeBearer: ").append(toIndentedString(chargeBearer)).append("\n");
    sb.append("    beneficiaryId: ").append(toIndentedString(beneficiaryId)).append("\n");
    sb.append("    beneficiaryAccountId: ").append(toIndentedString(beneficiaryAccountId)).append("\n");
    sb.append("    beneficiaryBIC: ").append(toIndentedString(beneficiaryBIC)).append("\n");
    sb.append("    beneficiaryName: ").append(toIndentedString(beneficiaryName)).append("\n");
    sb.append("    accountWithBankBIC: ").append(toIndentedString(accountWithBankBIC)).append("\n");
    sb.append("    beneficiaryBankClearingCode: ").append(toIndentedString(beneficiaryBankClearingCode)).append("\n");
    sb.append("    accountWithBankClearingCode: ").append(toIndentedString(accountWithBankClearingCode)).append("\n");
    sb.append("    clearingChannel: ").append(toIndentedString(clearingChannel)).append("\n");
    sb.append("    structuredCreditorReference: ").append(toIndentedString(structuredCreditorReference)).append("\n");
    sb.append("    beneficiaryCountryCode: ").append(toIndentedString(beneficiaryCountryCode)).append("\n");
    sb.append("    beneficiaryIBAN: ").append(toIndentedString(beneficiaryIBAN)).append("\n");
    sb.append("    accountWithBankIBAN: ").append(toIndentedString(accountWithBankIBAN)).append("\n");
    sb.append("    requiredCreditValueDate: ").append(toIndentedString(requiredCreditValueDate)).append("\n");
    sb.append("    purpose: ").append(toIndentedString(purpose)).append("\n");
    sb.append("    structuredCommunicationCode: ").append(toIndentedString(structuredCommunicationCode)).append("\n");
    sb.append("    structuredIssuer: ").append(toIndentedString(structuredIssuer)).append("\n");
    sb.append("    endToEndReference: ").append(toIndentedString(endToEndReference)).append("\n");
    sb.append("    instructionIdReference: ").append(toIndentedString(instructionIdReference)).append("\n");
    sb.append("    termsAndConditions: ").append(toIndentedString(termsAndConditions)).append("\n");
    sb.append("    indicativeRate: ").append(toIndentedString(indicativeRate)).append("\n");
    sb.append("    chargeAccountId: ").append(toIndentedString(chargeAccountId)).append("\n");
    sb.append("    chargeAccountCurrencyId: ").append(toIndentedString(chargeAccountCurrencyId)).append("\n");
    sb.append("    creditValueDate: ").append(toIndentedString(creditValueDate)).append("\n");
    sb.append("    psDCompliant: ").append(toIndentedString(psDCompliant)).append("\n");
    sb.append("    totalDebitAmount: ").append(toIndentedString(totalDebitAmount)).append("\n");
    sb.append("    localInstrumentCode: ").append(toIndentedString(localInstrumentCode)).append("\n");
    sb.append("    recordStatus: ").append(toIndentedString(recordStatus)).append("\n");
    sb.append("    bulkReference: ").append(toIndentedString(bulkReference)).append("\n");
    sb.append("    bulkTypeId: ").append(toIndentedString(bulkTypeId)).append("\n");
    sb.append("    action: ").append(toIndentedString(action)).append("\n");
    sb.append("    cancelReason: ").append(toIndentedString(cancelReason)).append("\n");
    sb.append("    cancelRemark: ").append(toIndentedString(cancelRemark)).append("\n");
    sb.append("    initiationTime: ").append(toIndentedString(initiationTime)).append("\n");
    sb.append("    orderInitiationType: ").append(toIndentedString(orderInitiationType)).append("\n");
    sb.append("    beneficiaryPhoneNumber: ").append(toIndentedString(beneficiaryPhoneNumber)).append("\n");
    sb.append("    beneficiaryEmailId: ").append(toIndentedString(beneficiaryEmailId)).append("\n");
    sb.append("    accountWithBankCountryId: ").append(toIndentedString(accountWithBankCountryId)).append("\n");
    sb.append("    paymentRequestedForexCustomerRate: ").append(toIndentedString(paymentRequestedForexCustomerRate)).append("\n");
    sb.append("    accountType: ").append(toIndentedString(accountType)).append("\n");
    sb.append("    requestedAmount: ").append(toIndentedString(requestedAmount)).append("\n");
    sb.append("    requestedCurrency: ").append(toIndentedString(requestedCurrency)).append("\n");
    sb.append("    preAuthorizationReference: ").append(toIndentedString(preAuthorizationReference)).append("\n");
    sb.append("    sourceType: ").append(toIndentedString(sourceType)).append("\n");
    sb.append("    cutOffTime: ").append(toIndentedString(cutOffTime)).append("\n");
    sb.append("    simulatedAt: ").append(toIndentedString(simulatedAt)).append("\n");
    sb.append("    simulationChecked: ").append(toIndentedString(simulationChecked)).append("\n");
    sb.append("    lockedEventReference: ").append(toIndentedString(lockedEventReference)).append("\n");
    sb.append("    simulationProduct: ").append(toIndentedString(simulationProduct)).append("\n");
    sb.append("    debtorAgent: ").append(toIndentedString(debtorAgent)).append("\n");
    sb.append("    messagePriority: ").append(toIndentedString(messagePriority)).append("\n");
    sb.append("    country: ").append(toIndentedString(country)).append("\n");
    sb.append("    intermediaryFiBicCode: ").append(toIndentedString(intermediaryFiBicCode)).append("\n");
    sb.append("    intermediaryFiRoutingNo: ").append(toIndentedString(intermediaryFiRoutingNo)).append("\n");
    sb.append("    creditorName: ").append(toIndentedString(creditorName)).append("\n");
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

