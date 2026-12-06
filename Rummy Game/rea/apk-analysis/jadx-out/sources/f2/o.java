package f2;

import java.io.EOFException;
import java.io.IOException;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: InflaterSource.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class o implements c0 {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f5618b;
    private final h c;
    private final Inflater d;

    public o(h hVar, Inflater inflater) {
        kotlin.u.d.l.e(hVar, "source");
        kotlin.u.d.l.e(inflater, "inflater");
        this.c = hVar;
        this.d = inflater;
    }

    private final void c() throws IOException {
        int i = this.a;
        if (i == 0) {
            return;
        }
        int remaining = i - this.d.getRemaining();
        this.a -= remaining;
        this.c.e(remaining);
    }

    public final long a(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (!(!this.f5618b)) {
            throw new IllegalStateException("closed".toString());
        }
        if (j == 0) {
            return 0L;
        }
        try {
            x xVarM0 = fVar.M0(1);
            int iMin = (int) Math.min(j, 8192 - xVarM0.c);
            b();
            int iInflate = this.d.inflate(xVarM0.a, xVarM0.c, iMin);
            c();
            if (iInflate > 0) {
                xVarM0.c += iInflate;
                long j2 = iInflate;
                fVar.F0(fVar.J0() + j2);
                return j2;
            }
            if (xVarM0.f5624b == xVarM0.c) {
                fVar.a = xVarM0.b();
                y.b(xVarM0);
            }
            return 0L;
        } catch (DataFormatException e2) {
            throw new IOException(e2);
        }
    }

    public final boolean b() throws IOException {
        if (!this.d.needsInput()) {
            return false;
        }
        if (this.c.I()) {
            return true;
        }
        x xVar = this.c.i().a;
        kotlin.u.d.l.c(xVar);
        int i = xVar.c;
        int i2 = xVar.f5624b;
        int i3 = i - i2;
        this.a = i3;
        this.d.setInput(xVar.a, i2, i3);
        return false;
    }

    @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        if (this.f5618b) {
            return;
        }
        this.d.end();
        this.f5618b = true;
        this.c.close();
    }

    @Override // f2.c0
    public d0 j() {
        return this.c.j();
    }

    @Override // f2.c0
    public long u0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "sink");
        do {
            long jA = a(fVar, j);
            if (jA > 0) {
                return jA;
            }
            if (this.d.finished() || this.d.needsDictionary()) {
                return -1L;
            }
        } while (!this.c.I());
        throw new EOFException("source exhausted prematurely");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public o(c0 c0Var, Inflater inflater) {
        this(q.d(c0Var), inflater);
        kotlin.u.d.l.e(c0Var, "source");
        kotlin.u.d.l.e(inflater, "inflater");
    }
}
