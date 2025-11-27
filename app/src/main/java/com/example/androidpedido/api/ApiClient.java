package com.example.androidpedido.api;

import com.example.androidpedido.util.SessionManager;
import java.io.IOException;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.Retrofit;
import retrofit2.converter.gson.GsonConverterFactory;

public class ApiClient {

    // ✅ Usa el puerto 9090 (según tu backend)
    private static final String BASE_URL = "http://10.0.2.2:9090/";
    private static Retrofit retrofit = null;

    public static Retrofit getClient(SessionManager sessionManager) {
        OkHttpClient.Builder httpClient = new OkHttpClient.Builder();

        // 🔹 Interceptor para agregar el token si existe
        if (sessionManager != null && sessionManager.getAuthToken() != null) {
            httpClient.addInterceptor(new Interceptor() {
                @Override
                public Response intercept(Chain chain) throws IOException {
                    Request original = chain.request();
                    Request.Builder requestBuilder = original.newBuilder()
                            .header("Authorization", "Bearer " + sessionManager.getAuthToken())
                            .method(original.method(), original.body());
                    return chain.proceed(requestBuilder.build());
                }
            });
        }

        retrofit = new Retrofit.Builder()
                .baseUrl(BASE_URL)
                .client(httpClient.build())
                .addConverterFactory(GsonConverterFactory.create())
                .build();

        return retrofit;
    }
}
