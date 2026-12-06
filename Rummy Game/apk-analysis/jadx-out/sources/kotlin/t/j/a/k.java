package kotlin.t.j.a;

import kotlin.u.d.l;
import kotlin.u.d.y;

/* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
/* JADX INFO: compiled from: ContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class k extends d implements kotlin.u.d.h<Object> {
    private final int a;

    public k(int i, kotlin.t.d<Object> dVar) {
        super(dVar);
        this.a = i;
    }

    @Override // kotlin.u.d.h
    public int getArity() {
        return this.a;
    }

    @Override // kotlin.t.j.a.a
    public String toString() {
        if (getCompletion() != null) {
            return super.toString();
        }
        String strF = y.f(this);
        l.d(strF, "renderLambdaToString(this)");
        return strF;
    }
}
