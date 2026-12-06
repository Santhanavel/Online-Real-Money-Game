package com.google.android.gms.measurement.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q3 {
    private static final Object h = new Object();
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final n3 f3974b;
    private final Object c;
    private final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f3975e = new Object();
    private volatile Object f = null;
    private volatile Object g = null;

    /* synthetic */ q3(String str, Object obj, Object obj2, n3 n3Var, p3 p3Var) {
        this.a = str;
        this.c = obj;
        this.d = obj2;
        this.f3974b = n3Var;
    }

    public final Object a(Object obj) {
        synchronized (this.f3975e) {
        }
        if (obj != null) {
            return obj;
        }
        if (o3.a == null) {
            return this.c;
        }
        synchronized (h) {
            if (c.a()) {
                return this.g == null ? this.c : this.g;
            }
            try {
                for (q3 q3Var : r3.a) {
                    if (c.a()) {
                        throw new IllegalStateException("Refreshing flag cache must be done on a worker thread.");
                    }
                    Object objZza = null;
                    try {
                        n3 n3Var = q3Var.f3974b;
                        if (n3Var != null) {
                            objZza = n3Var.zza();
                        }
                    } catch (IllegalStateException unused) {
                    }
                    synchronized (h) {
                        q3Var.g = objZza;
                    }
                }
            } catch (SecurityException unused2) {
            }
            n3 n3Var2 = this.f3974b;
            if (n3Var2 == null) {
                return this.c;
            }
            try {
                return n3Var2.zza();
            } catch (IllegalStateException unused3) {
                return this.c;
            } catch (SecurityException unused4) {
                return this.c;
            }
        }
    }

    public final String b() {
        return this.a;
    }
}
