package com.canonnew.webservice;

import com.canonnew.Map.ViewModel;
import com.canonnew.New.MasterModel;
import com.canonnew.model.Admin;
import com.canonnew.model.AdminCompletedJobData;
import com.canonnew.model.AdminJobData;
import com.canonnew.model.AdminSalesInfo;
import com.canonnew.model.Amount;
import com.canonnew.model.AppointmentDetails;
import com.canonnew.model.CallLater;
import com.canonnew.model.CustomerData;
import com.canonnew.model.EnquiryDataList;
import com.canonnew.model.EstimationList;
import com.canonnew.model.Expense;
import com.canonnew.model.ExpensesListTech;
import com.canonnew.model.GetAdminLocations;
import com.canonnew.model.GetTechniciansLocation;
import com.canonnew.model.HardwareList;
import com.canonnew.model.HelpRequestList;
import com.canonnew.model.JobData;
import com.canonnew.model.JobInfoData;
import com.canonnew.model.JobList;
import com.canonnew.model.JobListTech;
import com.canonnew.model.MachineList;
import com.canonnew.model.MaterialDataList;
import com.canonnew.model.NoOfMachines;
import com.canonnew.model.NotInterest;
import com.canonnew.model.NotInterest1;
import com.canonnew.model.ProductResponse;
import com.canonnew.model.QuotationDetails;
import com.canonnew.model.SalesEmployeList;
import com.canonnew.model.Service;
import com.canonnew.model.TaxList;
import com.canonnew.model.TechSalesEstimateModel;
import com.canonnew.model.TechnicianList;

import java.util.ArrayList;
import java.util.HashMap;

import okhttp3.MultipartBody;
import okhttp3.RequestBody;
import okhttp3.ResponseBody;
import retrofit2.Call;
import retrofit2.http.Field;
import retrofit2.http.FormUrlEncoded;
import retrofit2.http.GET;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;
import retrofit2.http.QueryMap;



public interface API {

     //  String BASE_URL = "https://canon.timescrm.com/";
     //  String BASE_URL1 = "https://citypowertest.timescrm.com/";
     //  String BASE_URL = "https://timescrm.com/mass/";
         String SMS_URL = "http://sms.abbinfotech.com/";
         String BASE_URL1 = "https://timescrm.com/CorporateBusinessSolution/";

    //MethodName=InsertCustomer&CustomerName=Mahendran%20K&Email=mahecs26@gmail.com&MobileNo1=7397129211
    //Call<ResponseBody> registerClient(@Query("MethodName") String methodName, @Query("serialnum") String customerName, @Query("MobileNo1") String mobileNo);
    @GET("Services.aspx")
    Call<NoOfMachines> registerClient(@Query("MethodName") String methodName, @Query("CustomerName") String customerName, @Query("MobileNo1") String mobileNo);

    //http://demo.timescrm.com/Services.aspx?MethodName=ValidateTechnician&Username=Mahendran&Password=7904701353
    @GET("Services.aspx")
    Call<ResponseBody> validateTechnician(@Query("MethodName") String methodName, @Query("Username") String userName, @Query("Password") String password);

    @GET("Services.aspx")
    Call<ResponseBody> validateTechnicianonly(@Query("MethodName") String methodName, @Query("Username") String userName, @Query("Password") String password);


    @GET("Services.aspx")
    Call<ResponseBody> registerTechnician(@Query("MethodName") String methodName, @Query("Mobile") String mobileNo);

