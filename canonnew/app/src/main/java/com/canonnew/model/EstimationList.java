package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class EstimationList {

    @SerializedName("QuotationDetails")
    @Expose
    private List<QuotationDetail> quotationDetails = null;
    @SerializedName("QuotationItemDetails")
    @Expose
    private List<QuotationItemDetail> quotationItemDetails = null;

    public List<QuotationDetail> getQuotationDetails() {
        return quotationDetails;
    }

    public void setQuotationDetails(List<QuotationDetail> quotationDetails) {
        this.quotationDetails = quotationDetails;
    }

    public List<QuotationItemDetail> getQuotationItemDetails() {
        return quotationItemDetails;
    }

    public void setQuotationItemDetails(List<QuotationItemDetail> quotationItemDetails) {
        this.quotationItemDetails = quotationItemDetails;
    }

    public class QuotationDetail {

        @SerializedName("quotationid")
        @Expose
        private String quotationid;
        @SerializedName("quotationdate")
        @Expose
        private String quotationdate;
        @SerializedName("customerid")
        @Expose
        private String customerid;
        @SerializedName("NetAmount")
        @Expose
        private String netAmount;
        @SerializedName("jobid")
        @Expose
        private String jobid;
        @SerializedName("Amount")
        @Expose
        private String amount;

        public String getQuotationid() {
            return quotationid;
        }

        public void setQuotationid(String quotationid) {
            this.quotationid = quotationid;
        }

        public String getQuotationdate() {
            return quotationdate;
        }

        public void setQuotationdate(String quotationdate) {
            this.quotationdate = quotationdate;
        }

        public String getCustomerid() {
            return customerid;
        }

        public void setCustomerid(String customerid) {
            this.customerid = customerid;
        }

        public String getNetAmount() {
            return netAmount;
        }

        public void setNetAmount(String netAmount) {
            this.netAmount = netAmount;
        }

        public String getJobid() {
            return jobid;
        }

        public void setJobid(String jobid) {
            this.jobid = jobid;
        }

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

    }

    public class QuotationItemDetail {

        @SerializedName("quotationid")
        @Expose
        private String quotationid;
        @SerializedName("Description")
        @Expose
        private String description;
        @SerializedName("Qty")
        @Expose
        private String qty;
        @SerializedName("Rate")
        @Expose
        private String rate;
        @SerializedName("Tax")
        @Expose
        private String tax;
        @SerializedName("NetAmount")
        @Expose
        private String netAmount;
        @SerializedName("HSN")
        @Expose
        private String hSN;

        public String getQuotationid() {
            return quotationid;
        }

        public void setQuotationid(String quotationid) {
            this.quotationid = quotationid;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getQty() {
            return qty;
        }

        public void setQty(String qty) {
            this.qty = qty;
        }

        public String getRate() {
            return rate;
        }

        public void setRate(String rate) {
            this.rate = rate;
        }

        public String getTax() {
            return tax;
        }

        public void setTax(String tax) {
            this.tax = tax;
        }

        public String getNetAmount() {
            return netAmount;
        }

        public void setNetAmount(String netAmount) {
            this.netAmount = netAmount;
        }

        public String getHSN() {
            return hSN;
        }

        public void setHSN(String hSN) {
            this.hSN = hSN;
        }

    }

}