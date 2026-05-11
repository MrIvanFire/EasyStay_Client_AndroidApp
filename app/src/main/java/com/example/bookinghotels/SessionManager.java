package com.example.bookinghotels;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = "HotelAppSession";
    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        prefs = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = prefs.edit();
    }

    public void saveUser(String login, String password, String email, String fullName, String preferences) {
        editor.putString("login", login);
        editor.putString("password", password);
        editor.putString("email", email);
        editor.putString("fullName", fullName);
        editor.putString("preferences", preferences);
        editor.putBoolean("isLoggedIn", true);
        editor.apply();
    }

    public void setLogin(boolean status) {
        editor.putBoolean("isLoggedIn", status);
        editor.apply();
    }

    public boolean isLoggedIn() {
        return prefs.getBoolean("isLoggedIn", false);
    }

    public String getLogin() {
        return prefs.getString("login", "");
    }
    public String getPassword() {
        return prefs.getString("password", "");
    }
    public String getEmail() {
        return prefs.getString("email", "");
    }
    public String getFullName() {
        return prefs.getString("fullName", "");
    }
    public String getPreferences() {
        return prefs.getString("preferences", "");
    }

    public void logout() {
        editor.clear();
        editor.apply();
    }
}