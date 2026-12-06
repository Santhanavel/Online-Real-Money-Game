package kotlinx.coroutines;

/* JADX INFO: compiled from: MainCoroutineDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k2 extends i0 {
    @Override // kotlinx.coroutines.i0
    public i0 Y(int i) {
        kotlinx.coroutines.internal.p.a(i);
        return this;
    }

    public abstract k2 a0();

    protected final String i0() {
        k2 k2VarA0;
        k2 k2VarC = d1.c();
        if (this == k2VarC) {
            return "Dispatchers.Main";
        }
        try {
            k2VarA0 = k2VarC.a0();
        } catch (UnsupportedOperationException unused) {
            k2VarA0 = null;
        }
        if (this == k2VarA0) {
            return "Dispatchers.Main.immediate";
        }
        return null;
    }

    @Override // kotlinx.coroutines.i0
    public String toString() {
        String strI0 = i0();
        if (strI0 != null) {
            return strI0;
        }
        return s0.a(this) + '@' + s0.b(this);
    }
}
