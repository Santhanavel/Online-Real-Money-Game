package f2;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingSource.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class l implements c0 {
    private final c0 a;

    public l(c0 c0Var) {
        kotlin.u.d.l.e(c0Var, "delegate");
        this.a = c0Var;
    }

    public final c0 a() {
        return this.a;
    }

    @Override // f2.c0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // f2.c0
    public d0 j() {
        return this.a.j();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.a + ')';
    }

    @Override // f2.c0
    public long u0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "sink");
        return this.a.u0(fVar, j);
    }
}
