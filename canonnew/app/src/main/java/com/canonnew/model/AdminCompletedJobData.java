package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class AdminCompletedJobData {


    @SerializedName("CompletedJobs")
    public List<CompletedJobs> CompletedJobs;

    public static class CompletedJobs {
        @SerializedName("JobId")
        public String JobId;
        @SerializedName("Job Date")
        public String JobDate;
        @SerializedName("Committed On")
        public String CommittedOn;
        @SerializedName("Customer Detail")
        public String CustomerDetail;
        @SerializedName("Area")
        public String Area;
        @SerializedName("Zone")
        public String Zone;
        @SerializedName("Machine Details")
        public String MachineDetails;
        @SerializedName("Contract Details")
        public String ContractDetails;
        @SerializedName("Complaint")
        public String Complaint;
        @SerializedName("Complaint Details")
        public String ComplaintDetails;
        @SerializedName("Priority")
        public String Priority;
        @SerializedName("Attended By")
        public String  AttendedBy;
        @SerializedName("ReportNumber")
        public String  ReportNumber;
        @SerializedName("UpdatedOn")
        public String  UpdatedOn;
        public String header;
    }
}
