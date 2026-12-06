package com.google.android.gms.internal.measurement;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.StrictMode;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class v6 implements f6 {
    private static final Map c = new u.b.a();
    private final SharedPreferences a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f3791b;

    static v6 a(Context context, String str) {
        v6 v6Var;
        if (w5.a()) {
            throw null;
        }
        synchronized (v6.class) {
            v6Var = (v6) c.get(null);
            if (v6Var == null) {
                StrictMode.ThreadPolicy threadPolicyAllowThreadDiskReads = StrictMode.allowThreadDiskReads();
                try {
                    throw null;
                } catch (Throwable th) {
                    StrictMode.setThreadPolicy(threadPolicyAllowThreadDiskReads);
                    throw th;
                }
            }
        }
        return v6Var;
    }

    static synchronized void b() {
        Iterator it = c.values().iterator();
        if (it.hasNext()) {
            v6 v6Var = (v6) it.next();
            SharedPreferences sharedPreferences = v6Var.a;
            SharedPreferences.OnSharedPreferenceChangeListener onSharedPreferenceChangeListener = v6Var.f3791b;
            throw null;
        }
        c.clear();
    }

    @Override // com.google.android.gms.internal.measurement.f6
    public final Object d(String str) {
        throw null;
    }
}
