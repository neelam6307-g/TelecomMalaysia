package com.practice.Telecom.Malaysia.entity;

import com.practice.Telecom.Malaysia.dto.TelecomRequest;
import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "TELECOM_DETAILS")
public class TelecomEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(length=50, nullable=false)
    private String lob;

    @Column(name="DOC_SOURCE", length=50, nullable=false)
    private String docSource;

    @Column(name="CUSTOMER_ID", length=50, nullable=false)
    private String customerId;

    @Column(name="TRANSACTION_ID", length=50)
    private String transactionId;

    @Column(name="OPPORTUNITY_ID", length=50)
    private String opportunityId;

    @Column(name="QUOTE_ID", length=50)
    private String quoteId;

    @Column(name="SALE_ORDER_NO", length=50)
    private String saleOrderNo;

    @Column(name="PROJECT_NO", length=50)
    private String projectNo;

    @Column(name="SITE_ID", length=50)
    private String siteId;

    @Column(name="SERVICE_ID", length=50)
    private String serviceId;

    @Column(name="DIGITAL_SOF_ID", length=50)
    private String digitalSofId;

    @Column(name="PAYMENT_ID", length=50)
    private String paymentId;

    @Column(name="BILLING_ACCT_NO", length=50)
    private String billingAcctNo;

    @Column(name="INVOICE_NO", length=50)
    private String invoiceNo;

    @Lob
    private String fileData;

    @Column(name="CREATED_AT", updatable=false)
    private LocalDateTime createdAt = LocalDateTime.now();

    // Default constructor
    public TelecomEntity() {}

    // Constructor to map DTO → Entity
    public TelecomEntity(TelecomRequest request) {
        this.lob = request.getLob();
        this.docSource = request.getDocSource();
        this.customerId = request.getCustomerId();
        this.transactionId = request.getTransactionId();
        this.opportunityId = request.getOpportunityId();
        this.quoteId = request.getQuoteId();
        this.saleOrderNo = request.getSaleOrderNo();
        this.projectNo = request.getProjectNo();
        this.siteId = request.getSiteId();
        this.serviceId = request.getServiceId();
        this.digitalSofId = request.getDigitalSofId();
        this.paymentId = request.getPaymentId();
        this.billingAcctNo = request.getBillingAcctNo();
        this.invoiceNo = request.getInvoiceNo();
        this.fileData = request.getFileData();
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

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

    public String getBillingAcctNo(String billingAcctNo) { return this.billingAcctNo; }
    public void setBillingAcctNo(String billingAcctNo) { this.billingAcctNo = billingAcctNo; }

    public String getInvoiceNo() { return invoiceNo; }
    public void setInvoiceNo(String invoiceNo) { this.invoiceNo = invoiceNo; }

    public String getFileData() { return fileData; }
    public void setFileData(String fileData) { this.fileData = fileData; }

    public LocalDateTime getCreatedAt() { return createdAt; }
    public void setCreatedAt(LocalDateTime createdAt) { this.createdAt = createdAt; }
}
