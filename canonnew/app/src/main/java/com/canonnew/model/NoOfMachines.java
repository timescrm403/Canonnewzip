package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;

public class NoOfMachines implements Serializable {

    @SerializedName("CustomerInfo")
    @Expose
    private List<CustomerInfo> customerInfo = null;

    public List<CustomerInfo> getCustomerInfo() {
        return customerInfo;
    }

    public void setCustomerInfo(List<CustomerInfo> customerInfo) {
        this.customerInfo = customerInfo;
    }
    public class CustomerInfo {

        @SerializedName("CustomerId")
        @Expose
        private String customerId;
        @SerializedName("CustomerName")
        @Expose
        private String customerName;
        @SerializedName("Mobile1")
        @Expose
        private String mobile1;

        public String getCustomerId() {
            return customerId;
        }

        public void setCustomerId(String customerId) {
            this.customerId = customerId;
        }

        public String getCustomerName() {
            return customerName;
        }

        public void setCustomerName(String customerName) {
            this.customerName = customerName;
        }

        public String getMobile1() {
            return mobile1;
        }

        public void setMobile1(String mobile1) {
            this.mobile1 = mobile1;
        }

    }
}
