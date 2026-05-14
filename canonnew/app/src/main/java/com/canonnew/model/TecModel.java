package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class TecModel{

    @SerializedName("TechnicationList")
    @Expose
    private List<TechnicationList> technicationList = null;

    public List<TechnicationList> getTechnicationList() {
        return technicationList;
    }

    public void setTechnicationList(List<TechnicationList> technicationList) {
        this.technicationList = technicationList;
    }

    public class TechnicationList {

        @SerializedName("empid")
        @Expose
        public String empid;
        @SerializedName("empname")
        @Expose
        private String empname;
        @SerializedName("Desgination")
        @Expose
        private String desgination;

        public String getDesgination() {
            return desgination;
        }

        public void setDesgination(String desgination) {
            this.desgination = desgination;
        }

        public String getEmpid() {
            return empid;
        }

        public void setEmpid(String empid) {
            this.empid = empid;
        }

        public String getEmpname() {
            return empname;
        }

        public void setEmpname(String empname) {
            this.empname = empname;
        }

    }
}
