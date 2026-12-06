package com.google.firebase.crashlytics.internal.common;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Build;
import java.util.Locale;
import java.util.UUID;
import java.util.regex.Pattern;

/* JADX INFO: compiled from: IdManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class y implements z {
    private static final Pattern g = Pattern.compile("[^\\p{Alnum}]");
    private static final String h = Pattern.quote("/");
    private final a0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Context f4548b;
    private final String c;
    private final com.google.firebase.installations.h d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final v f4549e;
    private String f;

    public y(Context context, String str, com.google.firebase.installations.h hVar, v vVar) {
        if (context == null) {
            throw new IllegalArgumentException("appContext must not be null");
        }
        if (str == null) {
            throw new IllegalArgumentException("appIdentifier must not be null");
        }
        this.f4548b = context;
        this.c = str;
        this.d = hVar;
        this.f4549e = vVar;
        this.a = new a0();
    }

    private synchronized String b(String str, SharedPreferences sharedPreferences) {
        String strE;
        strE = e(UUID.randomUUID().toString());
        com.google.firebase.crashlytics.h.f.f().i("Created new Crashlytics installation ID: " + strE + " for FID: " + str);
        sharedPreferences.edit().putString("crashlytics.installation.id", strE).putString("firebase.installation.id", str).apply();
        return strE;
    }

    static String c() {
        return "SYN_" + UUID.randomUUID().toString();
    }

    private String d() {
        try {
            return (String) g0.a(this.d.a());
        } catch (Exception e2) {
            com.google.firebase.crashlytics.h.f.f().l("Failed to retrieve Firebase Installations ID.", e2);
            return null;
        }
    }

    private static String e(String str) {
        if (str == null) {
            return null;
        }
        return g.matcher(str).replaceAll("").toLowerCase(Locale.US);
    }

    static boolean k(String str) {
        return str != null && str.startsWith("SYN_");
    }

    private String l(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("crashlytics.installation.id", null);
    }

    private String m(String str) {
        return str.replaceAll(h, "");
    }

    @Override // com.google.firebase.crashlytics.internal.common.z
    public synchronized String a() {
        if (this.f != null) {
            return this.f;
        }
        com.google.firebase.crashlytics.h.f.f().i("Determining Crashlytics installation ID...");
        SharedPreferences sharedPreferencesR = CommonUtils.r(this.f4548b);
        String string = sharedPreferencesR.getString("firebase.installation.id", null);
        com.google.firebase.crashlytics.h.f.f().i("Cached Firebase Installation ID: " + string);
        if (this.f4549e.d()) {
            String strD = d();
            com.google.firebase.crashlytics.h.f.f().i("Fetched Firebase Installation ID: " + strD);
            if (strD == null) {
                strD = string == null ? c() : string;
            }
            if (strD.equals(string)) {
                this.f = l(sharedPreferencesR);
            } else {
                this.f = b(strD, sharedPreferencesR);
            }
        } else if (k(string)) {
            this.f = l(sharedPreferencesR);
        } else {
            this.f = b(c(), sharedPreferencesR);
        }
        if (this.f == null) {
            com.google.firebase.crashlytics.h.f.f().k("Unable to determine Crashlytics Install Id, creating a new one.");
            this.f = b(c(), sharedPreferencesR);
        }
        com.google.firebase.crashlytics.h.f.f().i("Crashlytics installation ID: " + this.f);
        return this.f;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.a.a(this.f4548b);
    }

    public String h() {
        return String.format(Locale.US, "%s/%s", m(Build.MANUFACTURER), m(Build.MODEL));
    }

    public String i() {
        return m(Build.VERSION.INCREMENTAL);
    }

    public String j() {
        return m(Build.VERSION.RELEASE);
    }
}
