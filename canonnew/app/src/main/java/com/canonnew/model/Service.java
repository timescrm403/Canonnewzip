package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Service {
    @SerializedName("MasterServices")
    @Expose
    private List<MasterService> masterServices = null;

    public List<MasterService> getMasterServices() {
        return masterServices;
    }

    public void setMasterServices(List<MasterService> masterServices) {
        this.masterServices = masterServices;
    }
    public class MasterService {

        @SerializedName("ServiceId")
        @Expose
        private String serviceId;
        @SerializedName("ServiceCode")
        @Expose
        private String serviceCode;
        @SerializedName("Description")
        @Expose
        private String description;
        @SerializedName("ServiceCost")
        @Expose
        private String serviceCost;
        @SerializedName("Updated")
        @Expose
        private String updated;
        @SerializedName("HSNCode")
        @Expose
        private String hSNCode;

        public String getServiceId() {
            return serviceId;
        }

        public void setServiceId(String serviceId) {
            this.serviceId = serviceId;
        }

        public String getServiceCode() {
            return serviceCode;
        }

        public void setServiceCode(String serviceCode) {
            this.serviceCode = serviceCode;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getServiceCost() {
            return serviceCost;
        }

        public void setServiceCost(String serviceCost) {
            this.serviceCost = serviceCost;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

        public String getHSNCode() {
            return hSNCode;
        }

        public void setHSNCode(String hSNCode) {
            this.hSNCode = hSNCode;
        }

    }
}
