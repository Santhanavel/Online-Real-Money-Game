package okhttp3.k0.m;

import f2.c0;
import f2.o;
import java.io.Closeable;
import java.io.IOException;
import java.util.zip.Inflater;
import kotlin.u.d.l;

/* JADX INFO: compiled from: MessageInflater.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class c implements Closeable {
    private final f2.f a = new f2.f();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Inflater f6737b;
    private final o c;
    private final boolean d;

    public c(boolean z) {
        this.d = z;
        Inflater inflater = new Inflater(true);
        this.f6737b = inflater;
        this.c = new o((c0) this.a, inflater);
    }

    public final void a(f2.f fVar) throws IOException {
        l.e(fVar, "buffer");
        if (!(this.a.J0() == 0)) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (this.d) {
            this.f6737b.reset();
        }
        this.a.g0(fVar);
        this.a.T0(65535);
        long bytesRead = this.f6737b.getBytesRead() + this.a.J0();
        do {
            this.c.a(fVar, Long.MAX_VALUE);
        } while (this.f6737b.getBytesRead() < bytesRead);
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.c.close();
    }
}
