package okhttp3;

import java.io.Closeable;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: ResponseBody.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class g0 implements Closeable {
    public static final a a = new a(null);

    /* JADX INFO: compiled from: ResponseBody.kt */
    public static final class a {

        /* JADX INFO: renamed from: okhttp3.g0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ResponseBody.kt */
        public static final class C0401a extends g0 {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f2.h f6598b;
            final /* synthetic */ a0 c;
            final /* synthetic */ long d;

            C0401a(f2.h hVar, a0 a0Var, long j) {
                this.f6598b = hVar;
                this.c = a0Var;
                this.d = j;
            }

            @Override // okhttp3.g0
            public long f() {
                return this.d;
            }

            @Override // okhttp3.g0
            public a0 g() {
                return this.c;
            }

            @Override // okhttp3.g0
            public f2.h m() {
                return this.f6598b;
            }
        }

        private a() {
        }

        public static /* synthetic */ g0 d(a aVar, byte[] bArr, a0 a0Var, int i, Object obj) {
            if ((i & 1) != 0) {
                a0Var = null;
            }
            return aVar.c(bArr, a0Var);
        }

        public final g0 a(a0 a0Var, long j, f2.h hVar) {
            kotlin.u.d.l.e(hVar, "content");
            return b(hVar, a0Var, j);
        }

        public final g0 b(f2.h hVar, a0 a0Var, long j) {
            kotlin.u.d.l.e(hVar, "$this$asResponseBody");
            return new C0401a(hVar, a0Var, j);
        }

        public final g0 c(byte[] bArr, a0 a0Var) {
            kotlin.u.d.l.e(bArr, "$this$toResponseBody");
            f2.f fVar = new f2.f();
            fVar.O0(bArr);
            return b(fVar, a0Var, bArr.length);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    private final Charset c() {
        Charset charsetC;
        a0 a0VarG = g();
        return (a0VarG == null || (charsetC = a0VarG.c(kotlin.text.d.f5844b)) == null) ? kotlin.text.d.f5844b : charsetC;
    }

    public static final g0 l(a0 a0Var, long j, f2.h hVar) {
        return a.a(a0Var, j, hVar);
    }

    public final InputStream a() {
        return m().H0();
    }

    public final byte[] b() throws IOException {
        long jF = f();
        if (jF > Integer.MAX_VALUE) {
            throw new IOException("Cannot buffer entire body for content length: " + jF);
        }
        f2.h hVarM = m();
        try {
            byte[] bArrA = hVarM.A();
            kotlin.io.a.a(hVarM, null);
            int length = bArrA.length;
            if (jF == -1 || jF == length) {
                return bArrA;
            }
            throw new IOException("Content-Length (" + jF + ") and stream length (" + length + ") disagree");
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.a.a(hVarM, th);
                throw th2;
            }
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        okhttp3.k0.c.j(m());
    }

    public abstract long f();

    public abstract a0 g();

    public abstract f2.h m();

    public final String p() throws IOException {
        f2.h hVarM = m();
        try {
            String strC0 = hVarM.c0(okhttp3.k0.c.F(hVarM, c()));
            kotlin.io.a.a(hVarM, null);
            return strC0;
        } catch (Throwable th) {
            try {
                throw th;
            } catch (Throwable th2) {
                kotlin.io.a.a(hVarM, th);
                throw th2;
            }
        }
    }
}
