package p1.b.d.d;

import android.util.Log;
import com.xiaomi.mipush.sdk.Constants;
import java.io.PrintWriter;
import java.io.StringWriter;

/* JADX INFO: compiled from: FLogDefaultLoggingDelegate.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements c {
    public static final b c = new b();
    private String a = "unknown";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6930b = 5;

    private b() {
    }

    public static b k() {
        return c;
    }

    private static String l(String str, Throwable th) {
        return str + '\n' + m(th);
    }

    private static String m(Throwable th) {
        if (th == null) {
            return "";
        }
        StringWriter stringWriter = new StringWriter();
        th.printStackTrace(new PrintWriter(stringWriter));
        return stringWriter.toString();
    }

    private String n(String str) {
        if (this.a == null) {
            return str;
        }
        return this.a + Constants.COLON_SEPARATOR + str;
    }

    private void o(int i, String str, String str2) {
        Log.println(i, n(str), str2);
    }

    private void p(int i, String str, String str2, Throwable th) {
        Log.println(i, n(str), l(str2, th));
    }

    @Override // p1.b.d.d.c
    public void a(String str, String str2, Throwable th) {
        p(6, str, str2, th);
    }

    @Override // p1.b.d.d.c
    public void b(String str, String str2) {
        o(5, str, str2);
    }

    @Override // p1.b.d.d.c
    public void c(String str, String str2, Throwable th) {
        p(5, str, str2, th);
    }

    @Override // p1.b.d.d.c
    public void d(String str, String str2) {
        o(3, str, str2);
    }

    @Override // p1.b.d.d.c
    public void e(String str, String str2) {
        o(6, str, str2);
    }

    @Override // p1.b.d.d.c
    public void f(String str, String str2) {
        o(2, str, str2);
    }

    @Override // p1.b.d.d.c
    public void g(String str, String str2) {
        o(6, str, str2);
    }

    @Override // p1.b.d.d.c
    public void h(String str, String str2, Throwable th) {
        p(6, str, str2, th);
    }

    @Override // p1.b.d.d.c
    public void i(String str, String str2, Throwable th) {
        p(3, str, str2, th);
    }

    @Override // p1.b.d.d.c
    public boolean j(int i) {
        return this.f6930b <= i;
    }

    @Override // p1.b.d.d.c
    public void i(String str, String str2) {
        o(4, str, str2);
    }
}
