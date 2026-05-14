package com.canonnew.Map;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class Salesmodel {


    @SerializedName("SalesEmployees")
    @Expose
    private List<SalesEmployee> salesEmployees = null;

    public List<SalesEmployee> getSalesEmployees() {
        return salesEmployees;
    }

    public void setSalesEmployees(List<SalesEmployee> salesEmployees) {
        this.salesEmployees = salesEmployees;
    }


    public class SalesEmployee {

        @SerializedName("EmpId")
        @Expose
        public String empId;
        @SerializedName("EmpName")
        @Expose
        private String empName;
        @SerializedName("EmpCatCode")
        @Expose
        private String empCatCode;
        @SerializedName("Mobile1")
        @Expose
        private String mobile1;
        @SerializedName("EmailId")
        @Expose
        private String emailId;
        @SerializedName("Desgination")
        @Expose
        private String desgination;
        public String getDesgination() {
            return desgination;
        }

        public void setDesgination(String desgination) {
            this.desgination = desgination;
        }




        public String getEmpId() {
            return empId;
        }

        public void setEmpId(String empId) {
            this.empId = empId;
        }

        public String getEmpName() {
            return empName;
        }

        public void setEmpName(String empName) {
            this.empName = empName;
        }

        public String getEmpCatCode() {
            return empCatCode;
        }

        public void setEmpCatCode(String empCatCode) {
            this.empCatCode = empCatCode;
        }

        public String getMobile1() {
            return mobile1;
        }

        public void setMobile1(String mobile1) {
            this.mobile1 = mobile1;
        }

        public String getEmailId() {
            return emailId;
        }

        public void setEmailId(String emailId) {
            this.emailId = emailId;
        }

    }
}
