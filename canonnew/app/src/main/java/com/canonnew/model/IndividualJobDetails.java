package com.canonnew.model;

import com.google.gson.annotations.SerializedName;

import java.util.List;



public class IndividualJobDetails {


    @SerializedName("JobDetails")
    public List<JobDetails> JobDetails;
    @SerializedName("CustomerDetails")
    public List<CustomerDetails> CustomerDetails;
    @SerializedName("MachineDetails")
    public List<MachineDetails> MachineDetails;

    public static class JobDetails {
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
        @SerializedName("JobTypeName")
        public String JobTypeName;
        @SerializedName("JobStatusName")
        public String JobStatusName;
        @SerializedName("Technicians")
        public String Technicians;
        @SerializedName("CustomerFeedback")
        public String CustomerFeedback;
        @SerializedName("TechFeedback")
        public String TechFeedback;
    }

    public static class CustomerDetails {
        @SerializedName("CustCode")
        public String CustCode;
        @SerializedName("CustomerName")
        public String CustomerName;
        @SerializedName("CustCat")
        public String CustCat;
        @SerializedName("RelationId")
        public String RelationId;
        @SerializedName("ContactPerson")
        public String ContactPerson;
        @SerializedName("Mobile1")
        public String Mobile1;
        @SerializedName("Mobile2")
        public String Mobile2;
        @SerializedName("Phone1")
        public String Phone1;
        @SerializedName("Phone2")
        public String Phone2;
        @SerializedName("ZoneCode")
        public String ZoneCode;
        @SerializedName("AreaCode")
        public String AreaCode;
        @SerializedName("Address")
        public String Address;
        @SerializedName("Landmark")
        public String Landmark;
        @SerializedName("City")
        public String City;
        @SerializedName("Updated")
        public String Updated;
        @SerializedName("ZoneCode1")
        public String ZoneCode1;
        @SerializedName("AreaCode1")
        public String AreaCode1;
        @SerializedName("Address1")
        public String Address1;
        @SerializedName("Landmark1")
        public String Landmark1;
        @SerializedName("City1")
        public String City1;
        @SerializedName("email")
        public String email;
        @SerializedName("dob")
        public String dob;
        @SerializedName("DesigContact")
        public String DesigContact;
        @SerializedName("DesigAdmin")
        public String DesigAdmin;
        @SerializedName("DesigCEO")
        public String DesigCEO;
        @SerializedName("EmailAdmin")
        public String EmailAdmin;
        @SerializedName("EmailCEO")
        public String EmailCEO;
        @SerializedName("Detail")
        public String Detail;
        @SerializedName("Fax")
        public String Fax;
        @SerializedName("PAN")
        public String PAN;
        @SerializedName("VAT")
        public String VAT;
        @SerializedName("ServiceTax")
        public String ServiceTax;
        @SerializedName("adminname")
        public String adminname;
        @SerializedName("ceoname")
        public String ceoname;
        @SerializedName("StateCode")
        public String StateCode;
        @SerializedName("StateCode1")
        public String StateCode1;
        @SerializedName("pinno")
        public String pinno;
        @SerializedName("pinno1")
        public String pinno1;
        @SerializedName("SiteAdderssView")
        public String SiteAdderssView;
        @SerializedName("SitePinCode")
        public String SitePinCode;
        @SerializedName("SiteMobile2")
        public String SiteMobile2;
        @SerializedName("SiteMobile1")
        public String SiteMobile1;
        @SerializedName("SiteZone")
        public String SiteZone;
        @SerializedName("SiteLandMark")
        public String SiteLandMark;
        @SerializedName("SiteCity")
        public String SiteCity;
        @SerializedName("SiteAddress")
        public String SiteAddress;
        @SerializedName("SiteArea")
        public String SiteArea;
        @SerializedName("SiteState")
        public String SiteState;
        @SerializedName("OrganizationId")
        public String OrganizationId;
        @SerializedName("CustomerType")
        public String CustomerType;
        @SerializedName("GSTNumber")
        public String GSTNumber;
        @SerializedName("Phone")
        public String Phone;
        @SerializedName("State")
        public String State;
        @SerializedName("State1")
        public String State1;
        @SerializedName("area")
        public String area;
        @SerializedName("zone")
        public String zone;
        @SerializedName("area1")
        public String area1;
        @SerializedName("zone1")
        public String zone1;
        @SerializedName("BranchId")
        public String BranchId;
    }

    public static class MachineDetails {
        @SerializedName("MachineId")
        public String MachineId;
        @SerializedName("CustomerId")
        public String CustomerId;
        @SerializedName("DealerName")
        public String DealerName;
        @SerializedName("Location")
        public String Location;
        @SerializedName("Phone")
        public String Phone;
        @SerializedName("EmailId")
        public String EmailId;
        @SerializedName("MachineType")
        public String MachineType;
        @SerializedName("InstallationDate")
        public String InstallationDate;
        @SerializedName("WarrantyStart")
        public String WarrantyStart;
        @SerializedName("WarrantyEnd")
        public String WarrantyEnd;
        @SerializedName("Updated")
        public String Updated;
        @SerializedName("BrandName")
        public String BrandName;
        @SerializedName("MacLocation")
        public String MacLocation;
        @SerializedName("MacNumber")
        public String MacNumber;
        @SerializedName("WtyCard")
        public String WtyCard;
        @SerializedName("InstReport")
        public String InstReport;
        @SerializedName("ModelName")
        public String ModelName;
        @SerializedName("SerialNum")
        public String SerialNum;
        @SerializedName("CompressorValidity")
        public String CompressorValidity;
        @SerializedName("Remarks")
        public String Remarks;
        @SerializedName("machinecost")
        public String machinecost;
        @SerializedName("RentRate")
        public String RentRate;
        @SerializedName("AvailableForRent")
        public String AvailableForRent;
        @SerializedName("tonne")
        public String tonne;
        @SerializedName("outdoorserial")
        public String outdoorserial;
        @SerializedName("indoorserial")
        public String indoorserial;
        @SerializedName("MacDescription")
        public String MacDescription;
    }
}
