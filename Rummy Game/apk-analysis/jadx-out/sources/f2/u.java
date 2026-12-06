package f2;

import java.io.IOException;
import java.io.OutputStream;

/* JADX INFO: compiled from: JvmOkio.kt */
/* JADX INFO: loaded from: classes4.dex */
final class u implements a0 {
    private final OutputStream a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f5621b;

    public u(OutputStream outputStream, d0 d0Var) {
        kotlin.u.d.l.e(outputStream, "out");
        kotlin.u.d.l.e(d0Var, "timeout");
        this.a = outputStream;
        this.f5621b = d0Var;
    }

    @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // f2.a0
    public void e0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "source");
        c.b(fVar.J0(), 0L, j);
        while (j > 0) {
            this.f5621b.f();
            x xVar = fVar.a;
            kotlin.u.d.l.c(xVar);
            int iMin = (int) Math.min(j, xVar.c - xVar.f5624b);
            this.a.write(xVar.a, xVar.f5624b, iMin);
            xVar.f5624b += iMin;
            long j2 = iMin;
            j -= j2;
            fVar.F0(fVar.J0() - j2);
            if (xVar.f5624b == xVar.c) {
                fVar.a = xVar.b();
                y.b(xVar);
            }
        }
    }

    @Override // f2.a0, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // f2.a0
    public d0 j() {
        return this.f5621b;
    }

    public String toString() {
        return "sink(" + this.a + ')';
    }
}
