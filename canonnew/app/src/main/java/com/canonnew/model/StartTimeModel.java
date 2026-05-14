package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class StartTimeModel {
    @SerializedName("TrackingDetails")
    @Expose
    private List<TrackingDetail> trackingDetails = null;

    public List<TrackingDetail> getTrackingDetails() {
        return trackingDetails;
    }

    public void setTrackingDetails(List<TrackingDetail> trackingDetails) {
        this.trackingDetails = trackingDetails;
    }

    public class TrackingDetail {

        @SerializedName("EmployeeId")
        @Expose
        private String employeeId;
        @SerializedName("TrackDate")
        @Expose
        private String trackDate;
        @SerializedName("ReadingStart")
        @Expose
        private String readingStart;
        @SerializedName("ReadingEnd")
        @Expose
        private String readingEnd;
        @SerializedName("Rate")
        @Expose
        private String rate;
        @SerializedName("Amount")
        @Expose
        private String amount;
        @SerializedName("Kilometer")
        @Expose
        private String kilometer;
        @SerializedName("JobId")
        @Expose
        private String jobId;
        @SerializedName("Updated")
        @Expose
        private String updated;

        public String getEmployeeId() {
            return employeeId;
        }

        public void setEmployeeId(String employeeId) {
            this.employeeId = employeeId;
        }

        public String getTrackDate() {
            return trackDate;
        }

        public void setTrackDate(String trackDate) {
            this.trackDate = trackDate;
        }

        public String getReadingStart() {
            return readingStart;
        }

        public void setReadingStart(String readingStart) {
            this.readingStart = readingStart;
        }

        public String getReadingEnd() {
            return readingEnd;
        }

        public void setReadingEnd(String readingEnd) {
            this.readingEnd = readingEnd;
        }

        public String getRate() {
            return rate;
        }

        public void setRate(String rate) {
            this.rate = rate;
        }

        public String getAmount() {
            return amount;
        }

        public void setAmount(String amount) {
            this.amount = amount;
        }

        public String getKilometer() {
            return kilometer;
        }

        public void setKilometer(String kilometer) {
            this.kilometer = kilometer;
        }

        public String getJobId() {
            return jobId;
        }

        public void setJobId(String jobId) {
            this.jobId = jobId;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

    }
}