    @GET("Services.aspx")
    Call<ResponseBody> sendMessge(@Query("MethodName") String methodName, @Query("PhoneNumber") String mobileNo,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<MachineList> getMachines(@Query("MethodName") String methodName, @Query("CustomerId") String customerId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<JobListTech> getTechnicianJobs(@Query("MethodName") String methodName, @Query("Id") String id,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<AdminJobData> getAllJobs(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<AdminSalesInfo> getAllOpenAppointments(@Query("MethodName") String methodName,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<TechSalesEstimateModel> getTechAllocateAppointments1(@Query("MethodName") String methodName, @Query("Empid") String empid,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<AdminSalesInfo> getTechInprogAppointments(@Query("MethodName") String methodName,@Query("Empid") String empid,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<AdminSalesInfo> getTechAllocateAppointments(@Query("MethodName") String methodName,@Query("Empid") String empid,@Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<AdminSalesInfo> getTechCompleteAppointments(@Query("MethodName") String methodName,@Query("Empid") String empid,@Query("loginid") String loginid);

    @GET("sendurlcomma.aspx")
    Call<ResponseBody> getSms(@Query("user") String user,
                              @Query("pwd") String pwd, @Query("senderid") String senderid
                              ,@Query("mobileno") String mobileno,
                              @Query("msgtext") String msgtext);

    @GET("Services.aspx?MethodName=GetParts")
    Call<JobData> getJobData(@Query("loginid") String loginid);



    @GET("Services.aspx?")
    Call<ResponseBody> createJob(@Query("MethodName") String methodName, @Query("CustomerId") String customerId, @Query("MachineId") String machineId,
                                 @Query("ContractId") String contractId, @Query("ContractText") String contractText, @Query("JobType") String jobType, @Query("JobDate") String jobDate,
                                 @Query("CommittedDate") String comittedDate, @Query("MainComplaint") String mainComplaint, @Query("PartComplanit") String partComplaint, @Query("Priority") String priority,
                                 @Query("CustomJobId") String customJobId, @Query("ReceivedBy") String receivedBy, @Query("Manager") String manager,
                                 @Query("Techniciant") String technician, @Query("Helper") String helper, @Query("ComplaintDetails") String complaintDetails);


    @GET("Services.aspx?")
    Call<ResponseBody> createJob(@Query("MethodName") String methodName, @Query("CustomerId") String customerId, @Query("MachineId") String machineId, @Query("MainComplaint") String mainComplaint,
                                 @Query("ComplaintDetails") String complaintDetails, @Query("JobType") String jobType, @Query("JobDate") String jobDate, @Query("demanddate") String demandDate,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<JobList> getJobs(@Query("MethodName") String methodName, @Query("MachineId") String mechineId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> updateJosInfo(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Status") int status);


    //http://demo.timescrm.com/Services.aspx?MethodName=UpdateJobStatus&JobId=1001011900001&Status=1&ReportNumber=HFG345&
    //VisitDate=01/20/2018&CustomerFeedBack=Good Service&TechFeedback=Good Client&CompleteDate=01/20/2018&Reason=OK

    @GET("Services.aspx")
    Call<ResponseBody> updateJosDetails(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Status") int status,
                                        @Query("ReportNumber") String reportNumber, @Query("VisitDate") String visitDate, @Query("CustomerFeedBack") String custFeedback,
                                        @Query("TechFeedback") String techFeedback, @Query("CompleteDate") String completeDate, @Query("Reason") String reson,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<ProductResponse> getProductResponse(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    //CustomerId=10080120180002&PONo=35345345&InvoiceType=SGST%20/%20CGST&DeliveryAddress=sdfsdfsd&PaymentTerms=sdfsdfsdf&JobId=1020012018053

    @GET("Services.aspx")
    Call<ResponseBody> insertInvoice(@Query("MethodName") String methodName, @Query("Data") String data, @Query("PONo") String PONo,
                                     @Query("InvoiceType") String InvoiceType, @Query("DeliveryAddress") String DeliveryAddress,
                                     @Query("PaymentTerms") String PaymentTerms, @Query("JobId") String JobId,@Query("loginid") String loginid);

     //Services.aspx?MethodName=FillJobInfo&JobId=1020012018003

    /*@GET("Services.aspx")
    Call<IndividualJobDetails> getJobDetails(@Query("MethodName") String methodName, @Query("JobId") String JobId);*/

    @GET("Services.aspx")
    Call<JobInfoData> getJobInfo(@Query("MethodName") String methodName, @Query("JobId") String JobId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<TechnicianList> getTechnicianList(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> allocateJobToTechnician(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Empid") String TechId,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<AdminCompletedJobData> getCompletedJobs(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> closeJob(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Status") String Status,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> closeJob1(@Query("MethodName") String methodName, @Query("AppId") String AppId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<MasterModel> getCustomers(@Query("MethodName") String methodName, @Query("loginid") String loginid);
    @GET("Services.aspx")
    Call<HardwareList> getMaterials(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<HardwareList> getMaterialswithempid(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("Empid") String empid);
    @GET("Services.aspx")
    Call<Service> getService(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> updateFieldReport(@Query("MethodName") String methodName,
                                         @Query("Jobid") String JobId, @Query("OperatingHours") String OperatingHours,
                                         @Query("TypeofService") String service,
                                         @Query("Description") String description, @Query("Observation") String observation,
                                         @Query("ActionTaken") String action, @Query("Jobstatus") String jobstatus,
                                         @Query("TechFeed") String TechFeed, @Query("ClientFeed") String ClientFeed,
                                         @QueryMap HashMap<String, String> h);

    @GET("Services.aspx")
    Call<ResponseBody> verifyOTP(@Query("MethodName") String methodName, @Query("Jobid") String jobId,@Query("OTP") String otp,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<HelpRequestList> getrequestList(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> resendOTP(@Query("MethodName") String methodName, @Query("Jobid") String jobId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> getSerialModel(@Query("MethodName") String methodName, @Query("jobid") String jobId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> getJobDetails(@Query("MethodName") String methodName, @Query("jobid") String JobId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ViewModel> getJobDetails1(@Query("MethodName") String methodName, @Query("AppId") String appid,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<ResponseBody> RequestOTP(@Query("MethodName") String methodName, @Query("JobId") String jobid, @Query("MobileNumber") String mobile,@Query("Name") String name,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> closeRequest(@Query("MethodName") String methodName, @Query("Id") String Id,@Query("loginid") String loginid);

    /*http://citypowerpoint.timescrm.com/Services.aspx?MethodName=UpdateGEOLocation&techid=10107&lat=13.072870&lan=80.221311*/

    @GET("Services.aspx")
    Call<ResponseBody> updateLocation(@Query("MethodName") String methodName, @Query("techid") String techid, @Query("status") String status, @Query("time") String time,@Query("lat") String lat,@Query("lan") String lan,@Query("Address") String address,@Query("loginid") String loginid);


    @Multipart
    @POST("Services.aspx?MethodName=JobStatusTrackPost")
    Call<ResponseBody> uploadFile(@Part MultipartBody.Part[] file, @Part("Jobid") RequestBody user,
                                  @Part("TypeofService") RequestBody mobile, @Part("Description") RequestBody tyname, @Part("Observation") RequestBody location, @Part("ActionTaken") RequestBody src, @Part("Jobstatus") RequestBody quali, @Part("TechFeed") RequestBody desig, @Part("ClientFeed") RequestBody job,
                                  @Part("lat") RequestBody latitude, @Part("lan") RequestBody longitude,
                                 @Part("Amount") RequestBody Amount,@Part("billist") ArrayList<String> selectedItems1,@Part("needtochangelist") ArrayList<String> needtochangelist,@Part("changedlist") ArrayList<String> changedlist,
                                  @Part("Billno") RequestBody Billno,@Part("Paidamount") RequestBody Paidamount,@Part("Pdescription") RequestBody Pdescription,@Part("Paymentmode") RequestBody strPaymentMode,
                                  @Part("Paystatus") RequestBody Paystatus,@Part("Chequeno") RequestBody Chequeno,@Part("Chequedate") RequestBody strChequeDate,@Part("TimeIn") RequestBody ttin,@Part("TimeOut") RequestBody ttout,@Part("TotalTime") RequestBody tttot,@Part("Black A3") RequestBody cr1,@Part("Black A4") RequestBody cr2,
                                  @Part("Colour A3") RequestBody cr3,@Part("Colour A4") RequestBody cr4,@Part("Clear") RequestBody cr5,@Part("Total") RequestBody cr6,@Part("Fault") RequestBody mcm1,@Part("Location") RequestBody mcm2,@Part("Cause") RequestBody mcm3,@Part("Remedy") RequestBody mcm4,@Part("Action Taken") RequestBody act,@Part("Receipt") RequestBody mc,@Part("MachineStatus") RequestBody machine111,@Part("Bankname") RequestBody bankbranch,@Part("Branch") RequestBody branch,@Part("ReferenceNo") RequestBody referenceno,@Part("loginid") RequestBody loginid);

    /* @Multipart
    @POST("Services.aspx?MethodName=JobStatusTrackPost")
    Call<ResponseBody> uploadFile(@Part MultipartBody.Part file,@Part MultipartBody.Part file1,@Part MultipartBody.Part file2, @Part("Jobid") RequestBody user, @Part("OperatingHours") RequestBody pname, @Part("TypeofService") RequestBody mobile, @Part("Description") RequestBody tyname, @Part("Observation") RequestBody location, @Part("ActionTaken") RequestBody src, @Part("Jobstatus") RequestBody quali, @Part("TechFeed") RequestBody desig, @Part("ClientFeed") RequestBody job,@Part("lat") RequestBody latitude,@Part("lan") RequestBody longitude);
@Part("needtochangelist") ArrayList<String> needtochangelist,@Part("changedlist") ArrayList<String> changedlist
    @Part("recspace") RequestBody recspace, @Part("dryclean") RequestBody dryclean, @Part("floorno") RequestBody floorno, @Part("accesible") RequestBody accesible,
    @Part("ventilation") RequestBody ventilation, @Part("imr") RequestBody imr, @Part("ic") RequestBody ic, @Part("omr") RequestBody omr,
    @Part("ocr") RequestBody ocr, @Part("interlinkmr") RequestBody interlinkmr, @Part("racks") RequestBody racks, @Part("aircondition") RequestBody aircondition,
    @Part("es") RequestBody es, @Part("pr") RequestBody pr, @Part("gavailable") RequestBody gavailable, @Part("others") RequestBody others,
    @Part("mobservation") RequestBody mobservation, @Part("maction") RequestBody maction,
    @Part("inln") RequestBody inln, @Part("inlr") RequestBody inlr, @Part("inly") RequestBody inly, @Part("inlb") RequestBody inlb, @Part("inhz") RequestBody inhz, @Part("inen") RequestBody inen,
    @Part("opln") RequestBody opln, @Part("oplr") RequestBody oplr, @Part("oply") RequestBody oply, @Part("oplb") RequestBody oplb, @Part("ophz") RequestBody ophz, @Part("open") RequestBody open,
    @Part("lnkvolt") RequestBody lnkvolt, @Part("busvolt") RequestBody busvolt, @Part("loadtype") RequestBody loadtype, */
    @GET("Services.aspx")
    Call<GetTechniciansLocation> getTechnicianLocations(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @FormUrlEncoded
    @POST("Services.aspx?MethodName=JobStatusTrackPostReopen")
    Call<ResponseBody> ReopenJobs(@Field("jobid") String jobid, @Field("estimatedlist") ArrayList<String> estimlist, @Field("estimatedtotal") String etotal,
                                  @Field("subject") String subject,@Field("s1") String s1,@Field("s2") String s2,
                                  @Field("s3") String s3,@Field("s4") String s4,@Field("s5") String s5,
                                  @Field("s6") String s6,@Field("s7") String s7,@Field("s8") String s8,@Field("loginid") String loginid,@Field("TechFeed") String desig, @Field("ClientFeed") String job);

    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetLedgers*/
    @GET("Services.aspx")
    Call<Expense> getLedger(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=UpdateLedgers&TransactionDate=03/06/2019&TransactionType=Debitor&Amount=100&LedgerId=1&UnderLedgerId=2&Description=Food&TechId=10109*/
    @GET("Services.aspx")
    Call<ResponseBody> getUpdateLedger(@Query("MethodName") String methodName,@Query("TransactionDate") String TransactionDate,@Query("TransactionType") String TransactionType,@Query("Amount") String Amount,@Query("LedgerId") String LedgerId,@Query("UnderLedgerId") String UnderLedgerId,@Query("Description") String Description,@Query("AdminId") String AdminId,@Query("TechId") String TechId,@Query("loginid") String loginid);


    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=UpdateLedgers&TransactionDate=03/06/2019&TransactionType=Debitor&Amount=100&LedgerId=1&UnderLedgerId=2&Description=Food&TechId=10109*/
    @GET("Services.aspx")
    Call<ResponseBody> getUpdateLedgerWithoutEmp(@Query("MethodName") String methodName,@Query("TransactionDate") String TransactionDate,@Query("TransactionType") String TransactionType,@Query("Amount") String Amount,@Query("LedgerId") String LedgerId,@Query("UnderLedgerId") String UnderLedgerId,@Query("Description") String Description,@Query("AdminId") String AdminId,@Query("loginid") String loginid);


    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetTechnicationList*/
    @GET("Services.aspx")
    Call<Admin> getAdminLocations(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetTechLoginHistoryR&empid=10105*/
     @GET("Services.aspx")
     Call<GetAdminLocations> getAdminIndividualLocations(@Query("MethodName") String methodName, @Query("empid") String empid,@Query("loginid") String loginid);


     /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetQuotationDetails&JobId=2009032019002*/

    @GET("Services.aspx")
    Call<EstimationList> getQuotations(@Query("MethodName") String methodName, @Query("JobId") String empid,@Query("loginid") String loginid);

    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetTaxInfo*/

    @GET("Services.aspx")
    Call<TaxList> getTaxInfo(@Query("MethodName") String methodName,@Query("loginid") String loginid);


    /*https://citypowertest.timescrm.com/services.aspx?MethodName=SendReport&JobId=2009032019002*/

    @GET("Services.aspx")
    Call<ResponseBody> getReport(@Query("MethodName") String methodName,@Query("JobId") String empid,@Query("loginid") String loginid);

    /*https://citypowertest.timescrm.com/services.aspx?MethodName=SendReport&Email=mahecs26@gmail.com&JobId=2009032019002*/

    @GET("Services.aspx")
    Call<ResponseBody> getReportEmail(@Query("MethodName") String methodName,@Query("Email") String Email,@Query("JobId") String empid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> getAttendanceStatus(@Query("MethodName") String methodName,@Query("TechId") String empid,@Query("loginid") String loginid);


    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetAdvanceExpensesList*/

    @GET("Services.aspx")
    Call<ExpensesListTech> getAdvanceExpenseList(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    /*https://citypowertest.timescrm.com/Services.aspx?MethodName=GetTechAdvanceAmount&TechId=1013*/

    @GET("Services.aspx")
    Call<Amount> getTechAdvanceAmount(@Query("MethodName") String methodName, @Query("TechId") String empid,@Query("loginid") String loginid);

    @FormUrlEncoded
    @POST("Services.aspx?MethodName=UpdateExpenses")
    Call<ResponseBody> updateTechExpense(@Field("ExpenseList") ArrayList<String> estimlist, @Field("TechId") String empid,@Field("TransactionDate") String transationdate,@Field("Details") String expdescription,@Field("jobid") String jobid,@Query("loginid") String loginid);

    @FormUrlEncoded
    @POST("Services.aspx?MethodName=JobStatusTrackAdminEstimate")
    Call<ResponseBody> AdminEstimateJob(@Field("adminId") String jobid,@Field("customerID") String customerId,@Field("machineID") String machineId, @Field("estimatedlist") ArrayList<String> estimlist, @Field("estimatedtotal") String etotal,
                                        @Field("subject") String subject,@Field("s1") String s1,@Field("s2") String s2,
                                        @Field("s3") String s3,@Field("s4") String s4,@Field("s5") String s5,
                                        @Field("s6") String s6,@Field("s7") String s7,@Field("s8") String s8,@Field("loginid") String loginid);


    @GET("Services.aspx")
    Call<EnquiryDataList> getEnquiryList(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<MaterialDataList> getMaterialList(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    /*https://timescrm.com/sales/Services.aspx?MethodName=CreateAppointment&EnquiryId=102&
    CustomerId=10061220180001&Description=testsets&EmpId=108&productlist=Battery,2,Sample,1*/

    @GET("Services.aspx")
    Call<ResponseBody> getAppointmentUpdate(@Query("MethodName") String methodName,@Query("EnquiryId") String EnquiryId,
    @Query("CustomerId") String CustomerId,@Query("commitDate") String commitDate,@Query("callDate") String callDate,
                                            @Query("productlist") ArrayList<String> productlis,@Query("loginid") String loginid);

    /*https://timescrm.com/sales/Services.aspx?MethodName=GetSalesEmployees*/

    @GET("Services.aspx")
    Call<SalesEmployeList> getSalesEmployees(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<ResponseBody> updateAppointment(@Query("MethodName") String methodName,@Query("AppointmentId") String AppointmentId,@Query("statusId") String statusId
    ,@Query("elist") ArrayList<String> productlis,@Query("total") String total,@Query("subject") String subject
    ,@Query("date") String date
    ,@Query("techFeedback") String techFeedback,@Query("cusFeedback") String cusFeedback,@Query("loginid") String loginid);




    @GET("Services.aspx")
    Call<AppointmentDetails> getSalesDetails(@Query("MethodName") String methodName, @Query("AppId") String empid,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<QuotationDetails> getSalesQuotationDetails(@Query("MethodName") String methodName, @Query("AppId") String empid,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<ResponseBody> ReallocateJobToTechnician(@Query("MethodName") String methodName, @Query("EmpId") String JobId, @Query("AppId") String TechId,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<CallLater> getCallLaterList(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<CallLater> techgetCallLaterList(@Query("MethodName") String methodName,@Query("Empid") String empid,@Query("loginid") String loginid);


    @GET("Services.aspx")
    Call<NotInterest> getNotInterestList(@Query("MethodName") String methodName,@Query("loginid") String loginid);

    @GET("Services.aspx")
    Call<NotInterest1> techgetNotInterestList(@Query("MethodName") String methodName, @Query("Empid") String empid,@Query("loginid") String loginid);

    @Multipart
    @POST("Services.aspx?MethodName=UpdateSignature")
    Call<ResponseBody> getUpdateSignature(@Part("JobId") RequestBody user,@Part("Name") RequestBody Name,@Part("mobile") RequestBody mobile,@Part MultipartBody.Part file,@Part MultipartBody.Part file1,@Part("loginid") RequestBody loginid);

    @GET("Services.aspx")
    Call<ResponseBody> updateLocation(@Query("MethodName") String methodName, @Query("techid") String techid,@Query("lat") String lat,@Query("lan") String lan,@Query("status") String geolocation,@Query("Address") String address,@Query("loginid") String loginid);




    /*For Admin with TECH ID:
,@Part("JobId") RequestBody user1,@Part("Name") RequestBody Name1
     https://citypowertest.timescrm.com/Services.aspx?MethodName=UpdateLedgers&TransactionDate=03-Apr-2019&TransactionType=Creditor&Amount=22722&LedgerId=1&UnderLedgerId=2&Description=&AdminId=103&TechId=1013

     For Admin without TECH ID:

      https://citypowertest.timescrm.com/Services.aspx?MethodName=UpdateLedgers&TransactionDate=03-Apr-2019&TransactionType=Creditor&Amount=22722&LedgerId=1&UnderLedgerId=2&Description=&AdminId=103*/



    /*Sample URL:

     https://citypowertest.timescrm.com/Services.aspx?MethodName=UpdateExpenses&ExpenseList=1,50,2,100,3,75&TechId=1013*/


    /*Tech Update Expenses:

   Methodname: UpdateExpenses

   Params: ExpenseList(array), TechId*/

    //Branchapi
    @GET("Services.aspx")
    Call<ResponseBody> updateLocationbranch(@Query("MethodName") String methodName, @Query("techid") String techid,@Query("lat") String lat,@Query("lan") String lan,@Query("status") String geolocation,@Query("Address") String address,@Query("loginid") String loginid,@Query("branchid") String branchid);


    @GET("Services.aspx")
    Call<CallLater> getCallLaterbranchList(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<SalesEmployeList> getSalesbranchEmployees(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> ReallocateJobTobranchTechnician(@Query("MethodName") String methodName, @Query("EmpId") String JobId, @Query("AppId") String TechId,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<NotInterest> getNotInterestbranchList(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<AdminSalesInfo> getAllbranchOpenAppointments(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<SalesEmployeList> getbranchSalesEmployees(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> allocatebranchJobToTechnician(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Empid") String TechId,@Query("loginid") String loginid,@Query("branchid") String branchid);
    @GET("Services.aspx")

    Call<AppointmentDetails> getSalesbranchDetails(@Query("MethodName") String methodName, @Query("AppId") String empid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<QuotationDetails> getSalesbranchQuotationDetails(@Query("MethodName") String methodName, @Query("AppId") String empid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> closeJobbranch(@Query("MethodName") String methodName, @Query("AppId") String AppId,@Query("loginid") String loginid,@Query("branchid") String branchid);


    @GET("Services.aspx")
    Call<ViewModel> getJobDetailsbranch(@Query("MethodName") String methodName, @Query("AppId") String appid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<Expense> getLedgerbranch(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<Admin> getAdminLocationsbranch(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> getUpdateLedgerbranchWithoutEmp(@Query("MethodName") String methodName,@Query("TransactionDate") String TransactionDate,@Query("TransactionType") String TransactionType,@Query("Amount") String Amount,@Query("LedgerId") String LedgerId,@Query("UnderLedgerId") String UnderLedgerId,@Query("Description") String Description,@Query("AdminId") String AdminId,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> getUpdatebranchLedger(@Query("MethodName") String methodName,@Query("TransactionDate") String TransactionDate,@Query("TransactionType") String TransactionType,@Query("Amount") String Amount,@Query("LedgerId") String LedgerId,@Query("UnderLedgerId") String UnderLedgerId,@Query("Description") String Description,@Query("AdminId") String AdminId,@Query("TechId") String TechId,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<GetAdminLocations> getbranchAdminIndividualLocations(@Query("MethodName") String methodName, @Query("empid") String empid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx?MethodName=GetParts")
    Call<JobData> getbranchJobData(@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<CustomerData> getbranchCustomers(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<MachineList> getbranchMachines(@Query("MethodName") String methodName, @Query("CustomerId") String customerId,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<TaxList> getbranchTaxInfo(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @FormUrlEncoded
    @POST("Services.aspx?MethodName=JobStatusTrackAdminEstimate")
    Call<ResponseBody> AdminbranchEstimateJob(@Field("adminId") String jobid,@Field("customerID") String customerId,@Field("machineID") String machineId, @Field("estimatedlist") ArrayList<String> estimlist, @Field("estimatedtotal") String etotal,
                                        @Field("subject") String subject,@Field("s1") String s1,@Field("s2") String s2,
                                        @Field("s3") String s3,@Field("s4") String s4,@Field("s5") String s5,
                                        @Field("s6") String s6,@Field("s7") String s7,@Field("s8") String s8,@Field("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<EnquiryDataList> getbranchEnquiryList(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<MaterialDataList> getbranchMaterialList(@Query("MethodName") String methodName,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> getbranchAppointmentUpdate(@Query("MethodName") String methodName,@Query("EnquiryId") String EnquiryId,
                                            @Query("CustomerId") String CustomerId,@Query("commitDate") String commitDate,@Query("callDate") String callDate,
                                            @Query("productlist") ArrayList<String> productlis,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx?")
    Call<ResponseBody> createbranchJob(@Query("MethodName") String methodName, @Query("CustomerId") String customerId, @Query("MachineId") String machineId, @Query("MainComplaint") String mainComplaint,
                                 @Query("ComplaintDetails") String complaintDetails, @Query("JobType") String jobType, @Query("JobDate") String jobDate, @Query("demanddate") String demandDate,@Query("loginid") String loginid,@Query("jobbranchid") String jobbranchid,@Query("branchid") String branchid);


    @GET("Services.aspx?")
    Call<ResponseBody> createclientbranchJob(@Query("MethodName") String methodName, @Query("CustomerId") String customerId, @Query("MachineId") String machineId, @Query("MainComplaint") String mainComplaint,
                                 @Query("ComplaintDetails") String complaintDetails, @Query("JobType") String jobType, @Query("JobDate") String jobDate, @Query("demanddate") String demandDate,@Query("loginid") String loginid,@Query("branchid") String branchid,@Query("jobbranchid") String jobbranchid);


    @GET("Services.aspx")
    Call<HelpRequestList> getrequestbranchList(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> closebranchRequest(@Query("MethodName") String methodName, @Query("Id") String Id,@Query("loginid") String loginid,@Query("branchid") String branchid);


    @GET("Services.aspx")
    Call<AdminJobData> getAllbranchJobs(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid,@Query("branchid") String branchid);


    @GET("Services.aspx")
    Call<ResponseBody> getJobbranchDetails(@Query("MethodName") String methodName, @Query("jobid") String JobId,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<TechnicianList> getTechnicianbranchList(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> allocateJobTobranchTechnician(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Empid") String TechId,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<EstimationList> getbranchQuotations(@Query("MethodName") String methodName, @Query("JobId") String empid,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<AdminCompletedJobData> getCompletedbranchJobs(@Query("MethodName") String methodName,@Query("empid") String id,@Query("loginid") String loginid,@Query("branchid") String branchid);

    @GET("Services.aspx")
    Call<ResponseBody> closebranchJob(@Query("MethodName") String methodName, @Query("JobId") String JobId, @Query("Status") String Status,@Query("loginid") String loginid,@Query("branchid") String branchid);



}
