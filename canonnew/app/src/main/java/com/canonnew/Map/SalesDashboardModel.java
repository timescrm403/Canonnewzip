package com.canonnew.Map;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class SalesDashboardModel {
    @SerializedName("SalesDashBoardValues")
    @Expose
    private List<SalesDashBoardValue> salesDashBoardValues = null;

    public List<SalesDashBoardValue> getSalesDashBoardValues() {
        return salesDashBoardValues;
    }

    public void setSalesDashBoardValues(List<SalesDashBoardValue> salesDashBoardValues) {
        this.salesDashBoardValues = salesDashBoardValues;
    }
    public class SalesDashBoardValue {
        @SerializedName("TOpenCount")
        @Expose
        private String tOpenCount;
        @SerializedName("TInprogressCount")
        @Expose
        private String tInprogressCount;
        @SerializedName("TCompletedCount")
        @Expose
        private String tCompletedCount;
        @SerializedName("TClosedCount")
        @Expose
        private String tClosedCount;
        @SerializedName("TCallBackCount")
        @Expose
        private String tCallBackCount;
        @SerializedName("TNotInterestCount")
        @Expose
        private String tNotInterestCount;
        @SerializedName("WOpenCount")
        @Expose
        private String wOpenCount;
        @SerializedName("WInprogressCount")
        @Expose
        private String wInprogressCount;
        @SerializedName("WCompletedCount")
        @Expose
        private String wCompletedCount;
        @SerializedName("WClosedCount")
        @Expose
        private String wClosedCount;
        @SerializedName("WCallBackCount")
        @Expose
        private String wCallBackCount;
        @SerializedName("WNotInterestCount")
        @Expose
        private String wNotInterestCount;
        @SerializedName("MOpenCount")
        @Expose
        private String mOpenCount;

        public String gettOpenCount() {
            return tOpenCount;
        }

        public void settOpenCount(String tOpenCount) {
            this.tOpenCount = tOpenCount;
        }

        public String getwOpenCount() {
            return wOpenCount;
        }

        public void setwOpenCount(String wOpenCount) {
            this.wOpenCount = wOpenCount;
        }

        public String getmOpenCount() {
            return mOpenCount;
        }

        public void setmOpenCount(String mOpenCount) {
            this.mOpenCount = mOpenCount;
        }

        @SerializedName("MInprogressCount")
        @Expose
        private String mInprogressCount;
        @SerializedName("MCompletedCount")
        @Expose
        private String mCompletedCount;
        @SerializedName("MClosedCount")
        @Expose
        private String mClosedCount;
        @SerializedName("MCallBackCount")
        @Expose
        private String mCallBackCount;
        @SerializedName("MNotInterestCount")
        @Expose
        private String mNotInterestCount;

        public String getTInprogressCount() {
            return tInprogressCount;
        }

        public void setTInprogressCount(String tInprogressCount) {
            this.tInprogressCount = tInprogressCount;
        }

        public String getTCompletedCount() {
            return tCompletedCount;
        }

        public void setTCompletedCount(String tCompletedCount) {
            this.tCompletedCount = tCompletedCount;
        }

        public String getTClosedCount() {
            return tClosedCount;
        }

        public void setTClosedCount(String tClosedCount) {
            this.tClosedCount = tClosedCount;
        }

        public String getTCallBackCount() {
            return tCallBackCount;
        }

        public void setTCallBackCount(String tCallBackCount) {
            this.tCallBackCount = tCallBackCount;
        }

        public String getTNotInterestCount() {
            return tNotInterestCount;
        }

        public void setTNotInterestCount(String tNotInterestCount) {
            this.tNotInterestCount = tNotInterestCount;
        }

        public String getWInprogressCount() {
            return wInprogressCount;
        }

        public void setWInprogressCount(String wInprogressCount) {
            this.wInprogressCount = wInprogressCount;
        }

        public String getWCompletedCount() {
            return wCompletedCount;
        }

        public void setWCompletedCount(String wCompletedCount) {
            this.wCompletedCount = wCompletedCount;
        }

        public String getWClosedCount() {
            return wClosedCount;
        }

        public void setWClosedCount(String wClosedCount) {
            this.wClosedCount = wClosedCount;
        }

        public String getWCallBackCount() {
            return wCallBackCount;
        }

        public void setWCallBackCount(String wCallBackCount) {
            this.wCallBackCount = wCallBackCount;
        }

        public String getWNotInterestCount() {
            return wNotInterestCount;
        }

        public void setWNotInterestCount(String wNotInterestCount) {
            this.wNotInterestCount = wNotInterestCount;
        }

        public String getMInprogressCount() {
            return mInprogressCount;
        }

        public void setMInprogressCount(String mInprogressCount) {
            this.mInprogressCount = mInprogressCount;
        }

        public String getMCompletedCount() {
            return mCompletedCount;
        }

        public void setMCompletedCount(String mCompletedCount) {
            this.mCompletedCount = mCompletedCount;
        }

        public String getMClosedCount() {
            return mClosedCount;
        }

        public void setMClosedCount(String mClosedCount) {
            this.mClosedCount = mClosedCount;
        }

        public String getMCallBackCount() {
            return mCallBackCount;
        }

        public void setMCallBackCount(String mCallBackCount) {
            this.mCallBackCount = mCallBackCount;
        }

        public String getMNotInterestCount() {
            return mNotInterestCount;
        }

        public void setMNotInterestCount(String mNotInterestCount) {
            this.mNotInterestCount = mNotInterestCount;
        }

    }
}
