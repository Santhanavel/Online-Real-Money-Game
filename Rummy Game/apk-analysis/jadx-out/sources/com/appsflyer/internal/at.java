package com.appsflyer.internal;

import android.content.SharedPreferences;
import com.appsflyer.AFLogger;

/* JADX INFO: loaded from: classes.dex */
public final class at implements bz {
    private final SharedPreferences valueOf;

    public at(SharedPreferences sharedPreferences) {
        this.valueOf = sharedPreferences;
    }

    @Override // com.appsflyer.internal.bz
    public final void AFInAppEventParameterName(String str, boolean z) {
        this.valueOf.edit().putBoolean(str, z).apply();
    }

    @Override // com.appsflyer.internal.bz
    public final void AFInAppEventType(String str, String str2) {
        this.valueOf.edit().putString(str, str2).apply();
    }

    @Override // com.appsflyer.internal.bz
    public final boolean AFKeystoreWrapper(String str) {
        try {
            return this.valueOf.getBoolean(str, false);
        } catch (ClassCastException e2) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e2);
            return false;
        }
    }

    @Override // com.appsflyer.internal.bz
    public final String values(String str, String str2) {
        try {
            return this.valueOf.getString(str, str2);
        } catch (ClassCastException e2) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e2);
            return str2;
        }
    }

    @Override // com.appsflyer.internal.bz
    public final void AFInAppEventParameterName(String str) {
        this.valueOf.edit().remove(str).apply();
    }

    @Override // com.appsflyer.internal.bz
    public final int AFInAppEventType(String str) {
        try {
            return this.valueOf.getInt(str, 0);
        } catch (ClassCastException e2) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e2);
            return 0;
        }
    }

    @Override // com.appsflyer.internal.bz
    public final void AFKeystoreWrapper(String str, long j) {
        this.valueOf.edit().putLong(str, j).apply();
    }

    @Override // com.appsflyer.internal.bz
    public final long values(String str) {
        try {
            return this.valueOf.getLong(str, 0L);
        } catch (ClassCastException e2) {
            AFLogger.afErrorLog("Unexpected data type found for key ".concat(String.valueOf(str)), e2);
            return 0L;
        }
    }

    @Override // com.appsflyer.internal.bz
    public final void values(String str, int i) {
        this.valueOf.edit().putInt(str, i).apply();
    }
}
