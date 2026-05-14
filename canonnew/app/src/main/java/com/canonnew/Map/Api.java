package com.canonnew.Map;


import com.canonnew.model.AreaModel;
import com.canonnew.model.BranchModel;
import com.canonnew.model.BrandNameModel;
import com.canonnew.model.ContractSchemeModel;
import com.canonnew.model.ContractTypeModel;
import com.canonnew.model.EnquiryDataList;
import com.canonnew.model.ExpenseCheck;
import com.canonnew.model.GetModel;
import com.canonnew.model.HardwareList;
import com.canonnew.model.JobTypeModel;
import com.canonnew.model.Jobstatuscheck;
import com.canonnew.model.MachineTypeModel;
import com.canonnew.model.SalesDashModel;
import com.canonnew.model.ServiceDashboardModel;
import com.canonnew.model.StartTimeModel;
import com.canonnew.model.StateModel;
import com.canonnew.model.TecModel;
import com.canonnew.model.TrackingModel;
import com.canonnew.model.ZoneModel;

import java.util.ArrayList;

import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface Api {

    @GET("Services.aspx")
    Call<ShowModel> registerClient(@Query("MethodName") String methodName, @Query("empid") String customerName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ShowModel> hello(@Query("MethodName") String methodName, @Query("latlan") String customerName, @Query("empid") String Empid, @Query("time") String time, @Query("address") String address,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<Jobstatuscheck> check1(@Query("MethodName") String methodName, @Query("MachineId") String machineid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<Salesmodel> getTechnicianList(@Query("MethodName") String methodName,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<SalesDashboardModel> Salesdash1(@Query("MethodName") String methodName,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<TecModel> TechnicianList1(@Query("MethodName") String methodName,@Query("loginid") String loginid);
//servicedashboard
    @GET("Services.aspx")
    Call<ServiceDashboardModel> dashboard(@Query("MethodName") String methodName,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<EnquiryDataList> getEnquiryList(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<HardwareList> getMaterials(@Query("MethodName") String methodName,@Query("loginid") String loginid);
    //area
    @GET("Services.aspx")
    Call<AreaModel> getArea(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<StateModel> getState(@Query("MethodName") String methodName,@Query("loginid") String loginid);



    @GET("Services.aspx")
    Call<ResponseBody> appointment(@Query("MethodName") String methodName, @Query("CustomerName") String name,@Query("contactperson") String contactperson, @Query("MobileNo") String mobile, @Query("EmailId") String mail, @Query("Address") String address, @Query("AreaCode") String area, @Query("StateCode") String state, @Query("City") String city, @Query("Appoinment") String Appoinment, @Query("EnquiryId") String EnquiryId,
                                   @Query("CustomerId") String CustomerId, @Query("commitDate") String commitDate,@Query("CallDate") String callDate,@Query("commitTime") String committime,
                                   @Query("productlist") ArrayList<String> productlis,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<TrackingModel> gettracking(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ExpenseCheck> check(@Query("MethodName") String methodName, @Query("empid") String empid, @Query("JobId") String jobid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> start1(@Query("MethodName") String methodName, @Query("empid") String customerName,@Query("ReadingStart") String reading,@Query("JobId") String jobid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> update1(@Query("MethodName") String methodName, @Query("empid") String customerName,@Query("ReadingEnd") String reading,@Query("JobId") String jobid,@Query("Rate") String rate,@Query("Amount") String amount,@Query("Kilometer") String kilometer,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<StartTimeModel> time(@Query("MethodName") String methodName, @Query("empid") String empid, @Query("JobId") String jobid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ExpenseCheck> check11(@Query("MethodName") String methodName, @Query("empid") String empid, @Query("AppId") String jobid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> start11(@Query("MethodName") String methodName, @Query("empid") String customerName,@Query("ReadingStart") String reading,@Query("AppId") String jobid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> update11(@Query("MethodName") String methodName, @Query("empid") String customerName,@Query("ReadingEnd") String reading,@Query("AppId") String jobid,@Query("Rate") String rate,@Query("Amount") String amount,@Query("Kilometer") String kilometer,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<StartTimeModel> time1(@Query("MethodName") String methodName, @Query("empid") String empid, @Query("AppId") String jobid,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<ZoneModel> getzones(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> addcustomers(@Query("MethodName") String methodName,@Query("CustomerName") String customername,@Query("AreaCode") String areacode,@Query("StateCode") String statecode,@Query("MobileNo") String mobileno,@Query("Address") String address,@Query("EmailId") String emailid,@Query("City") String city,@Query("MachineType") String machinetype,@Query("BrandName") String brandname,@Query("ModelName") String modelname,@Query("SerialNum") String serialnumbers,@Query("Jobtype") String jobtype,@Query("Locationtype") String locationtype,@Query("Complaint") String complaint,@Query("Date") String date,@Query("Description") String description,@Query("initialreading") String reading
            ,@Query("ContractDate") String ContractDate,@Query("StartDate") String StartDate,@Query("EndDate") String EndDate,@Query("ConTypeId") String ConTypeId,@Query("ConSchemeId") String ConSchemeId,@Query("ServiceCount") String ServiceCount,
                                    @Query("ServiceEntry") String ServiceEntry,@Query("Detail") String Detail,@Query("loginid") String loginid);




    @GET("Services.aspx")
    Call<ContractTypeModel> getcontracttype(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<GetModel> model(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ContractSchemeModel> getscheme(@Query("MethodName") String methodName,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<BrandNameModel> brandname(@Query("MethodName") String methodName,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<MachineTypeModel> machinetype(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<JobTypeModel> getJob(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<SalesDashModel> salesdash11(@Query("MethodName") String methodName, @Query("empid") String empid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> updatestate(@Query("MethodName") String methodName,@Query("State") String State,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<ResponseBody> addarea(@Query("MethodName") String methodName, @Query("Area") String area, @Query("ZoneCode") String zone,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<BranchModel> getbranch(@Query("MethodName") String methodName);

    @GET("Services.aspx")
    Call<HardwareList> materialstock(@Query("MethodName") String methodName,@Query("Empid") String empid);


    //branchapi

    @GET("Services.aspx")
    Call<Salesmodel> getTechnicianbranchList(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<SalesDashboardModel> Salesdashbranch1(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<SalesDashboardModel> Salesdashbranchadmin(@Query("MethodName") String methodName,@Query("empid") String empid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<TecModel> TechnicianbranchList(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ServiceDashboardModel> branchdashboard(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<SalesDashModel> salesdashbranch(@Query("MethodName") String methodName, @Query("empid") String empid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<GetModel> branchmodel(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<AreaModel> getbranchArea(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<StateModel> getbranchState(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<BrandNameModel> branchbrandname(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<MachineTypeModel> branchmachinetype(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<JobTypeModel> getbranchJob(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ContractTypeModel> getbranchcontracttype(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ContractSchemeModel> getbranchscheme(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);


    @GET("Services.aspx")
    Call<ResponseBody> branchaddcustomers(@Query("MethodName") String methodName,@Query("CustomerName") String customername,@Query("AreaCode") String areacode,@Query("StateCode") String statecode,@Query("MobileNo") String mobileno,@Query("Address") String address,@Query("EmailId") String emailid,@Query("City") String city,@Query("MachineType") String machinetype,@Query("BrandName") String brandname,@Query("ModelName") String modelname,@Query("SerialNum") String serialnumbers,@Query("Jobtype") String jobtype,@Query("Locationtype") String locationtype,@Query("Complaint") String complaint,@Query("Date") String date,@Query("Description") String description,@Query("initialreading") String reading
            ,@Query("ContractDate") String ContractDate,@Query("StartDate") String StartDate,@Query("EndDate") String EndDate,@Query("ConTypeId") String ConTypeId,@Query("ConSchemeId") String ConSchemeId,@Query("ServiceCount") String ServiceCount,
                                    @Query("ServiceEntry") String ServiceEntry,@Query("Detail") String Detail,@Query("loginid") String loginid,@Query("branchid") String branchid);


    @GET("Services.aspx")
    Call<Jobstatuscheck> checkbranch(@Query("MethodName") String methodName, @Query("MachineId") String machineid,@Query("loginid") String loginid,@Query("branchid") String branchid);


}
