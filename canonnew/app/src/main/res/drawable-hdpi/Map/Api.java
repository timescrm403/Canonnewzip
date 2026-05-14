package com.maduraiairsystems.Map;


import retrofit2.Call;
import retrofit2.http.GET;
import retrofit2.http.Query;

public interface Api {

    @GET("Services.aspx")
    Call<com.maduraiairsystems.Map.ShowModel> registerClient(@Query("MethodName") String methodName, @Query("empid") String customerName);

    @GET("Services.aspx")
    Call<com.maduraiairsystems.Map.ShowModel> doLogin(@Query("MethodName") String methodName, @Query("latlan") String customerName, @Query("empid") String Empid, @Query("Time") String time, @Query("address") String address);

}
