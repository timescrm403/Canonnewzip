package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class EnquiryDataList {

    @SerializedName("EnquiryList")
    @Expose
    private List<EnquiryList> enquiryList = null;

    public List<EnquiryList> getEnquiryList() {
        return enquiryList;
    }

    public void setEnquiryList(List<EnquiryList> enquiryList) {
        this.enquiryList = enquiryList;
    }


    public class EnquiryList {

        @SerializedName("EnquiryId")
        @Expose
        private String enquiryId;
        @SerializedName("CompanyName")
        @Expose
        private String companyName;
        @SerializedName("ContactPerson")
        @Expose
        private String contactPerson;
        @SerializedName("Mobile")
        @Expose
        private String mobile;
        @SerializedName("Phone")
        @Expose
        private String phone;
        @SerializedName("Address")
        @Expose
        private String address;
        @SerializedName("City")
        @Expose
        private String city;
        @SerializedName("EnquiryFromDate")
        @Expose
        private String enquiryFromDate;
        @SerializedName("EnquiryToDate")
        @Expose
        private String enquiryToDate;
        @SerializedName("Cost")
        @Expose
        private String cost;
        @SerializedName("ExpectedReturn")
        @Expose
        private String expectedReturn;
        @SerializedName("EmailId")
        @Expose
        private String emailId;
        @SerializedName("updated")
        @Expose
        private String updated;
        @SerializedName("Requirements")
        @Expose
        private String requirements;

        public String getEnquiryId() {
            return enquiryId;
        }

        public void setEnquiryId(String enquiryId) {
            this.enquiryId = enquiryId;
        }

        public String getCompanyName() {
            return companyName;
        }

        public void setCompanyName(String companyName) {
            this.companyName = companyName;
        }

        public String getContactPerson() {
            return contactPerson;
        }

        public void setContactPerson(String contactPerson) {
            this.contactPerson = contactPerson;
        }

        public String getMobile() {
            return mobile;
        }

        public void setMobile(String mobile) {
            this.mobile = mobile;
        }

        public String getPhone() {
            return phone;
        }

        public void setPhone(String phone) {
            this.phone = phone;
        }

        public String getAddress() {
            return address;
        }

        public void setAddress(String address) {
            this.address = address;
        }

        public String getCity() {
            return city;
        }

        public void setCity(String city) {
            this.city = city;
        }

        public String getEnquiryFromDate() {
            return enquiryFromDate;
        }

        public void setEnquiryFromDate(String enquiryFromDate) {
            this.enquiryFromDate = enquiryFromDate;
        }

        public String getEnquiryToDate() {
            return enquiryToDate;
        }

        public void setEnquiryToDate(String enquiryToDate) {
            this.enquiryToDate = enquiryToDate;
        }

        public String getCost() {
            return cost;
        }

        public void setCost(String cost) {
            this.cost = cost;
        }

        public String getExpectedReturn() {
            return expectedReturn;
        }

        public void setExpectedReturn(String expectedReturn) {
            this.expectedReturn = expectedReturn;
        }

        public String getEmailId() {
            return emailId;
        }

        public void setEmailId(String emailId) {
            this.emailId = emailId;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

        public String getRequirements() {
            return requirements;
        }

        public void setRequirements(String requirements) {
            this.requirements = requirements;
        }

    }

}
