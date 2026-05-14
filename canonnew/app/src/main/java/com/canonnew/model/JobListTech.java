package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.io.Serializable;
import java.util.List;



public class JobListTech {

    @SerializedName("OpenJobs")
    public List<Jobs> OpenJobs;
    @SerializedName("AllocatedJobs")
    public List<Jobs> AllocatedJobs;
    @SerializedName("InProgressJobs")
    public List<Jobs> InProgressJobs;
    @SerializedName("CompletedJobs")
    public List<Jobs> CompletedJobs;
    @SerializedName("EstimateJobs")
    public List<Jobs> EstimateJobs;

    public static class Jobs implements Serializable {
        @SerializedName("JobId")
        public String JobId;
        @SerializedName("Job Date")
        public String JobDate;

        @SerializedName("mobile1")
        public String mobile1;
        @SerializedName("mobile2")
        public String mobile2;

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
        public String AttendedBy;
        @SerializedName("UpdatedOn")
        public String UpdatedOn;
        @SerializedName("ReportNumber")
        public String ReportNumber;

        @SerializedName("JobCallNo")
        public String JobCallNo;
        @SerializedName("Jobdetail")
        public String Jobdetail;

        public String header;
        public int job_type;
    }
}
