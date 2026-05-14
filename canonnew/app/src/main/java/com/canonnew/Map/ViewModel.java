package com.canonnew.Map;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ViewModel {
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

        @SerializedName("AppId")
        @Expose
        private String appId;
        @SerializedName("Product")
        @Expose
        private String product;
        @SerializedName("ModelName")
        @Expose
        private String modelName;
        @SerializedName("Qty")
        @Expose
        private String qty;
        @SerializedName("updated")
        @Expose
        private String updated;
        @SerializedName("SubDescription")
        @Expose
        private String subDescription;
        @SerializedName("CustomerFeedback")
        @Expose
        private String customerFeedback;
        @SerializedName("TechFeedback")
        @Expose
        private String techFeedback;
        @SerializedName("FollowupDate")
        @Expose
        private String followupDate;

        public String getAppId() {
            return appId;
        }

        public void setAppId(String appId) {
            this.appId = appId;
        }

        public String getProduct() {
            return product;
        }

        public void setProduct(String product) {
            this.product = product;
        }

        public String getModelName() {
            return modelName;
        }

        public void setModelName(String modelName) {
            this.modelName = modelName;
        }

        public String getQty() {
            return qty;
        }

        public void setQty(String qty) {
            this.qty = qty;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

        public String getSubDescription() {
            return subDescription;
        }

        public void setSubDescription(String subDescription) {
            this.subDescription = subDescription;
        }

        public String getCustomerFeedback() {
            return customerFeedback;
        }

        public void setCustomerFeedback(String customerFeedback) {
            this.customerFeedback = customerFeedback;
        }

        public String getTechFeedback() {
            return techFeedback;
        }

        public void setTechFeedback(String techFeedback) {
            this.techFeedback = techFeedback;
        }

        public String getFollowupDate() {
            return followupDate;
        }

        public void setFollowupDate(String followupDate) {
            this.followupDate = followupDate;
        }}
}
