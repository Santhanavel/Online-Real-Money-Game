package okhttp3.k0.m;

import f2.a0;
import f2.i;
import f2.j;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Deflater;
import kotlin.u.d.l;

/* JADX INFO: compiled from: MessageDeflater.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class a implements Closeable {
    private final f2.f a = new f2.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Deflater f6736b;
    private final j c;
    private final boolean d;

    public a(boolean z) {
        this.d = z;
        Deflater deflater = new Deflater(-1, true);
        this.f6736b = deflater;
        this.c = new j((a0) this.a, deflater);
    }

    private final boolean b(f2.f fVar, i iVar) {
        return fVar.z(fVar.J0() - ((long) iVar.v()), iVar);
    }

    public final void a(f2.f fVar) throws IOException {
        l.e(fVar, "buffer");
        if (!(this.a.J0() == 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.d) {
            this.f6736b.reset();
        }
        this.c.e0(fVar, fVar.J0());
        this.c.flush();
        if (b(this.a, b.a)) {
            long jJ0 = this.a.J0() - ((long) 4);
            f2.f.a aVarN = f2.f.N(this.a, null, 1, null);
            try {
                aVarN.b(jJ0);
                kotlin.io.a.a(aVarN, null);
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    kotlin.io.a.a(aVarN, th);
                    throw th2;
                }
            }
        } else {
            this.a.Q0(0);
        }
        f2.f fVar2 = this.a;
        fVar.e0(fVar2, fVar2.J0());
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws Throwable {
        this.c.close();
    }
}
