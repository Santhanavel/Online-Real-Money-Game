package f2;

import java.io.EOFException;

/* JADX INFO: compiled from: Okio.kt */
/* JADX INFO: loaded from: classes4.dex */
final class e implements a0 {
    @Override // f2.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
    }

    @Override // f2.a0
    public void e0(f fVar, long j) throws EOFException {
        kotlin.u.d.l.e(fVar, "source");
        fVar.e(j);
    }

    @Override // f2.a0, java.io.Flushable
    public void flush() {
    }

    @Override // f2.a0
    public d0 j() {
        return d0.d;
    }
}
