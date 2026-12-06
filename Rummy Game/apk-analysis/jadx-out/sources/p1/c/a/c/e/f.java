package p1.c.a.c.e;

import com.google.android.gms.common.api.Scope;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class f {
    public static final com.google.android.gms.common.api.a.g<p1.c.a.c.e.b.a> a = new com.google.android.gms.common.api.a.g<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a.g<p1.c.a.c.e.b.a> f6987b = new com.google.android.gms.common.api.a.g<>();
    public static final com.google.android.gms.common.api.a.AbstractC0221a<p1.c.a.c.e.b.a, a> c = new c();
    static final com.google.android.gms.common.api.a.AbstractC0221a<p1.c.a.c.e.b.a, e> d = new d();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final com.google.android.gms.common.api.a<a> f6988e;

    static {
        new Scope("profile");
        new Scope("email");
        f6988e = new com.google.android.gms.common.api.a<>("SignIn.API", c, a);
        new com.google.android.gms.common.api.a("SignIn.INTERNAL_API", d, f6987b);
    }
}
