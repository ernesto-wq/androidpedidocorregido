package com.example.androidpedido.util;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {

    private static final String PREF_NAME = "AndroidPedidoPrefs";
    private static final String KEY_TOKEN = "token";
    private static final String KEY_ROLE = "rol";
    private static final String KEY_USER_ID = "userId";
    private final SharedPreferences prefs;
    private final SharedPreferences.Editor editor;

    public SessionManager(Context context) {
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void saveToken(String token) {
        editor.putString(KEY_TOKEN, token);
        editor.apply();
    }

    public String getAuthToken() {
        return prefs.getString(KEY_TOKEN, null);
    }

    public void saveUserRole(String rol) {
        editor.putString(KEY_ROLE, rol);
        editor.apply();
    }

    public String getUserRole() {
        return prefs.getString(KEY_ROLE, null);
    }

    public void saveUserId(Long id) {
        editor.putLong(KEY_USER_ID, id);
        editor.apply();
    }

    public Long getUserId() {
        return prefs.getLong(KEY_USER_ID, -1);
    }

    public void clearSession() {
        editor.clear();
        editor.apply();
    }
}
