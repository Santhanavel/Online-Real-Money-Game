package kotlinx.coroutines.internal;

import kotlinx.coroutines.w2;

/* JADX INFO: compiled from: ThreadContext.kt */
/* JADX INFO: loaded from: classes3.dex */
final class l0 {
    public final kotlin.t.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object[] f6012b;
    private final w2<Object>[] c;
    private int d;

    public l0(kotlin.t.g gVar, int i) {
        this.a = gVar;
        this.f6012b = new Object[i];
        this.c = new w2[i];
    }

    public final void a(w2<?> w2Var, Object obj) {
        Object[] objArr = this.f6012b;
        int i = this.d;
        objArr[i] = obj;
        w2<Object>[] w2VarArr = this.c;
        this.d = i + 1;
        w2VarArr[i] = w2Var;
    }

    public final void b(kotlin.t.g gVar) {
        int length = this.c.length - 1;
        if (length < 0) {
            return;
        }
        while (true) {
            int i = length - 1;
            w2<Object> w2Var = this.c[length];
            kotlin.u.d.l.c(w2Var);
            w2Var.z(gVar, this.f6012b[length]);
            if (i < 0) {
                return;
            } else {
                length = i;
            }
        }
    }
}
