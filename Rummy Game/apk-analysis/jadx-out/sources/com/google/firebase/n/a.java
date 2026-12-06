package com.google.firebase.n;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import androidx.core.content.b;
import com.google.firebase.g;
import com.google.firebase.l.c;

/* JADX INFO: compiled from: DataCollectionConfigStorage.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences f4804b;
    private final c c;
    private boolean d;

    public a(Context context, String str, c cVar) {
        Context contextA = a(context);
        this.a = contextA;
        this.f4804b = contextA.getSharedPreferences("com.google.firebase.common.prefs:" + str, 0);
        this.c = cVar;
        this.d = c();
    }

    private static Context a(Context context) {
        return Build.VERSION.SDK_INT < 24 ? context : b.b(context);
    }

    private boolean c() {
        return this.f4804b.contains("firebase_data_collection_default_enabled") ? this.f4804b.getBoolean("firebase_data_collection_default_enabled", true) : d();
    }

    private boolean d() {
        ApplicationInfo applicationInfo;
        try {
            PackageManager packageManager = this.a.getPackageManager();
            if (packageManager == null || (applicationInfo = packageManager.getApplicationInfo(this.a.getPackageName(), 128)) == null || applicationInfo.metaData == null || !applicationInfo.metaData.containsKey("firebase_data_collection_default_enabled")) {
                return true;
            }
            return applicationInfo.metaData.getBoolean("firebase_data_collection_default_enabled");
        } catch (PackageManager.NameNotFoundException unused) {
            return true;
        }
    }

    private synchronized void f(boolean z) {
        if (this.d != z) {
            this.d = z;
            this.c.c(new com.google.firebase.l.a<>(g.class, new g(z)));
        }
    }

    public synchronized boolean b() {
        return this.d;
    }

    public synchronized void e(Boolean bool) {
        try {
            if (bool == null) {
                this.f4804b.edit().remove("firebase_data_collection_default_enabled").apply();
                f(d());
            } else {
                boolean zEquals = Boolean.TRUE.equals(bool);
                this.f4804b.edit().putBoolean("firebase_data_collection_default_enabled", zEquals).apply();
                f(zEquals);
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
