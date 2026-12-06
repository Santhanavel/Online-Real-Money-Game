package okhttp3;

import in.juspay.hypersdk.core.PaymentConstants;
import java.util.List;

/* JADX INFO: compiled from: CookieJar.kt */
/* JADX INFO: loaded from: classes4.dex */
final class o implements p {
    @Override // okhttp3.p
    public void a(x xVar, List<n> list) {
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
        kotlin.u.d.l.e(list, "cookies");
    }

    @Override // okhttp3.p
    public List<n> c(x xVar) {
        kotlin.u.d.l.e(xVar, PaymentConstants.URL);
        return kotlin.collections.o.i();
    }
}
