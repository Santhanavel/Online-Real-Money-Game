package com.google.firebase.crashlytics.internal.common;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.google.android.gms.tasks.Task;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: DataCollectionArbiter.java */
/* JADX INFO: loaded from: classes2.dex */
public class v {
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.h f4543b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f4544e;
    private Boolean g;
    private final Object c = new Object();
    com.google.android.gms.tasks.f<Void> d = new com.google.android.gms.tasks.f<>();
    private boolean f = false;
    private final com.google.android.gms.tasks.f<Void> h = new com.google.android.gms.tasks.f<>();

    public v(com.google.firebase.h hVar) {
        this.f4544e = false;
        Context contextJ = hVar.j();
        this.f4543b = hVar;
        this.a = CommonUtils.r(contextJ);
        Boolean boolB = b();
        this.g = boolB == null ? a(contextJ) : boolB;
        synchronized (this.c) {
            if (d()) {
                this.d.e(null);
                this.f4544e = true;
            }
        }
    }

    private Boolean a(Context context) {
        Boolean boolF = f(context);
        if (boolF == null) {
            this.f = false;
            return null;
        }
        this.f = true;
        return Boolean.valueOf(Boolean.TRUE.equals(boolF));
    }

    private Boolean b() {
        if (!this.a.contains("firebase_crashlytics_collection_enabled")) {
            return null;
        }
        this.f = false;
        return Boolean.valueOf(this.a.getBoolean("firebase_crashlytics_collection_enabled", true));
    }

    private void e(boolean z) {
        String str;
        String str2 = z ? "ENABLED" : "DISABLED";
        if (this.g == null) {
            str = "global Firebase setting";
        } else {
            str = this.f ? "firebase_crashlytics_collection_enabled manifest flag" : "API";
        }
        com.google.firebase.crashlytics.h.f.f().b(String.format("Crashlytics automatic data collection %s by %s.", str2, str));
    }

    private static Boolean f(Context context) {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = context.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(context.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_crashlytics_collection_enabled")) {
                return null;
            }
            return Boolean.valueOf(applicationInfo.metaData.getBoolean("firebase_crashlytics_collection_enabled"));
        } catch (PackageManager.NameNotFoundException e2) {
            com.google.firebase.crashlytics.h.f.f().e("Could not read data collection permission from manifest", e2);
            return null;
        }
    }

    @SuppressLint({"ApplySharedPref"})
    private static void h(SharedPreferences sharedPreferences, Boolean bool) {
        SharedPreferences.Editor editorEdit = sharedPreferences.edit();
        if (bool != null) {
            editorEdit.putBoolean("firebase_crashlytics_collection_enabled", bool.booleanValue());
        } else {
            editorEdit.remove("firebase_crashlytics_collection_enabled");
        }
        editorEdit.apply();
    }

    public void c(boolean z) {
        if (!z) {
            throw new IllegalStateException("An invalid data collection token was used.");
        }
        this.h.e(null);
    }

    public synchronized boolean d() {
        boolean zBooleanValue;
        zBooleanValue = this.g != null ? this.g.booleanValue() : this.f4543b.u();
        e(zBooleanValue);
        return zBooleanValue;
    }

    public synchronized void g(Boolean bool) {
        if (bool != null) {
            try {
                this.f = false;
            } catch (Throwable th) {
                throw th;
            }
        }
        this.g = bool != null ? bool : a(this.f4543b.j());
        h(this.a, bool);
        synchronized (this.c) {
            if (d()) {
                if (!this.f4544e) {
                    this.d.e(null);
                    this.f4544e = true;
                }
            } else if (this.f4544e) {
                this.d = new com.google.android.gms.tasks.f<>();
                this.f4544e = false;
            }
        }
    }

    public Task<Void> i() {
        Task<Void> taskA;
        synchronized (this.c) {
            taskA = this.d.a();
        }
        return taskA;
    }

    public Task<Void> j(Executor executor) {
        return g0.g(executor, this.h.a(), i());
    }
}
