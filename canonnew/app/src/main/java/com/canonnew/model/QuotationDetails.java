package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class QuotationDetails {

    @SerializedName("OpenAppoinments")
    @Expose
    private List<OpenAppoinment> openAppoinments = null;

    public List<OpenAppoinment> getOpenAppoinments() {
        return openAppoinments;
    }

    public void setOpenAppoinments(List<OpenAppoinment> openAppoinments) {
        this.openAppoinments = openAppoinments;
    }

    public class OpenAppoinment {

        @SerializedName("QuotationId")
        @Expose
        private String quotationId;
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
        @SerializedName("Amount")
        @Expose
        private String amount;
        @SerializedName("unit")
        @Expose
        private String unit;
        @SerializedName("product")
        @Expose
        private String product;
        @SerializedName("ServTax")
        @Expose
        private String servTax;
        @SerializedName("GroupName")
        @Expose
        private String groupName;
        @SerializedName("matcode")
        @Expose
        private String matcode;
        @SerializedName("Discount")
        @Expose
        private String discount;
        @SerializedName("HSN")
        @Expose
        private String hSN;

        public String getQuotationId() {
            return quotationId;
        }

        public void setQuotationId(String quotationId) {
            this.quotationId = quotationId;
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

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

        public String getUnit() {
            return unit;
        }

        public void setUnit(String unit) {
            this.unit = unit;
        }

        public String getProduct() {
            return product;
        }

        public void setProduct(String product) {
            this.product = product;
        }

        public String getServTax() {
            return servTax;
        }

        public void setServTax(String servTax) {
            this.servTax = servTax;
        }

        public String getGroupName() {
            return groupName;
        }

        public void setGroupName(String groupName) {
            this.groupName = groupName;
        }

        public String getMatcode() {
            return matcode;
        }

        public void setMatcode(String matcode) {
            this.matcode = matcode;
        }

        public String getDiscount() {
            return discount;
        }

        public void setDiscount(String discount) {
            this.discount = discount;
        }

        public String getHSN() {
            return hSN;
        }

        public void setHSN(String hSN) {
            this.hSN = hSN;
        }

    }

}