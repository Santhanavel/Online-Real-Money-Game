package kotlin.t;

import in.juspay.hypersdk.core.PaymentConstants;
import java.io.Serializable;
import kotlin.u.c.p;
import kotlin.u.d.l;

/* JADX INFO: compiled from: CoroutineContextImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h implements g, Serializable {
    public static final h a = new h();

    private h() {
    }

    @Override // kotlin.t.g
    public <R> R fold(R r, p<? super R, ? super g.b, ? extends R> pVar) {
        l.e(pVar, "operation");
        return r;
    }

    @Override // kotlin.t.g
    public <E extends g.b> E get(g.c<E> cVar) {
        l.e(cVar, "key");
        return null;
    }

    public int hashCode() {
        return 0;
    }

    @Override // kotlin.t.g
    public g minusKey(g.c<?> cVar) {
        l.e(cVar, "key");
        return this;
    }

    @Override // kotlin.t.g
    public g plus(g gVar) {
        l.e(gVar, PaymentConstants.LogCategory.CONTEXT);
        return gVar;
    }

    public String toString() {
        return "EmptyCoroutineContext";
    }
}
