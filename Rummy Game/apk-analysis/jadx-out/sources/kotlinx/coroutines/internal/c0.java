package kotlinx.coroutines.internal;

import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Scopes.kt */
/* JADX INFO: loaded from: classes3.dex */
public class c0<T> extends kotlinx.coroutines.a<T> implements kotlin.t.j.a.e {
    public final kotlin.t.d<T> c;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(kotlin.t.g gVar, kotlin.t.d<? super T> dVar) {
        super(gVar, true, true);
        this.c = dVar;
    }

    @Override // kotlinx.coroutines.g2
    protected void K(Object obj) {
        j.c(kotlin.coroutines.intrinsics.b.c(this.c), kotlinx.coroutines.e0.a(obj, this.c), null, 2, null);
    }

    @Override // kotlinx.coroutines.a
    protected void M0(Object obj) {
        kotlin.t.d<T> dVar = this.c;
        dVar.resumeWith(kotlinx.coroutines.e0.a(obj, dVar));
    }

    public final z1 Q0() {
        kotlinx.coroutines.t tVarF0 = f0();
        if (tVarF0 == null) {
            return null;
        }
        return tVarF0.getParent();
    }

    @Override // kotlin.t.j.a.e
    public final kotlin.t.j.a.e getCallerFrame() {
        kotlin.t.d<T> dVar = this.c;
        if (dVar instanceof kotlin.t.j.a.e) {
            return (kotlin.t.j.a.e) dVar;
        }
        return null;
    }

    @Override // kotlin.t.j.a.e
    public final StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlinx.coroutines.g2
    protected final boolean k0() {
        return true;
    }
}
