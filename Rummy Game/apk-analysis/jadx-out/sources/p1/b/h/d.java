package p1.b.h;

import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import p1.b.d.c.k;
import p1.b.d.c.p;

/* JADX INFO: compiled from: ImageFormatChecker.java */
/* JADX INFO: loaded from: classes.dex */
public class d {
    private static d d;
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<c.a> f6942b;
    private final a c = new a();

    private d() {
        g();
    }

    public static c b(InputStream inputStream) throws IOException {
        return d().a(inputStream);
    }

    public static c c(InputStream inputStream) {
        try {
            return b(inputStream);
        } catch (IOException e2) {
            p.a(e2);
            throw null;
        }
    }

    public static synchronized d d() {
        if (d == null) {
            d = new d();
        }
        return d;
    }

    private static int e(int i, InputStream inputStream, byte[] bArr) throws IOException {
        k.g(inputStream);
        k.g(bArr);
        k.b(Boolean.valueOf(bArr.length >= i));
        if (!inputStream.markSupported()) {
            return p1.b.d.c.a.b(inputStream, bArr, 0, i);
        }
        try {
            inputStream.mark(i);
            return p1.b.d.c.a.b(inputStream, bArr, 0, i);
        } finally {
            inputStream.reset();
        }
    }

    private void g() {
        this.a = this.c.a();
        List<c.a> list = this.f6942b;
        if (list != null) {
            Iterator<c.a> it = list.iterator();
            while (it.hasNext()) {
                this.a = Math.max(this.a, it.next().a());
            }
        }
    }

    public c a(InputStream inputStream) throws IOException {
        k.g(inputStream);
        int i = this.a;
        byte[] bArr = new byte[i];
        int iE = e(i, inputStream, bArr);
        c cVarB = this.c.b(bArr, iE);
        if (cVarB != null && cVarB != c.f6941b) {
            return cVarB;
        }
        List<c.a> list = this.f6942b;
        if (list != null) {
            Iterator<c.a> it = list.iterator();
            while (it.hasNext()) {
                c cVarB2 = it.next().b(bArr, iE);
                if (cVarB2 != null && cVarB2 != c.f6941b) {
                    return cVarB2;
                }
            }
        }
        return c.f6941b;
    }

    public void f(List<c.a> list) {
        this.f6942b = list;
        g();
    }
}
