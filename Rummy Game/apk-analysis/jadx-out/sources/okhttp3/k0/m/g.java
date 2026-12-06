package okhttp3.k0.m;

import f2.i;
import java.io.Closeable;
import java.io.IOException;
import java.net.ProtocolException;
import java.util.concurrent.TimeUnit;
import kotlin.u.d.l;

/* JADX INFO: compiled from: WebSocketReader.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class g implements Closeable {
    private boolean a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f6751b;
    private long c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6752e;
    private boolean f;
    private final f2.f g;
    private final f2.f h;
    private c i;
    private final byte[] j;
    private final f2.f.a k;
    private final boolean l;
    private final f2.h m;
    private final a n;
    private final boolean o;
    private final boolean p;

    /* JADX INFO: compiled from: WebSocketReader.kt */
    public interface a {
        void c(i iVar) throws IOException;

        void d(String str) throws IOException;

        void e(i iVar);

        void g(i iVar);

        void h(int i, String str);
    }

    public g(boolean z, f2.h hVar, a aVar, boolean z2, boolean z3) {
        l.e(hVar, "source");
        l.e(aVar, "frameCallback");
        this.l = z;
        this.m = hVar;
        this.n = aVar;
        this.o = z2;
        this.p = z3;
        this.g = new f2.f();
        this.h = new f2.f();
        this.j = this.l ? null : new byte[4];
        this.k = this.l ? null : new f2.f.a();
    }

    private final void b() throws IOException {
        String strZ0;
        long j = this.c;
        if (j > 0) {
            this.m.P(this.g, j);
            if (!this.l) {
                f2.f fVar = this.g;
                f2.f.a aVar = this.k;
                l.c(aVar);
                fVar.J(aVar);
                this.k.c(0L);
                f fVar2 = f.a;
                f2.f.a aVar2 = this.k;
                byte[] bArr = this.j;
                l.c(bArr);
                fVar2.b(aVar2, bArr);
                this.k.close();
            }
        }
        switch (this.f6751b) {
            case 8:
                short s = 1005;
                long jJ0 = this.g.J0();
                if (jJ0 == 1) {
                    throw new ProtocolException("Malformed close payload length of 1.");
                }
                if (jJ0 != 0) {
                    s = this.g.readShort();
                    strZ0 = this.g.z0();
                    String strA = f.a.a(s);
                    if (strA != null) {
                        throw new ProtocolException(strA);
                    }
                } else {
                    strZ0 = "";
                }
                this.n.h(s, strZ0);
                this.a = true;
                return;
            case 9:
                this.n.e(this.g.W());
                return;
            case 10:
                this.n.g(this.g.W());
                return;
            default:
                throw new ProtocolException("Unknown control opcode: " + okhttp3.k0.c.M(this.f6751b));
        }
    }

    private final void c() throws IOException {
        boolean z;
        if (this.a) {
            throw new IOException("closed");
        }
        long jH = this.m.j().h();
        this.m.j().b();
        try {
            int iB = okhttp3.k0.c.b(this.m.readByte(), 255);
            this.m.j().g(jH, TimeUnit.NANOSECONDS);
            this.f6751b = iB & 15;
            this.d = (iB & 128) != 0;
            boolean z2 = (iB & 8) != 0;
            this.f6752e = z2;
            if (z2 && !this.d) {
                throw new ProtocolException("Control frames must be final.");
            }
            boolean z3 = (iB & 64) != 0;
            int i = this.f6751b;
            if (i == 1 || i == 2) {
                if (!z3) {
                    z = false;
                } else {
                    if (!this.o) {
                        throw new ProtocolException("Unexpected rsv1 flag");
                    }
                    z = true;
                }
                this.f = z;
            } else if (z3) {
                throw new ProtocolException("Unexpected rsv1 flag");
            }
            if ((iB & 32) != 0) {
                throw new ProtocolException("Unexpected rsv2 flag");
            }
            if ((iB & 16) != 0) {
                throw new ProtocolException("Unexpected rsv3 flag");
            }
            int iB2 = okhttp3.k0.c.b(this.m.readByte(), 255);
            boolean z4 = (iB2 & 128) != 0;
            if (z4 == this.l) {
                throw new ProtocolException(this.l ? "Server-sent frames must not be masked." : "Client-sent frames must be masked.");
            }
            long j = iB2 & 127;
            this.c = j;
            if (j == 126) {
                this.c = okhttp3.k0.c.c(this.m.readShort(), 65535);
            } else if (j == 127) {
                long j2 = this.m.readLong();
                this.c = j2;
                if (j2 < 0) {
                    throw new ProtocolException("Frame length 0x" + okhttp3.k0.c.N(this.c) + " > 0x7FFFFFFFFFFFFFFF");
                }
            }
            if (this.f6752e && this.c > 125) {
                throw new ProtocolException("Control frame must be less than 125B.");
            }
            if (z4) {
                f2.h hVar = this.m;
                byte[] bArr = this.j;
                l.c(bArr);
                hVar.readFully(bArr);
            }
        } catch (Throwable th) {
            this.m.j().g(jH, TimeUnit.NANOSECONDS);
            throw th;
        }
    }

    private final void f() throws IOException {
        while (!this.a) {
            long j = this.c;
            if (j > 0) {
                this.m.P(this.h, j);
                if (!this.l) {
                    f2.f fVar = this.h;
                    f2.f.a aVar = this.k;
                    l.c(aVar);
                    fVar.J(aVar);
                    this.k.c(this.h.J0() - this.c);
                    f fVar2 = f.a;
                    f2.f.a aVar2 = this.k;
                    byte[] bArr = this.j;
                    l.c(bArr);
                    fVar2.b(aVar2, bArr);
                    this.k.close();
                }
            }
            if (this.d) {
                return;
            }
            l();
            if (this.f6751b != 0) {
                throw new ProtocolException("Expected continuation opcode. Got: " + okhttp3.k0.c.M(this.f6751b));
            }
        }
        throw new IOException("closed");
    }

    private final void g() throws IOException {
        int i = this.f6751b;
        if (i != 1 && i != 2) {
            throw new ProtocolException("Unknown opcode: " + okhttp3.k0.c.M(i));
        }
        f();
        if (this.f) {
            c cVar = this.i;
            if (cVar == null) {
                cVar = new c(this.p);
                this.i = cVar;
            }
            cVar.a(this.h);
        }
        if (i == 1) {
            this.n.d(this.h.z0());
        } else {
            this.n.c(this.h.W());
        }
    }

    private final void l() throws IOException {
        while (!this.a) {
            c();
            if (!this.f6752e) {
                return;
            } else {
                b();
            }
        }
    }

    public final void a() throws IOException {
        c();
        if (this.f6752e) {
            b();
        } else {
            g();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        c cVar = this.i;
        if (cVar != null) {
            cVar.close();
        }
    }
}
