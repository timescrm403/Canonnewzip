package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class TrackingModel {

    @SerializedName("TrackingRate")
    @Expose
    private List<TrackingRate> trackingRate = null;

    public List<TrackingRate> getTrackingRate() {
        return trackingRate;
    }

    public void setTrackingRate(List<TrackingRate> trackingRate) {
        this.trackingRate = trackingRate;
    }
    public class TrackingRate {

        @SerializedName("Attribute")
        @Expose
        private String attribute;
        @SerializedName("AttValue")
        @Expose
        private String attValue;

        public String getAttribute() {
            return attribute;
        }

        public void setAttribute(String attribute) {
            this.attribute = attribute;
        }

        public String getAttValue() {
            return attValue;
        }

        public void setAttValue(String attValue) {
            this.attValue = attValue;
        }

    }
}
