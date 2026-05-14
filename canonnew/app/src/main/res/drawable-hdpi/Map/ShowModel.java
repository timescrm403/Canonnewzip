package com.maduraiairsystems.Map;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

public class ShowModel {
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

        @SerializedName("id")
        @Expose
        private String id;
        @SerializedName("latlan")
        @Expose
        private String latlan;
        @SerializedName("empid")
        @Expose
        private String empid;
        @SerializedName("time")
        @Expose
        private String time;
        @SerializedName("address")
        @Expose
        private String address;

        public String getId() {
            return id;
        }

        public void setId(String id) {
            this.id = id;
        }

        public String getLatlan() {
            return latlan;
        }

        public void setLatlan(String latlan) {
            this.latlan = latlan;
        }

        public String getEmpid() {
            return empid;
        }

        public void setEmpid(String empid) {
            this.empid = empid;
        }

        public String getTime() {
            return time;
        }

        public void setTime(String time) {
            this.time = time;
        }
        public String getaddress() {
            return address;
        }

        public void setaddress(String address) {
            this.address = address;
        }
    }


}