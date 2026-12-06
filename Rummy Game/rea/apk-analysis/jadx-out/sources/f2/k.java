package f2;

import java.io.IOException;

/* JADX INFO: compiled from: ForwardingSink.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class k implements a0 {
    private final a0 a;

    public k(a0 a0Var) {
        kotlin.u.d.l.e(a0Var, "delegate");
        this.a = a0Var;
    }

    @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() throws IOException {
        this.a.close();
    }

    @Override // f2.a0
    public void e0(f fVar, long j) throws IOException {
        kotlin.u.d.l.e(fVar, "source");
        this.a.e0(fVar, j);
    }

    @Override // f2.a0, java.io.Flushable
    public void flush() throws IOException {
        this.a.flush();
    }

    @Override // f2.a0
    public d0 j() {
        return this.a.j();
    }

    public String toString() {
        return getClass().getSimpleName() + '(' + this.a + ')';
    }
}
