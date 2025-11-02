package com.example.tic_ipg204.utils;

import android.content.Context;
import android.content.SharedPreferences;
import android.media.MediaPlayer;

import com.example.tic_ipg204.R;

public class SoundManager {
    private static final String PREF = "app_prefs";
    private static final String KEY_SOUND = "key_sound";

    public static void saveSoundEnabled(Context ctx, boolean enabled) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        sp.edit().putBoolean(KEY_SOUND, enabled).apply();
    }

    public static boolean isSoundEnabled(Context ctx) {
        SharedPreferences sp = ctx.getSharedPreferences(PREF, Context.MODE_PRIVATE);
        return sp.getBoolean(KEY_SOUND, true);
    }

    public static void playClick(Context ctx) {
        if (!isSoundEnabled(ctx)) return;
        MediaPlayer mp = MediaPlayer.create(ctx, R.raw.click); // ضع res/raw/click.mp3
        if (mp != null) {
            mp.setOnCompletionListener(MediaPlayer::release);
            mp.start();
        }
    }
}
