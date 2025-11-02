package com.example.tic_ipg204.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class ThemeManager {
    private static final String PREF = "app_prefs";
    private static final String KEY_THEME = "key_theme";

    public static void saveTheme(Context ctx, int theme) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().putInt(KEY_THEME, theme).apply();
    }

    public static int getTheme(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getInt(KEY_THEME, 1);
    }
}
