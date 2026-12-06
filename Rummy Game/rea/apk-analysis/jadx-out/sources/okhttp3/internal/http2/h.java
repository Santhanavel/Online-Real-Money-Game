package okhttp3.internal.http2;

import java.io.Closeable;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Writer.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Closeable {
    private static final Logger g = Logger.getLogger(c.class.getName());
    private final f2.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6667b;
    private boolean c;
    private final b.C0402b d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final f2.g f6668e;
    private final boolean f;

    public h(f2.g gVar, boolean z) {
        kotlin.u.d.l.e(gVar, "sink");
        this.f6668e = gVar;
        this.f = z;
        f2.f fVar = new f2.f();
        this.a = fVar;
        this.f6667b = 16384;
        this.d = new b.C0402b(0, false, fVar, 3, null);
    }

    private final void D(int i, long j) throws IOException {
        while (j > 0) {
            long jMin = Math.min(this.f6667b, j);
            j -= jMin;
            g(i, (int) jMin, 9, j == 0 ? 4 : 0);
            this.f6668e.e0(this.a, jMin);
        }
    }

    public final synchronized void a(l lVar) throws IOException {
        kotlin.u.d.l.e(lVar, "peerSettings");
        if (this.c) {
            throw new IOException("closed");
        }
        this.f6667b = lVar.e(this.f6667b);
        if (lVar.b() != -1) {
            this.d.e(lVar.b());
        }
        g(0, 0, 4, 1);
        this.f6668e.flush();
    }

    public final synchronized void b() throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        if (this.f) {
            if (g.isLoggable(Level.FINE)) {
                g.fine(okhttp3.k0.c.q(">> CONNECTION " + c.a.k(), new Object[0]));
            }
            this.f6668e.s0(c.a);
            this.f6668e.flush();
        }
    }

    public final synchronized void c(boolean z, int i, f2.f fVar, int i2) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        f(i, z ? 1 : 0, fVar, i2);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public synchronized void close() throws IOException {
        this.c = true;
        this.f6668e.close();
    }

    public final void f(int i, int i2, f2.f fVar, int i3) throws IOException {
        g(i, i3, 0, i2);
        if (i3 > 0) {
            f2.g gVar = this.f6668e;
            kotlin.u.d.l.c(fVar);
            gVar.e0(fVar, i3);
        }
    }

    public final synchronized void flush() throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        this.f6668e.flush();
    }

    public final void g(int i, int i2, int i3, int i4) throws IOException {
        if (g.isLoggable(Level.FINE)) {
            g.fine(c.f6635e.c(false, i, i2, i3, i4));
        }
        if (!(i2 <= this.f6667b)) {
            throw new IllegalArgumentException(("FRAME_SIZE_ERROR length > " + this.f6667b + ": " + i2).toString());
        }
        if (!((((int) 2147483648L) & i) == 0)) {
            throw new IllegalArgumentException(("reserved bit set: " + i).toString());
        }
        okhttp3.k0.c.X(this.f6668e, i2);
        this.f6668e.K(i3 & 255);
        this.f6668e.K(i4 & 255);
        this.f6668e.u(i & Integer.MAX_VALUE);
    }

    public final synchronized void l(int i, ErrorCode errorCode, byte[] bArr) throws IOException {
        kotlin.u.d.l.e(errorCode, "errorCode");
        kotlin.u.d.l.e(bArr, "debugData");
        if (this.c) {
            throw new IOException("closed");
        }
        if (!(errorCode.getHttpCode() != -1)) {
            throw new IllegalArgumentException("errorCode.httpCode == -1".toString());
        }
        g(0, bArr.length + 8, 7, 0);
        this.f6668e.u(i);
        this.f6668e.u(errorCode.getHttpCode());
        if (!(bArr.length == 0)) {
            this.f6668e.q0(bArr);
        }
        this.f6668e.flush();
    }

    public final synchronized void m(boolean z, int i, List<a> list) throws IOException {
        kotlin.u.d.l.e(list, "headerBlock");
        if (this.c) {
            throw new IOException("closed");
        }
        this.d.g(list);
        long jJ0 = this.a.J0();
        long jMin = Math.min(this.f6667b, jJ0);
        int i2 = jJ0 == jMin ? 4 : 0;
        if (z) {
            i2 |= 1;
        }
        g(i, (int) jMin, 1, i2);
        this.f6668e.e0(this.a, jMin);
        if (jJ0 > jMin) {
            D(i, jJ0 - jMin);
        }
    }

    public final int p() {
        return this.f6667b;
    }

    public final synchronized void s(boolean z, int i, int i2) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        g(0, 8, 6, z ? 1 : 0);
        this.f6668e.u(i);
        this.f6668e.u(i2);
        this.f6668e.flush();
    }

    public final synchronized void w(int i, int i2, List<a> list) throws IOException {
        kotlin.u.d.l.e(list, "requestHeaders");
        if (this.c) {
            throw new IOException("closed");
        }
        this.d.g(list);
        long jJ0 = this.a.J0();
        int iMin = (int) Math.min(((long) this.f6667b) - 4, jJ0);
        long j = iMin;
        g(i, iMin + 4, 5, jJ0 == j ? 4 : 0);
        this.f6668e.u(i2 & Integer.MAX_VALUE);
        this.f6668e.e0(this.a, j);
        if (jJ0 > j) {
            D(i, jJ0 - j);
        }
    }

    public final synchronized void x(int i, ErrorCode errorCode) throws IOException {
        kotlin.u.d.l.e(errorCode, "errorCode");
        if (this.c) {
            throw new IOException("closed");
        }
        if (!(errorCode.getHttpCode() != -1)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        g(i, 4, 3, 0);
        this.f6668e.u(errorCode.getHttpCode());
        this.f6668e.flush();
    }

    public final synchronized void y(l lVar) throws IOException {
        int i;
        kotlin.u.d.l.e(lVar, "settings");
        if (this.c) {
            throw new IOException("closed");
        }
        int i2 = 0;
        g(0, lVar.i() * 6, 4, 0);
        while (i2 < 10) {
            if (lVar.f(i2)) {
                if (i2 != 4) {
                    i = i2 != 7 ? i2 : 4;
                } else {
                    i = 3;
                }
                this.f6668e.r(i);
                this.f6668e.u(lVar.a(i2));
            }
            i2++;
        }
        this.f6668e.flush();
    }

    public final synchronized void z(int i, long j) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        if (!(j != 0 && j <= 2147483647L)) {
            throw new IllegalArgumentException(("windowSizeIncrement == 0 || windowSizeIncrement > 0x7fffffffL: " + j).toString());
        }
        g(i, 4, 8, 0);
        this.f6668e.u((int) j);
        this.f6668e.flush();
    }
}
