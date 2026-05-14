package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ContractSchemeModel {



    @SerializedName("ContractSchemes")
    @Expose
    private List<ContractScheme> contractSchemes = null;

    public List<ContractScheme> getContractSchemes() {
        return contractSchemes;
    }

    public void setContractSchemes(List<ContractScheme> contractSchemes) {
        this.contractSchemes = contractSchemes;
    }


    public class ContractScheme {

        @SerializedName("ConSchemeId")
        @Expose
        private String conSchemeId;
        @SerializedName("ConScheme")
        @Expose
        private String conScheme;

        public String getConSchemeId() {
            return conSchemeId;
        }

        public void setConSchemeId(String conSchemeId) {
            this.conSchemeId = conSchemeId;
        }

        public String getConScheme() {
            return conScheme;
        }

        public void setConScheme(String conScheme) {
            this.conScheme = conScheme;
        }

    }
}
