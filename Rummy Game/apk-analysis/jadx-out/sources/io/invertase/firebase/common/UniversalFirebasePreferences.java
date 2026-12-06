package io.invertase.firebase.common;

import android.content.SharedPreferences;
import io.invertase.firebase.app.ReactNativeFirebaseApp;

/* JADX INFO: loaded from: classes3.dex */
public class UniversalFirebasePreferences {
    private static final String PREFERENCES_FILE = "io.invertase.firebase";
    private static UniversalFirebasePreferences sharedInstance = new UniversalFirebasePreferences();
    private SharedPreferences preferences;

    private SharedPreferences getPreferences() {
        if (this.preferences == null) {
            this.preferences = ReactNativeFirebaseApp.getApplicationContext().getSharedPreferences("io.invertase.firebase", 0);
        }
        return this.preferences;
    }

    public static UniversalFirebasePreferences getSharedInstance() {
        return sharedInstance;
    }

    public void clearAll() {
        getPreferences().edit().clear().apply();
    }

    public boolean contains(String str) {
        return getPreferences().contains(str);
    }

    public boolean getBooleanValue(String str, boolean z) {
        return getPreferences().getBoolean(str, z);
    }

    public int getIntValue(String str, int i) {
        return getPreferences().getInt(str, i);
    }

    public long getLongValue(String str, long j) {
        return getPreferences().getLong(str, j);
    }

    public String getStringValue(String str, String str2) {
        return getPreferences().getString(str, str2);
    }

    public SharedPreferences.Editor remove(String str) {
        return getPreferences().edit().remove(str);
    }

    public void setBooleanValue(String str, boolean z) {
        getPreferences().edit().putBoolean(str, z).apply();
    }

    public void setIntValue(String str, int i) {
        getPreferences().edit().putInt(str, i).apply();
    }

    public void setLongValue(String str, long j) {
        getPreferences().edit().putLong(str, j).apply();
    }

    public void setStringValue(String str, String str2) {
        getPreferences().edit().putString(str, str2).apply();
    }
}
