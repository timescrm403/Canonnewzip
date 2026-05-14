package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Amount {

    @SerializedName("AdvanceAmount")
    @Expose
    private List<AdvanceAmount> advanceAmount = null;

    public List<AdvanceAmount> getAdvanceAmount() {
        return advanceAmount;
    }

    public void setAdvanceAmount(List<AdvanceAmount> advanceAmount) {
        this.advanceAmount = advanceAmount;
    }

    public class AdvanceAmount {

        @SerializedName("TotalAmountInHand")
        @Expose
        private String totalAmountInHand;
        @SerializedName("techid")
        @Expose
        private String techid;

        public String getTotalAmountInHand() {
            return totalAmountInHand;
        }

        public void setTotalAmountInHand(String totalAmountInHand) {
            this.totalAmountInHand = totalAmountInHand;
        }

        public String getTechid() {
            return techid;
        }

        public void setTechid(String techid) {
            this.techid = techid;
        }

    }

}
