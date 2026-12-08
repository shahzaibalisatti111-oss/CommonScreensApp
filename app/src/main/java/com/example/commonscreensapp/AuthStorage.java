package com.example.commonscreensapp;

import android.content.Context;
import android.content.SharedPreferences;

import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Objects;

public class AuthStorage {

    private static SharedPreferences getPrefs(Context context) {
        return context.getSharedPreferences("UserAccount",
                Context.MODE_PRIVATE);
    }

    private static String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] result = digest.digest(
                    password.getBytes(StandardCharsets.UTF_8));

            StringBuilder hex = new StringBuilder();
            for (byte b : result) {
                hex.append(String.format("%02x", b));
            }
            return hex.toString();

        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    public static void register(Context context, String name,
                                String email, String password) {
        getPrefs(context).edit()
                .putString("name", name)
                .putString("email", email)
                .putString("passwordHash", hashPassword(password))
                .putBoolean("isLoggedIn", true)
                .apply();
    }

    public static boolean login(Context context, String email,
                                String password) {
        SharedPreferences prefs = getPrefs(context);

        String savedEmail = prefs.getString("email", "");
        String savedHash = prefs.getString("passwordHash", "");

        boolean success = !savedEmail.isEmpty()
                && email.equalsIgnoreCase(savedEmail)
                && Objects.equals(hashPassword(password), savedHash);
        if (success) {
            prefs.edit().putBoolean("isLoggedIn", true).apply();
        }
        return success;
    }

    public static boolean isLoggedIn(Context context) {
        return getPrefs(context).getBoolean("isLoggedIn", false);
    }

    public static void logout(Context context) {
        getPrefs(context).edit().putBoolean("isLoggedIn", false).apply();
    }

    public static boolean accountExists(Context context, String email) {
        if (email == null || email.trim().isEmpty()) {
            return false;
        }
        String savedEmail = getPrefs(context).getString("email", "");
        return !savedEmail.isEmpty() && email.equalsIgnoreCase(savedEmail);
    }

    public static boolean updatePassword(Context context, String email, String password) {
        if (!accountExists(context, email)) {
            return false;
        }

        getPrefs(context).edit()
                .putString("passwordHash", hashPassword(password))
                .apply();
        return true;
    }

    public static boolean updatePassword(Context context, String password) {
        String email = getEmail(context);
        return updatePassword(context, email, password);
    }

    public static String getName(Context context) {
        return getPrefs(context).getString("name", "");
    }

    public static String getEmail(Context context) {
        return getPrefs(context).getString("email", "");
    }

    public static void updateProfile(Context context, String name,
                                     String email) {
        getPrefs(context).edit()
                .putString("name", name)
                .putString("email", email)
                .apply();
    }
}
