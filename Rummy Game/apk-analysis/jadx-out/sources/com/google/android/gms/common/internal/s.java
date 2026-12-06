package com.google.android.gms.common.internal;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class s {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static s f3594b;
    private static final t c = new t(0, false, false, 0, 0);
    private t a;

    private s() {
    }

    public static synchronized s b() {
        if (f3594b == null) {
            f3594b = new s();
        }
        return f3594b;
    }

    public t a() {
        return this.a;
    }

    public final synchronized void c(t tVar) {
        try {
            if (tVar == null) {
                this.a = c;
                return;
            }
            t tVar2 = this.a;
            if (tVar2 == null || tVar2.a0() < tVar.a0()) {
                this.a = tVar;
            }
        } catch (Throwable th) {
            throw th;
        }
    }
}
