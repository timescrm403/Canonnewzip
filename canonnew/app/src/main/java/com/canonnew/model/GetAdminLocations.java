package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class GetAdminLocations {

    @SerializedName("LoginHistory")
    @Expose
    private List<LoginHistory> loginHistory = null;

    public List<LoginHistory> getLoginHistory() {
        return loginHistory;
    }

    public void setLoginHistory(List<LoginHistory> loginHistory) {
        this.loginHistory = loginHistory;
    }

    public class LoginHistory {
        @SerializedName("empid")
        @Expose
        public String empid;
        @SerializedName("empname")
        @Expose
        public String empname;
        @SerializedName("LoginTime")
        @Expose
        public String loginTime;
        @SerializedName("LogoutTime")
        @Expose
        public String logoutTime;
        @SerializedName("LoginPlace")
        @Expose
        public String loginPlace;
        @SerializedName("LogoutPlace")
        @Expose
        public String logoutPlace;
        @SerializedName("LoginAddress")
        @Expose
        public String loginAddress;
        @SerializedName("LogoutAddress")
        @Expose
        public String logoutAddress;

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

        public String getLoginTime() {
            return loginTime;
        }

        public void setLoginTime(String loginTime) {
            this.loginTime = loginTime;
        }

        public String getLogoutTime() {
            return logoutTime;
        }

        public void setLogoutTime(String logoutTime) {
            this.logoutTime = logoutTime;
        }

        public String getLoginPlace() {
            return loginPlace;
        }

        public void setLoginPlace(String loginPlace) {
            this.loginPlace = loginPlace;
        }

        public String getLogoutPlace() {
            return logoutPlace;
        }

        public void setLogoutPlace(String logoutPlace) {
            this.logoutPlace = logoutPlace;
        }

        public String getLoginAddress() {
            return loginAddress;
        }

        public void setLoginAddress(String loginAddress) {
            this.loginAddress = loginAddress;
        }

        public String getLogoutAddress() {
            return logoutAddress;
        }

        public void setLogoutAddress(String logoutAddress) {
            this.logoutAddress = logoutAddress;
        }

    }
}
