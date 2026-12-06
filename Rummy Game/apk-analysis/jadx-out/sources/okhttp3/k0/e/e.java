package okhttp3.k0.e;

import f2.a0;
import f2.f;
import f2.k;
import java.io.EOFException;
import java.io.IOException;
import kotlin.q;
import kotlin.u.c.l;

/* JADX INFO: compiled from: FaultHidingSink.kt */
/* JADX INFO: loaded from: classes4.dex */
public class e extends k {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6696b;
    private final l<IOException, q> c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public e(a0 a0Var, l<? super IOException, q> lVar) {
        super(a0Var);
        kotlin.u.d.l.e(a0Var, "delegate");
        kotlin.u.d.l.e(lVar, "onException");
        this.c = lVar;
    }

    @Override // f2.k, f2.a0, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        if (this.f6696b) {
            return;
        }
        try {
            super.close();
        } catch (IOException e2) {
            this.f6696b = true;
            this.c.invoke(e2);
        }
    }

    @Override // f2.k, f2.a0
    public void e0(f fVar, long j) throws EOFException {
        kotlin.u.d.l.e(fVar, "source");
        if (this.f6696b) {
            fVar.e(j);
            return;
        }
        try {
            super.e0(fVar, j);
        } catch (IOException e2) {
            this.f6696b = true;
            this.c.invoke(e2);
        }
    }

    @Override // f2.k, f2.a0, java.io.Flushable
    public void flush() {
        if (this.f6696b) {
            return;
        }
        try {
            super.flush();
        } catch (IOException e2) {
            this.f6696b = true;
            this.c.invoke(e2);
        }
    }
}
