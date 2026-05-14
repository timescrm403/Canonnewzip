package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class JobList {


    @SerializedName("JobInfo")
    public List<JobInfo> JobInfo;

    public static class JobInfo {
        @SerializedName("Job Date")
        public String Job_Date;
        @SerializedName("JobId")
        public String JobId;
        @SerializedName("MachineId")
        public String MachineId;
        @SerializedName("Status")
        public String Status;
        @SerializedName("Complaint")
        public String Complaint;
        @SerializedName("Visit")
        public String Visit;
        @SerializedName("Detail")
        public String Detail;
        @SerializedName("feedback")
        public String feedback;
        @SerializedName("ReportNo")
        public String ReportNo;
        @SerializedName("CompletionDate")
        public String CompletionDate;
        @SerializedName("Type")
        public String Type;
        @SerializedName("EmpName")
        public String EmpName;
        @SerializedName("Reason for Pending")
        public String Reason_for_Pending;
    }
}
