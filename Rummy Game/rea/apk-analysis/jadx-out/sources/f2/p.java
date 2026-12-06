package f2;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes4.dex */
final class p implements c0 {
    private final InputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f5619b;

    public p(InputStream inputStream, d0 d0Var) {
        kotlin.u.d.l.e(inputStream, "input");
        kotlin.u.d.l.e(d0Var, "timeout");
        this.a = inputStream;
        this.f5619b = d0Var;
    }

    @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // f2.c0
    public d0 j() {
        return this.f5619b;
    }

    public String toString() {
        return "source(" + this.a + ')';
    }

    @Override // f2.c0
    public long u0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "sink");
        if (j == 0) {
            return 0L;
        }
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        try {
            this.f5619b.f();
            x xVarM0 = fVar.M0(1);
            int i = this.a.read(xVarM0.a, xVarM0.c, (int) Math.min(j, 8192 - xVarM0.c));
            if (i != -1) {
                xVarM0.c += i;
                long j2 = i;
                fVar.F0(fVar.J0() + j2);
                return j2;
            }
            if (xVarM0.f5624b != xVarM0.c) {
                return -1L;
            }
            fVar.a = xVarM0.b();
            y.b(xVarM0);
            return -1L;
        } catch (AssertionError e2) {
            if (q.e(e2)) {
                throw new IOException(e2);
            }
            throw e2;
        }
    }
}
