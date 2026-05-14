package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class AdminJobData {
    @SerializedName("OpenJobs")
    public List<Jobs> OpenJobs;
    @SerializedName("AllocatedJobs")
    public List<Jobs> AllocatedJobs;
    @SerializedName("InProgressJobs")
    public List<Jobs> InProgressJobs;
    @SerializedName("ReOpenJobs")
    public List<Jobs> ReOpenJobs;
    @SerializedName("EstimateJobs")
    public List<Jobs> EstimateJobs;


    public static class Jobs {
        @SerializedName("JobId")
        public String JobId;
        @SerializedName("Job Date")
        public String JobDate;
        @SerializedName("Committed On")
        public String CommittedOn;
        @SerializedName("WarrantyStatus")
        public String WarrantyStatus;
        @SerializedName("Jobdetail")
        public String Jobdetail;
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
        public String AttendedBy;
        public String header;
    }

}
