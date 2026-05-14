package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class CustomerData {


    @SerializedName("CustomerInfo")
    public List<CustomerInfo> CustomerInfo;

    public static class CustomerInfo {
        @SerializedName("CustomerId")
        public String CustomerId;
        @SerializedName("CustomerName")
        public String CustomerName;
        @SerializedName("Address")
        public String Address;
        @SerializedName("area")
        public String area;
        @SerializedName("mobile1")
        public String mobile1;
        @SerializedName("mobile2")
        public String mobile2;
        @SerializedName("phone1")
        public String phone1;
        @SerializedName("phone2")
        public String phone2;
        @SerializedName("city")
        public String city;
        @SerializedName("zone")
        public String zone;
        @SerializedName("SerialNum")
        public String SerialNum;
        public String header;
    }
}
