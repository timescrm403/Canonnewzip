package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AreaModel {
    @SerializedName("AreaList")
    @Expose
    private List<AreaList> areaList = null;

    public List<AreaList> getAreaList() {
        return areaList;
    }

    public void setAreaList(List<AreaList> areaList) {
        this.areaList = areaList;
    }
    public class AreaList {

        @SerializedName("AreaCode")
        @Expose
        private String areaCode;
        @SerializedName("Area")
        @Expose
        private String area;
        @SerializedName("ZoneCode")
        @Expose
        private String zoneCode;
        @SerializedName("Updated")
        @Expose
        private String updated;

        public String getAreaCode() {
            return areaCode;
        }

        public void setAreaCode(String areaCode) {
            this.areaCode = areaCode;
        }

        public String getArea() {
            return area;
        }

        public void setArea(String area) {
            this.area = area;
        }

        public String getZoneCode() {
            return zoneCode;
        }

        public void setZoneCode(String zoneCode) {
            this.zoneCode = zoneCode;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

    }
}
