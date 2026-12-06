package p1.c.a.c.c;

import android.app.Activity;

/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private static final com.google.android.gms.common.api.a.g<p1.c.a.c.b.j.m> a = new com.google.android.gms.common.api.a.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final com.google.android.gms.common.api.a.AbstractC0221a<p1.c.a.c.b.j.m, com.google.android.gms.common.api.a.d.c> f6976b;

    @Deprecated
    public static final com.google.android.gms.common.api.a<com.google.android.gms.common.api.a.d.c> c;

    static {
        p pVar = new p();
        f6976b = pVar;
        c = new com.google.android.gms.common.api.a<>("SafetyNet.API", pVar, a);
    }

    private c() {
    }

    public static e a(Activity activity) {
        return new e(activity);
    }
}
