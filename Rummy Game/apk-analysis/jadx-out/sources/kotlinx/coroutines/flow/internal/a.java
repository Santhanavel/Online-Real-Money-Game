package kotlinx.coroutines.flow.internal;

import java.util.Arrays;
import kotlinx.coroutines.flow.g0;
import kotlinx.coroutines.flow.internal.c;

/* JADX INFO: compiled from: AbstractSharedFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<S extends c<?>> {
    private S[] a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5918b;
    private int c;
    private x d;

    protected final S i() {
        S s;
        x xVar;
        synchronized (this) {
            S[] sArr = (S[]) o();
            if (sArr == null) {
                sArr = (S[]) l(2);
                this.a = sArr;
            } else if (n() >= sArr.length) {
                Object[] objArrCopyOf = Arrays.copyOf(sArr, sArr.length * 2);
                kotlin.u.d.l.d(objArrCopyOf, "copyOf(this, newSize)");
                this.a = (S[]) ((c[]) objArrCopyOf);
                sArr = (S[]) ((c[]) objArrCopyOf);
            }
            int i = this.c;
            do {
                s = sArr[i];
                if (s == null) {
                    s = (S) k();
                    sArr[i] = s;
                }
                i++;
                if (i >= sArr.length) {
                    i = 0;
                }
            } while (!s.a(this));
            this.c = i;
            this.f5918b = n() + 1;
            xVar = this.d;
        }
        if (xVar != null) {
            xVar.a0(1);
        }
        return s;
    }

    public final g0<Integer> j() {
        x xVar;
        synchronized (this) {
            xVar = this.d;
            if (xVar == null) {
                xVar = new x(n());
                this.d = xVar;
            }
        }
        return xVar;
    }

    protected abstract S k();

    protected abstract S[] l(int i);

    protected final void m(S s) {
        x xVar;
        int i;
        kotlin.t.d<kotlin.q>[] dVarArrB;
        synchronized (this) {
            this.f5918b = n() - 1;
            xVar = this.d;
            i = 0;
            if (n() == 0) {
                this.c = 0;
            }
            dVarArrB = s.b(this);
        }
        int length = dVarArrB.length;
        while (i < length) {
            kotlin.t.d<kotlin.q> dVar = dVarArrB[i];
            i++;
            if (dVar != null) {
                kotlin.l.a aVar = kotlin.l.a;
                kotlin.q qVar = kotlin.q.a;
                kotlin.l.a(qVar);
                dVar.resumeWith(qVar);
            }
        }
        if (xVar == null) {
            return;
        }
        xVar.a0(-1);
    }

    protected final int n() {
        return this.f5918b;
    }

    protected final S[] o() {
        return this.a;
    }
}
