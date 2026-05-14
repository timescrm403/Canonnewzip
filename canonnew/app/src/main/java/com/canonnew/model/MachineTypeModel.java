package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class MachineTypeModel {
    @SerializedName("MacineTypeList")
    @Expose
    private List<MacineTypeList> macineTypeList = null;

    public List<MacineTypeList> getMacineTypeList() {
        return macineTypeList;
    }

    public void setMacineTypeList(List<MacineTypeList> macineTypeList) {
        this.macineTypeList = macineTypeList;
    }

    public class MacineTypeList {

        @SerializedName("MacTypeId")
        @Expose
        private String macTypeId;
        @SerializedName("MacType")
        @Expose
        private String macType;
        @SerializedName("MacDescription")
        @Expose
        private String macDescription;

        public String getMacTypeId() {
            return macTypeId;
        }

        public void setMacTypeId(String macTypeId) {
            this.macTypeId = macTypeId;
        }

        public String getMacType() {
            return macType;
        }

        public void setMacType(String macType) {
            this.macType = macType;
        }

        public String getMacDescription() {
            return macDescription;
        }

        public void setMacDescription(String macDescription) {
            this.macDescription = macDescription;
        }

    }
}
