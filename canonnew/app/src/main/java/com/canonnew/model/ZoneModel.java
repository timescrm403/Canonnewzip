package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class ZoneModel {

    @SerializedName("Zones")
    @Expose
    private List<Zone> zones = null;

    public List<Zone> getZones() {
        return zones;
    }

    public void setZones(List<Zone> zones) {
        this.zones = zones;
    }
    public class Zone {

        @SerializedName("ZoneCode")
        @Expose
        private String zoneCode;
        @SerializedName("Zone")
        @Expose
        private String zone;
        @SerializedName("Updated")
        @Expose
        private String updated;

        public String getZoneCode() {
            return zoneCode;
        }

        public void setZoneCode(String zoneCode) {
            this.zoneCode = zoneCode;
        }

        public String getZone() {
            return zone;
        }

        public void setZone(String zone) {
            this.zone = zone;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

    }
}
