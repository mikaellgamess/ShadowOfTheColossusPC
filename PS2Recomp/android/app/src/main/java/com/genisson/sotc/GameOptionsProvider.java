package com.genisson.sotc;

import android.app.ActivityManager;
import android.content.ContentProvider;
import android.content.ContentValues;
import android.content.Context;
import android.content.SharedPreferences;
import android.database.Cursor;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;

/** Keeps the launcher and the separate game process on the same preferences instance. */
public final class GameOptionsProvider extends ContentProvider {
    private static final String FPS_POSITION = "fps_position";

    @Override public boolean onCreate() {
        Context context = getContext();
        if (context == null) return false;

        SharedPreferences preferences = context.getSharedPreferences("sotc-game-options", Context.MODE_PRIVATE);
        String initializedKey = AndroidPerformanceDefaults.INITIALIZED_KEY;
        if (preferences.getBoolean(initializedKey, false)) return true;

        // Preserve actual visual/performance choices, but do not mistake volume
        // or the FPS counter for a previously selected graphics profile.
        if (AndroidPerformanceDefaults.hasSavedGraphicsOptions(preferences.getAll().keySet())) {
            preferences.edit().putBoolean(initializedKey, true).apply();
            return true;
        }

        ActivityManager manager = (ActivityManager) context.getSystemService(Context.ACTIVITY_SERVICE);
        if (manager == null) return true;
        ActivityManager.MemoryInfo memory = new ActivityManager.MemoryInfo();
        manager.getMemoryInfo(memory);
        if (memory.totalMem <= 0) return true;

        SharedPreferences.Editor editor = preferences.edit();
        if (AndroidPerformanceDefaults.useLowPreset(memory.totalMem)) {
            // Preset 0 is the native Low profile (256 x 224, bilinear, no FXAA).
            editor.putFloat(GameOptions.Option.PRESET.name(), 0.0f);
        }
        editor.putBoolean(initializedKey, true).apply();
        return true;
    }

    @Override public Bundle call(String method, String key, Bundle arguments) {
        if ("controller-read".equals(method) || "controller-write".equals(method)) {
            return controllerProfile(key, "controller-write".equals(method) ? arguments : null);
        }
        SharedPreferences preferences = getContext().getSharedPreferences("sotc-game-options", Context.MODE_PRIVATE);
        switch (method) {
            case "read": {
                Bundle settings = new Bundle();
                settings.putFloatArray("options", GameOptions.readPreferences(preferences));
                settings.putString("fpsPosition", preferences.getString(FPS_POSITION, null));
                return settings;
            }
            case "write":
                GameOptions.writePreference(preferences, GameOptions.Option.valueOf(key), arguments.getFloat("value"));
                return Bundle.EMPTY;
            case "write-fps-position":
                preferences.edit().putString(FPS_POSITION, key).apply();
                return Bundle.EMPTY;
            default:
                throw new UnsupportedOperationException(method);
        }
    }

    private synchronized Bundle controllerProfile(String key, Bundle update) {
        SharedPreferences preferences = getContext().getSharedPreferences("sotc-controllers", Context.MODE_PRIVATE);
        String deadzone = key + ".deadzone";
        String mapping = key + ".mapping";
        Bundle profile = new Bundle();
        if (update != null) {
            SharedPreferences.Editor editor = preferences.edit();
            if (update.containsKey("deadzone")) editor.putFloat(deadzone, update.getFloat("deadzone"));
            if (update.containsKey("bindings")) {
                String[] bindings = update.getStringArray("bindings");
                if (bindings == null) editor.remove(mapping);
                else editor.putString(mapping, TextUtils.join(";", bindings));
            }
            profile.putBoolean("saved", editor.commit());
        }
        profile.putFloat("deadzone", preferences.getFloat(deadzone, ControllerMapping.DEFAULT_DEADZONE));
        String bindings = preferences.getString(mapping, null);
        if (bindings != null) profile.putStringArray("bindings", bindings.split(";", -1));
        return profile;
    }

    @Override public Cursor query(Uri uri, String[] projection, String selection, String[] args, String sort) {
        throw new UnsupportedOperationException();
    }
    @Override public String getType(Uri uri) { return null; }
    @Override public Uri insert(Uri uri, ContentValues values) { throw new UnsupportedOperationException(); }
    @Override public int delete(Uri uri, String selection, String[] args) { throw new UnsupportedOperationException(); }
    @Override public int update(Uri uri, ContentValues values, String selection, String[] args) {
        throw new UnsupportedOperationException();
    }
}
