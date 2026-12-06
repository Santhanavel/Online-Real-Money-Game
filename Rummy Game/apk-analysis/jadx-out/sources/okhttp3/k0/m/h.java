package okhttp3.k0.m;

import f2.i;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Closeable;
import java.io.IOException;
import java.util.Random;
import kotlin.u.d.l;

/* JADX INFO: compiled from: WebSocketWriter.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class h implements Closeable {
    private final f2.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final f2.f f6753b;
    private boolean c;
    private a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final byte[] f6754e;
    private final f2.f.a f;
    private final boolean g;
    private final f2.g h;
    private final Random i;
    private final boolean j;
    private final boolean k;
    private final long l;

    public h(boolean z, f2.g gVar, Random random, boolean z2, boolean z3, long j) {
        l.e(gVar, "sink");
        l.e(random, "random");
        this.g = z;
        this.h = gVar;
        this.i = random;
        this.j = z2;
        this.k = z3;
        this.l = j;
        this.a = new f2.f();
        this.f6753b = this.h.i();
        this.f6754e = this.g ? new byte[4] : null;
        this.f = this.g ? new f2.f.a() : null;
    }

    private final void b(int i, i iVar) throws IOException {
        if (this.c) {
            throw new IOException("closed");
        }
        int iV = iVar.v();
        if (!(((long) iV) <= 125)) {
            throw new IllegalArgumentException("Payload size must be less than or equal to 125".toString());
        }
        this.f6753b.Q0(i | 128);
        if (this.g) {
            this.f6753b.Q0(iV | 128);
            Random random = this.i;
            byte[] bArr = this.f6754e;
            l.c(bArr);
            random.nextBytes(bArr);
            this.f6753b.O0(this.f6754e);
            if (iV > 0) {
                long jJ0 = this.f6753b.J0();
                this.f6753b.N0(iVar);
                f2.f fVar = this.f6753b;
                f2.f.a aVar = this.f;
                l.c(aVar);
                fVar.J(aVar);
                this.f.c(jJ0);
                f.a.b(this.f, this.f6754e);
                this.f.close();
            }
        } else {
            this.f6753b.Q0(iV);
            this.f6753b.N0(iVar);
        }
        this.h.flush();
    }

    public final void a(int i, i iVar) throws IOException {
        i iVarW = i.d;
        if (i != 0 || iVar != null) {
            if (i != 0) {
                f.a.c(i);
            }
            f2.f fVar = new f2.f();
            fVar.V0(i);
            if (iVar != null) {
                fVar.N0(iVar);
            }
            iVarW = fVar.W();
        }
        try {
            b(8, iVarW);
        } finally {
            this.c = true;
        }
    }

    public final void c(int i, i iVar) throws IOException {
        l.e(iVar, Labels.Device.DATA);
        if (this.c) {
            throw new IOException("closed");
        }
        this.a.N0(iVar);
        int i2 = i | 128;
        if (this.j && iVar.v() >= this.l) {
            a aVar = this.d;
            if (aVar == null) {
                aVar = new a(this.k);
                this.d = aVar;
            }
            aVar.a(this.a);
            i2 |= 64;
        }
        long jJ0 = this.a.J0();
        this.f6753b.Q0(i2);
        int i3 = this.g ? 128 : 0;
        if (jJ0 <= 125) {
            this.f6753b.Q0(((int) jJ0) | i3);
        } else if (jJ0 <= 65535) {
            this.f6753b.Q0(i3 | 126);
            this.f6753b.V0((int) jJ0);
        } else {
            this.f6753b.Q0(i3 | 127);
            this.f6753b.U0(jJ0);
        }
        if (this.g) {
            Random random = this.i;
            byte[] bArr = this.f6754e;
            l.c(bArr);
            random.nextBytes(bArr);
            this.f6753b.O0(this.f6754e);
            if (jJ0 > 0) {
                f2.f fVar = this.a;
                f2.f.a aVar2 = this.f;
                l.c(aVar2);
                fVar.J(aVar2);
                this.f.c(0L);
                f.a.b(this.f, this.f6754e);
                this.f.close();
            }
        }
        this.f6753b.e0(this.a, jJ0);
        this.h.q();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        a aVar = this.d;
        if (aVar != null) {
            aVar.close();
        }
    }

    public final void f(i iVar) throws IOException {
        l.e(iVar, PaymentConstants.PAYLOAD);
        b(9, iVar);
    }

    public final void g(i iVar) throws IOException {
        l.e(iVar, PaymentConstants.PAYLOAD);
        b(10, iVar);
    }
}
