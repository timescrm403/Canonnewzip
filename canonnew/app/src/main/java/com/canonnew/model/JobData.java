package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;



/*
public class JobData {

    @SerializedName("JobTypeInfo")
    public List<JobTypeInfo> JobTypeInfo;

    @SerializedName("MainCompliantsInfo")
    public List<MainCompliantsInfo> MainCompliantsInfo;
    @SerializedName("PartCompliantsInfo")
    public List<PartCompliantsInfo> PartCompliantsInfo;
    @SerializedName("ReceivedByUsersInfo")
    public List<ReceivedByUsersInfo> ReceivedByUsersInfo;
    @SerializedName("ManagersInfo")
    public List<ManagersInfo> ManagersInfo;
    @SerializedName("TechniciantsInfo")
    public List<TechniciantsInfo> TechniciantsInfo;
    @SerializedName("PriorityInfo")
    public List<PriorityInfo> PriorityInfo;

    public static class JobTypeInfo {
        @SerializedName("JobTypeId")
        public String JobTypeId;
        @SerializedName("JobType")
        public String JobType;
    }

    public static class MainCompliantsInfo {
        @SerializedName("Description")
        public String Description;
    }

    public static class PartCompliantsInfo {
        @SerializedName("Description")
        public String Description;
    }

    public static class ReceivedByUsersInfo {
        @SerializedName("LoginId")
        public String LoginId;
        @SerializedName("UserId")
        public String UserId;
    }

    public static class ManagersInfo {
        @SerializedName("EmpId")
        public String EmpId;
        @SerializedName("EmpName")
        public String EmpName;
    }

    public static class TechniciantsInfo {
        @SerializedName("EmpId")
        public String EmpId;
        @SerializedName("EmpName")
        public String EmpName;
    }

    public static class PriorityInfo {
        @SerializedName("Priority")
        public String Priority;
        @SerializedName("Description")
        public String Description;
    }
}
*/public class JobData {

    @SerializedName("Parts")
    @Expose
    private List<Part> parts = null;

    public List<Part> getParts() {
        return parts;
    }

    public void setParts(List<Part> parts) {
        this.parts = parts;
    }
    public class Part {

        @SerializedName("Description")
        @Expose
        private String description;
        @SerializedName("TechPoints")
        @Expose
        private String techPoints;

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getTechPoints() {
            return techPoints;
        }

        public void setTechPoints(String techPoints) {
            this.techPoints = techPoints;
        }

    }

}


