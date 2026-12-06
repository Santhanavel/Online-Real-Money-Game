package com.google.firebase.perf.config;

import android.content.Context;
import android.content.SharedPreferences;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: DeviceCacheManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class y {
    private static final com.google.firebase.perf.g.a c = com.google.firebase.perf.g.a.e();
    private static y d;
    private volatile SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ExecutorService f4815b;

    public y(ExecutorService executorService) {
        this.f4815b = executorService;
    }

    private Context b() {
        try {
            com.google.firebase.h.l();
            return com.google.firebase.h.l().j();
        } catch (IllegalStateException unused) {
            return null;
        }
    }

    public static synchronized y d() {
        if (d == null) {
            d = new y(Executors.newSingleThreadExecutor());
        }
        return d;
    }

    public com.google.firebase.perf.util.c<Boolean> a(String str) {
        if (str == null) {
            c.a("Key is null when getting boolean value on device cache.");
            return com.google.firebase.perf.util.c.a();
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return com.google.firebase.perf.util.c.a();
            }
        }
        if (!this.a.contains(str)) {
            return com.google.firebase.perf.util.c.a();
        }
        try {
            return com.google.firebase.perf.util.c.e(Boolean.valueOf(this.a.getBoolean(str, false)));
        } catch (ClassCastException e2) {
            c.b("Key %s from sharedPreferences has type other than long: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.c.a();
        }
    }

    public com.google.firebase.perf.util.c<Float> c(String str) {
        if (str == null) {
            c.a("Key is null when getting float value on device cache.");
            return com.google.firebase.perf.util.c.a();
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return com.google.firebase.perf.util.c.a();
            }
        }
        if (!this.a.contains(str)) {
            return com.google.firebase.perf.util.c.a();
        }
        try {
            return com.google.firebase.perf.util.c.e(Float.valueOf(this.a.getFloat(str, 0.0f)));
        } catch (ClassCastException e2) {
            c.b("Key %s from sharedPreferences has type other than float: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.c.a();
        }
    }

    public com.google.firebase.perf.util.c<Long> e(String str) {
        if (str == null) {
            c.a("Key is null when getting long value on device cache.");
            return com.google.firebase.perf.util.c.a();
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return com.google.firebase.perf.util.c.a();
            }
        }
        if (!this.a.contains(str)) {
            return com.google.firebase.perf.util.c.a();
        }
        try {
            return com.google.firebase.perf.util.c.e(Long.valueOf(this.a.getLong(str, 0L)));
        } catch (ClassCastException e2) {
            c.b("Key %s from sharedPreferences has type other than long: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.c.a();
        }
    }

    public com.google.firebase.perf.util.c<String> f(String str) {
        if (str == null) {
            c.a("Key is null when getting String value on device cache.");
            return com.google.firebase.perf.util.c.a();
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return com.google.firebase.perf.util.c.a();
            }
        }
        if (!this.a.contains(str)) {
            return com.google.firebase.perf.util.c.a();
        }
        try {
            return com.google.firebase.perf.util.c.e(this.a.getString(str, ""));
        } catch (ClassCastException e2) {
            c.b("Key %s from sharedPreferences has type other than String: %s", str, e2.getMessage());
            return com.google.firebase.perf.util.c.a();
        }
    }

    public /* synthetic */ void g(Context context) {
        if (this.a != null || context == null) {
            return;
        }
        this.a = context.getSharedPreferences("FirebasePerfSharedPrefs", 0);
    }

    public synchronized void h(final Context context) {
        if (this.a == null && context != null) {
            this.f4815b.execute(new Runnable() { // from class: com.google.firebase.perf.config.a
                @Override // java.lang.Runnable
                public final void run() {
                    this.a.g(context);
                }
            });
        }
    }

    public boolean i(String str, float f) {
        if (str == null) {
            c.a("Key is null when setting float value on device cache.");
            return false;
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return false;
            }
        }
        this.a.edit().putFloat(str, f).apply();
        return true;
    }

    public boolean j(String str, long j) {
        if (str == null) {
            c.a("Key is null when setting long value on device cache.");
            return false;
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return false;
            }
        }
        this.a.edit().putLong(str, j).apply();
        return true;
    }

    public boolean k(String str, String str2) {
        if (str == null) {
            c.a("Key is null when setting String value on device cache.");
            return false;
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return false;
            }
        }
        if (str2 == null) {
            this.a.edit().remove(str).apply();
            return true;
        }
        this.a.edit().putString(str, str2).apply();
        return true;
    }

    public boolean l(String str, boolean z) {
        if (str == null) {
            c.a("Key is null when setting boolean value on device cache.");
            return false;
        }
        if (this.a == null) {
            h(b());
            if (this.a == null) {
                return false;
            }
        }
        this.a.edit().putBoolean(str, z).apply();
        return true;
    }
}
