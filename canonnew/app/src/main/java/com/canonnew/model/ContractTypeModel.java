package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ContractTypeModel {


    @SerializedName("ContractTypes")
    @Expose
    private List<ContractType> contractTypes = null;

    public List<ContractType> getContractTypes() {
        return contractTypes;
    }

    public void setContractTypes(List<ContractType> contractTypes) {
        this.contractTypes = contractTypes;
    }

    public class ContractType {

        @SerializedName("ConTypeId")
        @Expose
        private String conTypeId;
        @SerializedName("ConType")
        @Expose
        private String conType;

        public String getConTypeId() {
            return conTypeId;
        }

        public void setConTypeId(String conTypeId) {
            this.conTypeId = conTypeId;
        }

        public String getConType() {
            return conType;
        }

        public void setConType(String conType) {
            this.conType = conType;
        }

    }


}

