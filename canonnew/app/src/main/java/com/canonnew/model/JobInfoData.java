package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class JobInfoData {


    @SerializedName("JobInfo")
    public List<JobInfo> JobInfo;

    public static class JobInfo {
        @SerializedName("JobDate")
        public String JobDate;
        @SerializedName("JobId")
        public String JobId;
        @SerializedName("CustomerId")
        public String CustomerId;
        @SerializedName("MachineId")
        public String MachineId;
        @SerializedName("ContractId")
        public String ContractId;
        @SerializedName("JobType")
        public String JobType;
        @SerializedName("Part")
        public String Part;
        @SerializedName("MainComplaint")
        public String MainComplaint;
        @SerializedName("Detail")
        public String Detail;
        @SerializedName("Reason")
        public String Reason;
        @SerializedName("JobStatus")
        public String JobStatus;
        @SerializedName("CommittedOn")
        public String CommittedOn;
        @SerializedName("Updated")
        public String Updated;
        @SerializedName("UpdatedBy")
        public String UpdatedBy;
        @SerializedName("Desc1")
        public String Desc1;
        @SerializedName("Desc2")
        public String Desc2;
        @SerializedName("Desc3")
        public String Desc3;
        @SerializedName("SubStatus")
        public String SubStatus;
        @SerializedName("priority")
        public String priority;
        @SerializedName("ConSchedule")
        public String ConSchedule;
        @SerializedName("IsDuplicate")
        public String IsDuplicate;
        @SerializedName("specialattention")
        public String specialattention;
        @SerializedName("JobLocation")
        public String JobLocation;
        @SerializedName("customjobid")
        public String customjobid;
        @SerializedName("Inserted")
        public String Inserted;
        @SerializedName("CompletedBy")
        public String CompletedBy;
        @SerializedName("Completed")
        public String Completed;
        @SerializedName("Visited")
        public String Visited;
        @SerializedName("LabourCharges")
        public String LabourCharges;
        @SerializedName("SpareEstim")
        public String SpareEstim;
        @SerializedName("Accessories")
        public String Accessories;
        @SerializedName("Desc4")
        public String Desc4;
        @SerializedName("Desc5")
        public String Desc5;
        @SerializedName("OperatingHrs")
        public String OperatingHrs;
        @SerializedName("AllocationId")
        public String AllocationId;
        @SerializedName("JobId1")
        public String JobId1;
        @SerializedName("VisitId")
        public String VisitId;
        @SerializedName("JobDetail")
        public String JobDetail;
        @SerializedName("TechnicianCode")
        public String TechnicianCode;
        @SerializedName("Helper1Code")
        public String Helper1Code;
        @SerializedName("Helper2Code")
        public String Helper2Code;
        @SerializedName("Helper3Code")
        public String Helper3Code;
        @SerializedName("Helper4Code")
        public String Helper4Code;
        @SerializedName("TargetDate")
        public String TargetDate;
        @SerializedName("Updated1")
        public String Updated1;
        @SerializedName("AllocDate")
        public String AllocDate;
        @SerializedName("SManager")
        public String SManager;
        @SerializedName("AllocatedBy")
        public String AllocatedBy;
        @SerializedName("Supervisor")
        public String Supervisor;
        @SerializedName("TechnicianFeedBack")
        public String TechnicianFeedBack;
        @SerializedName("CustomerFeedBack")
        public String CustomerFeedBack;
    }
}
