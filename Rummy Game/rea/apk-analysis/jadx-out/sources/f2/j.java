package f2;

import java.io.IOException;
import java.util.zip.Deflater;
import org.codehaus.mojo.animal_sniffer.IgnoreJRERequirement;

/* JADX INFO: compiled from: DeflaterSink.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class j implements a0 {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g f5614b;
    private final Deflater c;

    public j(g gVar, Deflater deflater) {
        kotlin.u.d.l.e(gVar, "sink");
        kotlin.u.d.l.e(deflater, "deflater");
        this.f5614b = gVar;
        this.c = deflater;
    }

    @IgnoreJRERequirement
    private final void a(boolean z) throws IOException {
        x xVarM0;
        int iDeflate;
        f fVarI = this.f5614b.i();
        while (true) {
            xVarM0 = fVarI.M0(1);
            if (z) {
                Deflater deflater = this.c;
                byte[] bArr = xVarM0.a;
                int i = xVarM0.c;
                iDeflate = deflater.deflate(bArr, i, 8192 - i, 2);
            } else {
                Deflater deflater2 = this.c;
                byte[] bArr2 = xVarM0.a;
                int i2 = xVarM0.c;
                iDeflate = deflater2.deflate(bArr2, i2, 8192 - i2);
            }
            if (iDeflate > 0) {
                xVarM0.c += iDeflate;
                fVarI.F0(fVarI.J0() + ((long) iDeflate));
                this.f5614b.R();
            } else if (this.c.needsInput()) {
                break;
            }
        }
        if (xVarM0.f5624b == xVarM0.c) {
            fVarI.a = xVarM0.b();
            y.b(xVarM0);
        }
    }

    public final void b() throws IOException {
        this.c.finish();
        a(false);
    }

    @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        if (this.a) {
            return;
        }
        Throwable th = null;
        try {
            b();
        } catch (Throwable th2) {
            th = th2;
        }
        try {
            this.c.end();
        } catch (Throwable th3) {
            if (th == null) {
                th = th3;
            }
        }
        try {
            this.f5614b.close();
        } catch (Throwable th4) {
            if (th == null) {
                th = th4;
            }
        }
        this.a = true;
        if (th != null) {
            throw th;
        }
    }

    @Override // f2.a0
    public void e0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "source");
        c.b(fVar.J0(), 0L, j);
        while (j > 0) {
            x xVar = fVar.a;
            kotlin.u.d.l.c(xVar);
            int iMin = (int) Math.min(j, xVar.c - xVar.f5624b);
            this.c.setInput(xVar.a, xVar.f5624b, iMin);
            a(false);
            long j2 = iMin;
            fVar.F0(fVar.J0() - j2);
            int i = xVar.f5624b + iMin;
            xVar.f5624b = i;
            if (i == xVar.c) {
                fVar.a = xVar.b();
                y.b(xVar);
            }
            j -= j2;
        }
    }

    @Override // f2.a0, java.io.Flushable
    public void flush() throws IOException {
        a(true);
        this.f5614b.flush();
    }

    @Override // f2.a0
    public d0 j() {
        return this.f5614b.j();
    }

    public String toString() {
        return "DeflaterSink(" + this.f5614b + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public j(a0 a0Var, Deflater deflater) {
        this(q.c(a0Var), deflater);
        kotlin.u.d.l.e(a0Var, "sink");
        kotlin.u.d.l.e(deflater, "deflater");
    }
}
