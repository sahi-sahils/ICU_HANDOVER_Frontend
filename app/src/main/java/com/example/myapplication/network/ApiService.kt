package com.example.myapplication.network

import retrofit2.Call
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST
import retrofit2.http.Query
import com.example.myapplication.data.IsbarData

interface ApiService {
    @GET("/")
    fun getRoot(): Call<Any>

    @POST("login.php")
    fun login(@Body user: LoginRequest): Call<LoginResponse>

    @POST("signin.php")
    fun signUp(@Body user: SignUpRequest): Call<UserResponse>

    @GET("search")
    fun search(@retrofit2.http.Query("q") query: String): Call<Any> // Using Any for now, will define SearchResponse later

    @GET("get_all_patients.php")
    fun getPatients(): Call<List<Patient>>

    @POST("create_patient.php")
    fun createPatient(@Body patient: Patient): Call<Patient>

    @GET("get_isbar.php")
    fun getIsbar(@Query("patient_id") patientId: String): Call<IsbarData>

    @GET("dashboard")
    fun getDashboardData(): Call<DashboardResponse>

    @POST("save_isbar.php")
    fun saveIsbar(@Body data: com.example.myapplication.data.IsbarData): Call<com.example.myapplication.network.UserResponse>

    @GET("get_records.php")
    fun getRecords(@Query("patient_id") patientId: String): Call<List<com.example.myapplication.network.Record>>

    @retrofit2.http.Multipart
    @POST("upload_record.php")
    fun uploadRecord(
        @retrofit2.http.Part("patient_id") patientId: okhttp3.RequestBody,
        @retrofit2.http.Part file: okhttp3.MultipartBody.Part
    ): Call<Any>

    @POST("save_vitals.php")
    fun saveVitals(@Body data: com.example.myapplication.VitalsData): Call<Any>

    @GET("get_vitals.php")
    fun getLatestVitals(@Query("patient_id") patientId: String): Call<com.example.myapplication.VitalsData?>

    @GET("get_duty_roster.php")
    fun getDutyRoster(@Query("date") date: String): Call<DutyRosterResponse>

    @POST("save_duty_roster.php")
    fun saveDutyRoster(@Body data: DutyRosterRequest): Call<UserResponse>

    @GET("get_tasks.php")
    fun getTasks(@Query("patient_id") patientId: String?): Call<TaskResponse>

    @POST("save_task.php")
    fun saveTask(@Body data: com.example.myapplication.TaskItem): Call<UserResponse>

    @POST("save_handover.php")
    fun saveHandover(@Body data: HandoverRequest): Call<UserResponse>

    @GET("get_handovers.php")
    fun getHandovers(@Query("patient_id") patientId: String): Call<HandoverResponse>
}
