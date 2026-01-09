package com.practice.Telecom.Malaysia.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import com.fasterxml.jackson.annotation.JsonProperty;

public class TelecomRequest {

    @NotBlank
    @Size(max=50)
    @JsonProperty("LoB")
    private String lob;

    @NotBlank
    @Size(max=50)
    @JsonProperty("DocSource")
    private String docSource;

    @NotBlank
    @Size(max=50)
    @JsonProperty("CustomerID")
    private String customerId;

    @Size(max=50)
    @JsonProperty("TransactionId")
    private String transactionId;

    @Size(max=50)
    @JsonProperty("OpportunityID")
    private String opportunityId;

    @Size(max=50)
    @JsonProperty("QuoteID")
    private String quoteId;

    @Size(max=50)
    @JsonProperty("SalesOrderNo")
    private String saleOrderNo;

    @Size(max=50)
    @JsonProperty("ProjectNo")
    private String projectNo;

    @Size(max=50)
    @JsonProperty("SiteId")
    private String siteId;

    @Size(max=50)
    @JsonProperty("ServiceId")
    private String serviceId;

    @Size(max=50)
    @JsonProperty("DigitalSOFId")
    private String digitalSofId;

    @Size(max=50)
    @JsonProperty("PaymentId")
    private String paymentId;

    @Size(max=50)
    @JsonProperty("BillingAcctNo")
    private String billingAcctNo;

    @Size(max=50)
    @JsonProperty("InvoiceNo")
    private String invoiceNo;

    @NotBlank
    @JsonProperty("FileData")
    private String fileData;

    // Getters and Setters
    public String getLob() { return lob; }
    public void setLob(String lob) { this.lob = lob; }

    public String getDocSource() { return docSource; }
    public void setDocSource(String docSource) { this.docSource = docSource; }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getTransactionId() { return transactionId; }
    public void setTransactionId(String transactionId) { this.transactionId = transactionId; }

    public String getOpportunityId() { return opportunityId; }
    public void setOpportunityId(String opportunityId) { this.opportunityId = opportunityId; }

    public String getQuoteId() { return quoteId; }
    public void setQuoteId(String quoteId) { this.quoteId = quoteId; }

    public String getSaleOrderNo() { return saleOrderNo; }
    public void setSaleOrderNo(String saleOrderNo) { this.saleOrderNo = saleOrderNo; }

    public String getProjectNo() { return projectNo; }
    public void setProjectNo(String projectNo) { this.projectNo = projectNo; }

    public String getSiteId() { return siteId; }
    public void setSiteId(String siteId) { this.siteId = siteId; }

    public String getServiceId() { return serviceId; }
    public void setServiceId(String serviceId) { this.serviceId = serviceId; }

    public String getDigitalSofId() { return digitalSofId; }
    public void setDigitalSofId(String digitalSofId) { this.digitalSofId = digitalSofId; }

    public String getPaymentId() { return paymentId; }
    public void setPaymentId(String paymentId) { this.paymentId = paymentId; }

    public String getBillingAcctNo() { return billingAcctNo; }
    public void setBillingAcctNo(String billingAcctNo) { this.billingAcctNo = billingAcctNo; }

    public String getInvoiceNo() { return invoiceNo; }
    public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }

    public String getFileData() { return fileData; }
    public void setFileData(String fileData) { this.fileData = fileData; }
}
