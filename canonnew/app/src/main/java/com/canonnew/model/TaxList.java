package com.canonnew.model;


import com.google.gson.annotations.Expose;


import com.google.gson.annotations.SerializedName;

import java.util.List;

public class TaxList {

    @SerializedName("TaxInfo")
    @Expose
    private List<TaxInfo> taxInfo = null;

    public List<TaxInfo> getTaxInfo() {
        return taxInfo;
    }

    public void setTaxInfo(List<TaxInfo> taxInfo) {
        this.taxInfo = taxInfo;
    }

    public class TaxInfo {

        @SerializedName("TaxCode")
        @Expose
        private String taxCode;
        @SerializedName("Rate")
        @Expose
        private String rate;

        public String getTaxCode() {
            return taxCode;
        }

        public void setTaxCode(String taxCode) {
            this.taxCode = taxCode;
        }

        public String getRate() {
            return rate;
        }

        public void setRate(String rate) {
            this.rate = rate;
        }

    }

}