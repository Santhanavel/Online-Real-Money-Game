package f2;

import java.io.EOFException;
import java.io.IOException;
import java.util.Arrays;
import java.util.zip.CRC32;
import java.util.zip.Inflater;

/* JADX INFO: compiled from: GzipSource.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class n implements c0 {
    private byte a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final w f5616b;
    private final Inflater c;
    private final o d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final CRC32 f5617e;

    public n(c0 c0Var) {
        kotlin.u.d.l.e(c0Var, "source");
        this.f5616b = new w(c0Var);
        Inflater inflater = new Inflater(true);
        this.c = inflater;
        this.d = new o((h) this.f5616b, inflater);
        this.f5617e = new CRC32();
    }

    private final void a(String str, int i, int i2) throws IOException {
        if (i2 == i) {
            return;
        }
        String str2 = String.format("%s: actual 0x%08x != expected 0x%08x", Arrays.copyOf(new Object[]{str, Integer.valueOf(i2), Integer.valueOf(i)}, 3));
        kotlin.u.d.l.d(str2, "java.lang.String.format(this, *args)");
        throw new IOException(str2);
    }

    private final void b() throws IOException {
        this.f5616b.C0(10L);
        byte bP = this.f5616b.a.p(3L);
        boolean z = ((bP >> 1) & 1) == 1;
        if (z) {
            f(this.f5616b.a, 0L, 10L);
        }
        a("ID1ID2", 8075, this.f5616b.readShort());
        this.f5616b.e(8L);
        if (((bP >> 2) & 1) == 1) {
            this.f5616b.C0(2L);
            if (z) {
                f(this.f5616b.a, 0L, 2L);
            }
            long jR0 = this.f5616b.a.r0();
            this.f5616b.C0(jR0);
            if (z) {
                f(this.f5616b.a, 0L, jR0);
            }
            this.f5616b.e(jR0);
        }
        if (((bP >> 3) & 1) == 1) {
            long jA = this.f5616b.a((byte) 0);
            if (jA == -1) {
                throw new EOFException();
            }
            if (z) {
                f(this.f5616b.a, 0L, jA + 1);
            }
            this.f5616b.e(jA + 1);
        }
        if (((bP >> 4) & 1) == 1) {
            long jA2 = this.f5616b.a((byte) 0);
            if (jA2 == -1) {
                throw new EOFException();
            }
            if (z) {
                f(this.f5616b.a, 0L, jA2 + 1);
            }
            this.f5616b.e(jA2 + 1);
        }
        if (z) {
            a("FHCRC", this.f5616b.l(), (short) this.f5617e.getValue());
            this.f5617e.reset();
        }
    }

    private final void c() throws IOException {
        a("CRC", this.f5616b.g(), (int) this.f5617e.getValue());
        a("ISIZE", this.f5616b.g(), (int) this.c.getBytesWritten());
    }

    private final void f(f fVar, long j, long j2) {
        x xVar = fVar.a;
        kotlin.u.d.l.c(xVar);
        while (true) {
            int i = xVar.c;
            int i2 = xVar.f5624b;
            if (j < i - i2) {
                break;
            }
            j -= (long) (i - i2);
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
        }
        while (j2 > 0) {
            int i3 = (int) (((long) xVar.f5624b) + j);
            int iMin = (int) Math.min(xVar.c - i3, j2);
            this.f5617e.update(xVar.a, i3, iMin);
            j2 -= (long) iMin;
            xVar = xVar.f;
            kotlin.u.d.l.c(xVar);
            j = 0;
        }
    }

    @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.d.close();
    }

    @Override // f2.c0
    public d0 j() {
        return this.f5616b.j();
    }

    @Override // f2.c0
    public long u0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "sink");
        if (!(j >= 0)) {
            throw new IllegalArgumentException(("byteCount < 0: " + j).toString());
        }
        if (j == 0) {
            return 0L;
        }
        if (this.a == 0) {
            b();
            this.a = (byte) 1;
        }
        if (this.a == 1) {
            long jJ0 = fVar.J0();
            long jU0 = this.d.u0(fVar, j);
            if (jU0 != -1) {
                f(fVar, jJ0, jU0);
                return jU0;
            }
            this.a = (byte) 2;
        }
        if (this.a == 2) {
            c();
            this.a = (byte) 3;
            if (!this.f5616b.I()) {
                throw new IOException("gzip finished without exhausting source");
            }
        }
        return -1L;
    }
}
