package defpackage;

import com.amazon.identity.auth.device.api.authorization.Region;

/* JADX INFO: loaded from: classes2.dex */
public abstract class h1 {
    private static final String a = "h1";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static Region f5667b = Region.AUTO;

    public static synchronized Region a() {
        return f5667b;
    }

    public static z b() {
        return z.PROD;
    }

    public static synchronized void c(Region region) {
        f5667b = region;
        q1.i(a, "App Region overwritten : " + f5667b.toString());
    }

    public static void d(z zVar) {
    }

    public static boolean e() {
        return true;
    }
}
