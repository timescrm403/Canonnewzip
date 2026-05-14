package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SalesDashModel {
    @SerializedName("DashBoardValues")
    @Expose
    private List<DashBoardValue> dashBoardValues = null;

    public List<DashBoardValue> getDashBoardValues() {
        return dashBoardValues;
    }

    public void setDashBoardValues(List<DashBoardValue> dashBoardValues) {
        this.dashBoardValues = dashBoardValues;
    }

    public class DashBoardValue {

        @SerializedName("TOpenJobsCount")
        @Expose
        private String tOpenJobsCount;
        @SerializedName("TInProgressJobsCount")
        @Expose
        private String tInProgressJobsCount;
        @SerializedName("TCompletedJobsCount")
        @Expose
        private String tCompletedJobsCount;
        @SerializedName("TClosedJobsCount")
        @Expose
        private String tClosedJobsCount;
        @SerializedName("TOutStandingAmount")
        @Expose
        private String tOutStandingAmount;
        @SerializedName("TReceiptAmount")
        @Expose
        private String tReceiptAmount;
        @SerializedName("TPendingAmount")
        @Expose
        private String tPendingAmount;
        @SerializedName("WOpenJobsCount")
        @Expose
        private String wOpenJobsCount;
        @SerializedName("WInProgressJobsCount")
        @Expose
        private String wInProgressJobsCount;
        @SerializedName("WCompletedJobsCount")
        @Expose
        private String wCompletedJobsCount;
        @SerializedName("WClosedJobsCount")
        @Expose
        private String wClosedJobsCount;
        @SerializedName("WOutStandingAmount")
        @Expose
        private String wOutStandingAmount;
        @SerializedName("WReceiptAmount")
        @Expose
        private String wReceiptAmount;
        @SerializedName("WPendingAmount")
        @Expose
        private String wPendingAmount;
        @SerializedName("MOpenJobsCount")
        @Expose
        private String mOpenJobsCount;
        @SerializedName("MInProgressJobsCount")
        @Expose
        private String mInProgressJobsCount;
        @SerializedName("MCompletedJobsCount")
        @Expose
        private String mCompletedJobsCount;
        @SerializedName("MClosedJobsCount")
        @Expose
        private String mClosedJobsCount;
        @SerializedName("MOutStandingAmount")
        @Expose
        private String mOutStandingAmount;
        @SerializedName("MReceiptAmount")
        @Expose
        private String mReceiptAmount;
        @SerializedName("MPendingAmount")
        @Expose
        private String mPendingAmount;

        public String getTOpenJobsCount() {
            return tOpenJobsCount;
        }

        public void setTOpenJobsCount(String tOpenJobsCount) {
            this.tOpenJobsCount = tOpenJobsCount;
        }

        public String getTInProgressJobsCount() {
            return tInProgressJobsCount;
        }

        public void setTInProgressJobsCount(String tInProgressJobsCount) {
            this.tInProgressJobsCount = tInProgressJobsCount;
        }

        public String getTCompletedJobsCount() {
            return tCompletedJobsCount;
        }

        public void setTCompletedJobsCount(String tCompletedJobsCount) {
            this.tCompletedJobsCount = tCompletedJobsCount;
        }

        public String getTClosedJobsCount() {
            return tClosedJobsCount;
        }

        public void setTClosedJobsCount(String tClosedJobsCount) {
            this.tClosedJobsCount = tClosedJobsCount;
        }

        public String getTOutStandingAmount() {
            return tOutStandingAmount;
        }

        public void setTOutStandingAmount(String tOutStandingAmount) {
            this.tOutStandingAmount = tOutStandingAmount;
        }

        public String getTReceiptAmount() {
            return tReceiptAmount;
        }

        public void setTReceiptAmount(String tReceiptAmount) {
            this.tReceiptAmount = tReceiptAmount;
        }

        public String getTPendingAmount() {
            return tPendingAmount;
        }

        public void setTPendingAmount(String tPendingAmount) {
            this.tPendingAmount = tPendingAmount;
        }

        public String getWOpenJobsCount() {
            return wOpenJobsCount;
        }

        public void setWOpenJobsCount(String wOpenJobsCount) {
            this.wOpenJobsCount = wOpenJobsCount;
        }

        public String getWInProgressJobsCount() {
            return wInProgressJobsCount;
        }

        public void setWInProgressJobsCount(String wInProgressJobsCount) {
            this.wInProgressJobsCount = wInProgressJobsCount;
        }

        public String getWCompletedJobsCount() {
            return wCompletedJobsCount;
        }

        public void setWCompletedJobsCount(String wCompletedJobsCount) {
            this.wCompletedJobsCount = wCompletedJobsCount;
        }

        public String getWClosedJobsCount() {
            return wClosedJobsCount;
        }

        public void setWClosedJobsCount(String wClosedJobsCount) {
            this.wClosedJobsCount = wClosedJobsCount;
        }

        public String getWOutStandingAmount() {
            return wOutStandingAmount;
        }

        public void setWOutStandingAmount(String wOutStandingAmount) {
            this.wOutStandingAmount = wOutStandingAmount;
        }

        public String getWReceiptAmount() {
            return wReceiptAmount;
        }

        public void setWReceiptAmount(String wReceiptAmount) {
            this.wReceiptAmount = wReceiptAmount;
        }

        public String getWPendingAmount() {
            return wPendingAmount;
        }

        public void setWPendingAmount(String wPendingAmount) {
            this.wPendingAmount = wPendingAmount;
        }

        public String getMOpenJobsCount() {
            return mOpenJobsCount;
        }

        public void setMOpenJobsCount(String mOpenJobsCount) {
            this.mOpenJobsCount = mOpenJobsCount;
        }

        public String getMInProgressJobsCount() {
            return mInProgressJobsCount;
        }

        public void setMInProgressJobsCount(String mInProgressJobsCount) {
            this.mInProgressJobsCount = mInProgressJobsCount;
        }

        public String getMCompletedJobsCount() {
            return mCompletedJobsCount;
        }

        public void setMCompletedJobsCount(String mCompletedJobsCount) {
            this.mCompletedJobsCount = mCompletedJobsCount;
        }

        public String getMClosedJobsCount() {
            return mClosedJobsCount;
        }

        public void setMClosedJobsCount(String mClosedJobsCount) {
            this.mClosedJobsCount = mClosedJobsCount;
        }

        public String getMOutStandingAmount() {
            return mOutStandingAmount;
        }

        public void setMOutStandingAmount(String mOutStandingAmount) {
            this.mOutStandingAmount = mOutStandingAmount;
        }

        public String getMReceiptAmount() {
            return mReceiptAmount;
        }

        public void setMReceiptAmount(String mReceiptAmount) {
            this.mReceiptAmount = mReceiptAmount;
        }

        public String getMPendingAmount() {
            return mPendingAmount;
        }

        public void setMPendingAmount(String mPendingAmount) {
            this.mPendingAmount = mPendingAmount;
        }


}}





