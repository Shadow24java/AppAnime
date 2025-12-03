package com.joange.cineapp.service;

import android.util.Log;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;
import com.joange.cineapp.api.AnimeApiService;
import java.util.concurrent.TimeUnit;

public class ApiClient {
    
    private static final String TAG = "ApiClient";
    
   
    private static final String BASE_URL = "http://10.0.2.2:8090/api/";
    
    private static Retrofit retrofit = null;
    
    public static Retrofit getRetrofit() {
        if (retrofit == null) {
           
            HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
            loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
            
            
            OkHttpClient okHttpClient = new OkHttpClient.Builder()
                    .addInterceptor(loggingInterceptor)
                    .connectTimeout(30, TimeUnit.SECONDS)
                    .readTimeout(30, TimeUnit.SECONDS)
                    .writeTimeout(30, TimeUnit.SECONDS)
                    .build();
            
            retrofit = new Retrofit.Builder()
                    .baseUrl(BASE_URL)
                    .client(okHttpClient)
                    .addConverterFactory(GsonConverterFactory.create())
                    .build();
            
            Log.d(TAG, "Retrofit inicializado con URL: " + BASE_URL);
        }
        return retrofit;
    }
    
    public static AnimeApiService getApiService() {
        return getRetrofit().create(AnimeApiService.class);
    }
    
  
    public static void setBaseUrl(String newBaseUrl) {
        HttpLoggingInterceptor loggingInterceptor = new HttpLoggingInterceptor();
        loggingInterceptor.setLevel(HttpLoggingInterceptor.Level.BODY);
        
        OkHttpClient okHttpClient = new OkHttpClient.Builder()
                .addInterceptor(loggingInterceptor)
                .connectTimeout(30, TimeUnit.SECONDS)
                .readTimeout(30, TimeUnit.SECONDS)
                .writeTimeout(30, TimeUnit.SECONDS)
                .build();
        
        retrofit = new Retrofit.Builder()
                .baseUrl(newBaseUrl)
                .client(okHttpClient)
                .addConverterFactory(GsonConverterFactory.create())
                .build();
        
        Log.d(TAG, "URL base cambiada a: " + newBaseUrl);
    }
}

