package com.canonnew.model;

import com.google.gson.annotations.Expose;
import com.google.gson.annotations.SerializedName;

import java.util.List;

public class AdminSalesInfo {

   /* @SerializedName("OpenAppoinments")
    @Expose
    public List<OpenAppoinment> openAppoinments = null;*/
    @SerializedName("OpenAppoinments")
    public List<Jobs> OpenAppoinments;

    @SerializedName("AllocateAppoinments")
    public List<Jobs> AllocateAppoinments;

    @SerializedName("InProgressAppoinments")
    public List<Jobs> InProgressAppoinments;

    @SerializedName("CompleteAppoinments")
    public List<Jobs> CompleteAppoinments;



    public class Jobs {


        @SerializedName("attendedby")
        @Expose
        public String attendedby;
        @SerializedName("mobile1")
        public String mobile1;
        @SerializedName("mobile2")
        public String mobile2;
        @SerializedName("AppointmentId")
        @Expose
        public String appointmentId;
        @SerializedName("EnquiryId")
        @Expose
        public String enquiryId;
        @SerializedName("CustomerId")
        @Expose
        public String customerId;
        @SerializedName("AppointmentStatus")
        @Expose
        public String appointmentStatus;
        @SerializedName("Requirements")
        @Expose
        public String requirements;
        @SerializedName("Description")
        @Expose
        public String description;
        @SerializedName("Qty")
        @Expose
        public String qty;
        @SerializedName("committedon")
        @Expose
        public String committedon;
        @SerializedName("EmpId")
        @Expose
        public String empId;
        @SerializedName("visits")
        @Expose
        public String visits;
        @SerializedName("Updated")
        @Expose
        public String updated;
        @SerializedName("Descrition")
        @Expose
        public String descrition;
        @SerializedName("ReportNumber")
        @Expose
        public String reportNumber;
        @SerializedName("Completed")
        @Expose
        public String completed;
        @SerializedName("Substatus")
        @Expose
        public String substatus;
        @SerializedName("Reason")
        @Expose
        public String reason;
        @SerializedName("UpdatedBy")
        @Expose
        public String updatedBy;
        @SerializedName("ReceivedBy")
        @Expose
        public String receivedBy;
        @SerializedName("CoordinatorId")
        @Expose
        public String coordinatorId;
        @SerializedName("CallDate")
        @Expose
        public String callDate;
        @SerializedName("CustomerInfo")
        @Expose
        public String customerInfo;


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

        public String getDescription() {
            return description;
        }

        public void setDescription(String description) {
            this.description = description;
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

        public String getDescrition() {
            return descrition;
        }

        public void setDescrition(String descrition) {
            this.descrition = descrition;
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

        public String getCustomerInfo() {
            return customerInfo;
        }

        public void setCustomerInfo(String customerInfo) {
            this.customerInfo = customerInfo;
        }

        public String getAttendedby() {
            return attendedby;
        }

        public void setAttendedby(String attendedby) {
            this.attendedby = attendedby;
        }

    }
}
