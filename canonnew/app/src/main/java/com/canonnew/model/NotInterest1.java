package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class NotInterest1 {
    @SerializedName("NotInterstedAppoinments")
    @Expose
    private List<NotInterstedAppoinment> notInterstedAppoinments = null;

    public List<NotInterstedAppoinment> getNotInterstedAppoinments() {
        return notInterstedAppoinments;
    }

    public void setNotInterstedAppoinments(List<NotInterstedAppoinment> notInterstedAppoinments) {
        this.notInterstedAppoinments = notInterstedAppoinments;
    }

    public class NotInterstedAppoinment {

        @SerializedName("CustomerFeedBack")
        @Expose
        private String CustomerFeedBack;

        @SerializedName("attendedby")
        @Expose
        private String attendedby;
        @SerializedName("CustomerInfo")
        @Expose
        private String customerInfo;
        @SerializedName("AppointmentId")
        @Expose
        private String appointmentId;
        @SerializedName("EnquiryId")
        @Expose
        private String enquiryId;
        @SerializedName("CustomerId")
        @Expose
        private String customerId;
        @SerializedName("AppointmentStatus")
        @Expose
        private String appointmentStatus;
        @SerializedName("Requirements")
        @Expose
        private String requirements;
        @SerializedName("Qty")
        @Expose
        private String qty;
        @SerializedName("committedon")
        @Expose
        private String committedon;
        @SerializedName("EmpId")
        @Expose
        private String empId;
        @SerializedName("visits")
        @Expose
        private String visits;
        @SerializedName("Updated")
        @Expose
        private String updated;
        @SerializedName("Description")
        @Expose
        private String description;
        @SerializedName("ReportNumber")
        @Expose
        private String reportNumber;
        @SerializedName("Completed")
        @Expose
        private String completed;
        @SerializedName("Substatus")
        @Expose
        private String substatus;
        @SerializedName("Reason")
        @Expose
        private String reason;
        @SerializedName("UpdatedBy")
        @Expose
        private String updatedBy;
        @SerializedName("ReceivedBy")
        @Expose
        private String receivedBy;
        @SerializedName("CoordinatorId")
        @Expose
        private String coordinatorId;
        @SerializedName("CallDate")
        @Expose
        private String callDate;
        @SerializedName("FollowupDate")
        @Expose
        private String followupDate;
        @SerializedName("CommittedTime")
        @Expose
        private String committedTime;

        public String getAttendedby() {
            return attendedby;
        }

        public String getCustomerFeedBack() {
            return CustomerFeedBack;
        }

        public void setCustomerFeedBack(String customerFeedBack) {
            CustomerFeedBack = customerFeedBack;
        }

        public void setAttendedby(String attendedby) {
            this.attendedby = attendedby;
        }

        public String getCustomerInfo() {
            return customerInfo;
        }

        public void setCustomerInfo(String customerInfo) {
            this.customerInfo = customerInfo;
        }

        public String getAppointmentId() {
            return appointmentId;
        }

        public void setAppointmentId(String appointmentId) {
            this.appointmentId = appointmentId;
        }

        public String getEnquiryId() {
            return enquiryId;
        }

        public void setEnquiryId(String enquiryId) {
            this.enquiryId = enquiryId;
        }

        public String getCustomerId() {
            return customerId;
        }

        public void setCustomerId(String customerId) {
            this.customerId = customerId;
        }

        public String getAppointmentStatus() {
            return appointmentStatus;
        }

        public void setAppointmentStatus(String appointmentStatus) {
            this.appointmentStatus = appointmentStatus;
        }

        public String getRequirements() {
            return requirements;
        }

        public void setRequirements(String requirements) {
            this.requirements = requirements;
        }

        public String getQty() {
            return qty;
        }

        public void setQty(String qty) {
            this.qty = qty;
        }

        public String getCommittedon() {
            return committedon;
        }

        public void setCommittedon(String committedon) {
            this.committedon = committedon;
        }

        public String getEmpId() {
            return empId;
        }

        public void setEmpId(String empId) {
            this.empId = empId;
        }

        public String getVisits() {
            return visits;
        }

        public void setVisits(String visits) {
            this.visits = visits;
        }

        public String getUpdated() {
            return updated;
        }

        public void setUpdated(String updated) {
            this.updated = updated;
        }

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
        }

        public String getReportNumber() {
            return reportNumber;
        }

        public void setReportNumber(String reportNumber) {
            this.reportNumber = reportNumber;
        }

        public String getCompleted() {
            return completed;
        }

        public void setCompleted(String completed) {
            this.completed = completed;
        }

        public String getSubstatus() {
            return substatus;
        }

        public void setSubstatus(String substatus) {
            this.substatus = substatus;
        }

        public String getReason() {
            return reason;
        }

        public void setReason(String reason) {
            this.reason = reason;
        }

        public String getUpdatedBy() {
            return updatedBy;
        }

        public void setUpdatedBy(String updatedBy) {
            this.updatedBy = updatedBy;
        }

        public String getReceivedBy() {
            return receivedBy;
        }

        public void setReceivedBy(String receivedBy) {
            this.receivedBy = receivedBy;
        }

        public String getCoordinatorId() {
            return coordinatorId;
        }

        public void setCoordinatorId(String coordinatorId) {
            this.coordinatorId = coordinatorId;
        }

        public String getCallDate() {
            return callDate;
        }

        public void setCallDate(String callDate) {
            this.callDate = callDate;
        }

        public String getFollowupDate() {
            return followupDate;
        }

        public void setFollowupDate(String followupDate) {
            this.followupDate = followupDate;
        }

        public String getCommittedTime() {
            return committedTime;
        }

        public void setCommittedTime(String committedTime) {
            this.committedTime = committedTime;
        }

    }
}
