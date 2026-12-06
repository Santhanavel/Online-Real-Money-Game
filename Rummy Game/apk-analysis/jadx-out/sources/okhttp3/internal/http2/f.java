package okhttp3.internal.http2;

import f2.c0;
import f2.d0;
import java.io.Closeable;
import java.io.EOFException;
import java.io.IOException;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: compiled from: Http2Reader.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class f implements Closeable {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final Logger f6657e;
    public static final a f = new a(null);
    private final b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final okhttp3.internal.http2.b.a f6658b;
    private final f2.h c;
    private final boolean d;

    /* JADX INFO: compiled from: Http2Reader.kt */
    public static final class a {
        private a() {
        }

        public final Logger a() {
            return f.f6657e;
        }

        public final int b(int i, int i2, int i3) throws IOException {
            if ((i2 & 8) != 0) {
                i--;
            }
            if (i3 <= i) {
                return i - i3;
            }
            throw new IOException("PROTOCOL_ERROR padding " + i3 + " > remaining length " + i);
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    public static final class b implements c0 {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f6659b;
        private int c;
        private int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f6660e;
        private final f2.h f;

        public b(f2.h hVar) {
            kotlin.u.d.l.e(hVar, "source");
            this.f = hVar;
        }

        private final void b() throws IOException {
            int i = this.c;
            int iG = okhttp3.k0.c.G(this.f);
            this.d = iG;
            this.a = iG;
            int iB = okhttp3.k0.c.b(this.f.readByte(), 255);
            this.f6659b = okhttp3.k0.c.b(this.f.readByte(), 255);
            if (f.f.a().isLoggable(Level.FINE)) {
                f.f.a().fine(okhttp3.internal.http2.c.f6635e.c(true, this.c, this.a, iB, this.f6659b));
            }
            int i2 = this.f.readInt() & Integer.MAX_VALUE;
            this.c = i2;
            if (iB == 9) {
                if (i2 != i) {
                    throw new IOException("TYPE_CONTINUATION streamId changed");
                }
            } else {
                throw new IOException(iB + " != TYPE_CONTINUATION");
            }
        }

        public final int a() {
            return this.d;
        }

        public final void c(int i) {
            this.f6659b = i;
        }

        @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
        public void close() throws IOException {
        }

        public final void f(int i) {
            this.d = i;
        }

        public final void g(int i) {
            this.a = i;
        }

        @Override // f2.c0
        public d0 j() {
            return this.f.j();
        }

        public final void l(int i) {
            this.f6660e = i;
        }

        public final void m(int i) {
            this.c = i;
        }

        @Override // f2.c0
        public long u0(f2.f fVar, long j) throws IOException {
            kotlin.u.d.l.e(fVar, "sink");
            while (true) {
                int i = this.d;
                if (i != 0) {
                    long jU0 = this.f.u0(fVar, Math.min(j, i));
                    if (jU0 == -1) {
                        return -1L;
                    }
                    this.d -= (int) jU0;
                    return jU0;
                }
                this.f.e(this.f6660e);
                this.f6660e = 0;
                if ((this.f6659b & 4) != 0) {
                    return -1L;
                }
                b();
            }
        }
    }

    /* JADX INFO: compiled from: Http2Reader.kt */
    public interface c {
        void a();

        void b(boolean z, l lVar);

        void d(boolean z, int i, int i2, List<okhttp3.internal.http2.a> list);

        void g(int i, long j);

        void h(boolean z, int i, f2.h hVar, int i2) throws IOException;

        void i(boolean z, int i, int i2);

        void j(int i, int i2, int i3, boolean z);

        void k(int i, ErrorCode errorCode);

        void m(int i, int i2, List<okhttp3.internal.http2.a> list) throws IOException;

        void n(int i, ErrorCode errorCode, f2.i iVar);
    }

    static {
        Logger logger = Logger.getLogger(okhttp3.internal.http2.c.class.getName());
        kotlin.u.d.l.d(logger, "Logger.getLogger(Http2::class.java.name)");
        f6657e = logger;
    }

    public f(f2.h hVar, boolean z) {
        kotlin.u.d.l.e(hVar, "source");
        this.c = hVar;
        this.d = z;
        b bVar = new b(hVar);
        this.a = bVar;
        this.f6658b = new okhttp3.internal.http2.b.a(bVar, 4096, 0, 4, null);
    }

    private final void D(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            throw new IOException("TYPE_WINDOW_UPDATE length !=4: " + i);
        }
        long jD = okhttp3.k0.c.d(this.c.readInt(), 2147483647L);
        if (jD == 0) {
            throw new IOException("windowSizeIncrement was 0");
        }
        cVar.g(i3, jD);
    }

    private final void f(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_DATA streamId == 0");
        }
        boolean z = (i2 & 1) != 0;
        if ((i2 & 32) != 0) {
            throw new IOException("PROTOCOL_ERROR: FLAG_COMPRESSED without SETTINGS_COMPRESS_DATA");
        }
        int iB = (i2 & 8) != 0 ? okhttp3.k0.c.b(this.c.readByte(), 255) : 0;
        cVar.h(z, i3, this.c, f.b(i, i2, iB));
        this.c.e(iB);
    }

    private final void g(c cVar, int i, int i2, int i3) throws IOException {
        if (i < 8) {
            throw new IOException("TYPE_GOAWAY length < 8: " + i);
        }
        if (i3 != 0) {
            throw new IOException("TYPE_GOAWAY streamId != 0");
        }
        int i4 = this.c.readInt();
        int i5 = this.c.readInt();
        int i6 = i - 8;
        ErrorCode errorCodeA = ErrorCode.Companion.a(i5);
        if (errorCodeA == null) {
            throw new IOException("TYPE_GOAWAY unexpected error code: " + i5);
        }
        f2.i iVarO = f2.i.d;
        if (i6 > 0) {
            iVarO = this.c.o(i6);
        }
        cVar.n(i4, errorCodeA, iVarO);
    }

    private final List<okhttp3.internal.http2.a> l(int i, int i2, int i3, int i4) throws IOException {
        this.a.f(i);
        b bVar = this.a;
        bVar.g(bVar.a());
        this.a.l(i2);
        this.a.c(i3);
        this.a.m(i4);
        this.f6658b.k();
        return this.f6658b.e();
    }

    private final void m(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_HEADERS streamId == 0");
        }
        boolean z = (i2 & 1) != 0;
        int iB = (i2 & 8) != 0 ? okhttp3.k0.c.b(this.c.readByte(), 255) : 0;
        if ((i2 & 32) != 0) {
            s(cVar, i3);
            i -= 5;
        }
        cVar.d(z, i3, -1, l(f.b(i, i2, iB), iB, i2, i3));
    }

    private final void p(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 8) {
            throw new IOException("TYPE_PING length != 8: " + i);
        }
        if (i3 != 0) {
            throw new IOException("TYPE_PING streamId != 0");
        }
        cVar.i((i2 & 1) != 0, this.c.readInt(), this.c.readInt());
    }

    private final void s(c cVar, int i) throws IOException {
        int i2 = this.c.readInt();
        cVar.j(i, i2 & Integer.MAX_VALUE, okhttp3.k0.c.b(this.c.readByte(), 255) + 1, (i2 & ((int) 2147483648L)) != 0);
    }

    private final void w(c cVar, int i, int i2, int i3) throws IOException {
        if (i == 5) {
            if (i3 == 0) {
                throw new IOException("TYPE_PRIORITY streamId == 0");
            }
            s(cVar, i3);
        } else {
            throw new IOException("TYPE_PRIORITY length: " + i + " != 5");
        }
    }

    private final void x(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 == 0) {
            throw new IOException("PROTOCOL_ERROR: TYPE_PUSH_PROMISE streamId == 0");
        }
        int iB = (i2 & 8) != 0 ? okhttp3.k0.c.b(this.c.readByte(), 255) : 0;
        cVar.m(i3, this.c.readInt() & Integer.MAX_VALUE, l(f.b(i - 4, i2, iB), iB, i2, i3));
    }

    private final void y(c cVar, int i, int i2, int i3) throws IOException {
        if (i != 4) {
            throw new IOException("TYPE_RST_STREAM length: " + i + " != 4");
        }
        if (i3 == 0) {
            throw new IOException("TYPE_RST_STREAM streamId == 0");
        }
        int i4 = this.c.readInt();
        ErrorCode errorCodeA = ErrorCode.Companion.a(i4);
        if (errorCodeA != null) {
            cVar.k(i3, errorCodeA);
            return;
        }
        throw new IOException("TYPE_RST_STREAM unexpected error code: " + i4);
    }

    private final void z(c cVar, int i, int i2, int i3) throws IOException {
        if (i3 != 0) {
            throw new IOException("TYPE_SETTINGS streamId != 0");
        }
        if ((i2 & 1) != 0) {
            if (i != 0) {
                throw new IOException("FRAME_SIZE_ERROR ack frame should be empty!");
            }
            cVar.a();
            return;
        }
        if (i % 6 != 0) {
            throw new IOException("TYPE_SETTINGS length % 6 != 0: " + i);
        }
        l lVar = new l();
        kotlin.x.d dVarH = kotlin.x.i.h(kotlin.x.i.i(0, i), 6);
        int iA = dVarH.a();
        int iB = dVarH.b();
        int iD = dVarH.d();
        if (iD < 0 ? iA >= iB : iA <= iB) {
            while (true) {
                int iC = okhttp3.k0.c.c(this.c.readShort(), 65535);
                int i4 = this.c.readInt();
                if (iC != 2) {
                    if (iC == 3) {
                        iC = 4;
                    } else if (iC == 4) {
                        iC = 7;
                        if (i4 < 0) {
                            throw new IOException("PROTOCOL_ERROR SETTINGS_INITIAL_WINDOW_SIZE > 2^31 - 1");
                        }
                    } else if (iC == 5 && (i4 < 16384 || i4 > 16777215)) {
                        throw new IOException("PROTOCOL_ERROR SETTINGS_MAX_FRAME_SIZE: " + i4);
                    }
                } else if (i4 != 0 && i4 != 1) {
                    throw new IOException("PROTOCOL_ERROR SETTINGS_ENABLE_PUSH != 0 or 1");
                }
                lVar.h(iC, i4);
                if (iA != iB) {
                    iA += iD;
                }
            }
        }
        cVar.b(false, lVar);
    }

    public final boolean b(boolean z, c cVar) throws IOException {
        kotlin.u.d.l.e(cVar, "handler");
        try {
            this.c.C0(9L);
            int iG = okhttp3.k0.c.G(this.c);
            if (iG > 16384) {
                throw new IOException("FRAME_SIZE_ERROR: " + iG);
            }
            int iB = okhttp3.k0.c.b(this.c.readByte(), 255);
            int iB2 = okhttp3.k0.c.b(this.c.readByte(), 255);
            int i = this.c.readInt() & Integer.MAX_VALUE;
            if (f6657e.isLoggable(Level.FINE)) {
                f6657e.fine(okhttp3.internal.http2.c.f6635e.c(true, i, iG, iB, iB2));
            }
            if (z && iB != 4) {
                throw new IOException("Expected a SETTINGS frame but was " + okhttp3.internal.http2.c.f6635e.b(iB));
            }
            switch (iB) {
                case 0:
                    f(cVar, iG, iB2, i);
                    return true;
                case 1:
                    m(cVar, iG, iB2, i);
                    return true;
                case 2:
                    w(cVar, iG, iB2, i);
                    return true;
                case 3:
                    y(cVar, iG, iB2, i);
                    return true;
                case 4:
                    z(cVar, iG, iB2, i);
                    return true;
                case 5:
                    x(cVar, iG, iB2, i);
                    return true;
                case 6:
                    p(cVar, iG, iB2, i);
                    return true;
                case 7:
                    g(cVar, iG, iB2, i);
                    return true;
                case 8:
                    D(cVar, iG, iB2, i);
                    return true;
                default:
                    this.c.e(iG);
                    return true;
            }
        } catch (EOFException unused) {
            return false;
        }
    }

    public final void c(c cVar) throws IOException {
        kotlin.u.d.l.e(cVar, "handler");
        if (this.d) {
            if (!b(true, cVar)) {
                throw new IOException("Required SETTINGS preface not received");
            }
            return;
        }
        f2.i iVarO = this.c.o(okhttp3.internal.http2.c.a.v());
        if (f6657e.isLoggable(Level.FINE)) {
            f6657e.fine(okhttp3.k0.c.q("<< CONNECTION " + iVarO.k(), new Object[0]));
        }
        if (!kotlin.u.d.l.a(okhttp3.internal.http2.c.a, iVarO)) {
            throw new IOException("Expected a connection header but was " + iVarO.z());
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }
}
