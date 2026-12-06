package okhttp3.k0.g;

import kotlin.u.d.l;

/* JADX INFO: compiled from: HttpMethod.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class f {
    public static final f a = new f();

    private f() {
    }

    public static final boolean b(String str) {
        l.e(str, "method");
        return (l.a(str, "GET") || l.a(str, "HEAD")) ? false : true;
    }

    public static final boolean e(String str) {
        l.e(str, "method");
        return l.a(str, "POST") || l.a(str, "PUT") || l.a(str, "PATCH") || l.a(str, "PROPPATCH") || l.a(str, "REPORT");
    }

    public final boolean a(String str) {
        l.e(str, "method");
        return l.a(str, "POST") || l.a(str, "PATCH") || l.a(str, "PUT") || l.a(str, "DELETE") || l.a(str, "MOVE");
    }

    public final boolean c(String str) {
        l.e(str, "method");
        return !l.a(str, "PROPFIND");
    }

    public final boolean d(String str) {
        l.e(str, "method");
        return l.a(str, "PROPFIND");
    }
}
