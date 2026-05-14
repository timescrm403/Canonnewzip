package com.canonnew.model;


import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class JobTypeModel {
    @SerializedName("List")
    @Expose
    private java.util.List<List> list = null;

    public java.util.List<List> getList() {
        return list;
    }

    public void setList(java.util.List<List> list) {
        this.list = list;
    }

    public class List {

        @SerializedName("JobTypeId")
        @Expose
        private String jobTypeId;
        @SerializedName("JobType")
        @Expose
        private String jobType;

        public String getJobTypeId() {
            return jobTypeId;
        }

        public void setJobTypeId(String jobTypeId) {
            this.jobTypeId = jobTypeId;
        }

        public String getJobType() {
            return jobType;
        }

        public void setJobType(String jobType) {
            this.jobType = jobType;
        }

    }
}