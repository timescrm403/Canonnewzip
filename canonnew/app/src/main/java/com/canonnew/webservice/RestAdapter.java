package com.canonnew.webservice;

import java.util.concurrent.TimeUnit;

import okhttp3.OkHttpClient;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;


public class RestAdapter {

    private static RestAdapter restAdapter;
    private Retrofit retrofit,retrofit1;
    private Retrofit retrofitSMS;

    OkHttpClient okHttpClient = new OkHttpClient().newBuilder()
            .connectTimeout(60, TimeUnit.SECONDS)
            .readTimeout(60, TimeUnit.SECONDS)
            .writeTimeout(60, TimeUnit.SECONDS)
            .build();

    public static RestAdapter getInstance(){
        if (restAdapter == null) {
            restAdapter = new RestAdapter();
        }
        return restAdapter;
    }

    private RestAdapter() {

    }

    public Retrofit getRetrofit(){
        if (retrofit == null) {
            retrofit = new Retrofit.Builder()
                    .baseUrl(API.BASE_URL1)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create()).
                   // .addConverterFactory(ScalarsConverterFactory.create()).
                    build();
        }
        return retrofit;
    }

    public Retrofit getRetrofit1(){
        if (retrofit1 == null) {
            retrofit1 = new Retrofit.Builder().baseUrl(API.BASE_URL1).
                    client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create()).
                     build();
        }
        return retrofit1;
    }

    public Retrofit getRetrofitSms(){
        if (retrofitSMS == null) {
            retrofitSMS = new Retrofit.Builder().baseUrl(API.SMS_URL).
                    addConverterFactory(GsonConverterFactory.create()).
                    build();
        }
        return retrofitSMS;
    }

}
