package kotlinx.coroutines.internal;

import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: Atomic.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a0 {
    public abstract d<?> a();

    public final boolean b(a0 a0Var) {
        d<?> dVarA;
        d<?> dVarA2 = a();
        return (dVarA2 == null || (dVarA = a0Var.a()) == null || dVarA2.f() >= dVarA.f()) ? false : true;
    }

    public abstract Object c(Object obj);

    public String toString() {
        return s0.a(this) + '@' + s0.b(this);
    }
}
