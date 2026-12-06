package kotlin.u.d;

import java.io.Serializable;

/* JADX INFO: compiled from: Lambda.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class m<R> implements h<R>, Serializable {
    private final int arity;

    public m(int i) {
        this.arity = i;
    }

    @Override // kotlin.u.d.h
    public int getArity() {
        return this.arity;
    }

    public String toString() {
        String strG = y.g(this);
        l.d(strG, "renderLambdaToString(this)");
        return strG;
    }
}
