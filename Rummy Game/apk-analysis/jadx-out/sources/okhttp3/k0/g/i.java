package okhttp3.k0.g;

import in.juspay.hypersdk.core.PaymentConstants;
import java.net.Proxy;
import kotlin.u.d.l;
import okhttp3.d0;
import okhttp3.x;

/* JADX INFO: compiled from: RequestLine.kt */
/* JADX INFO: loaded from: classes4.dex */
public final class i {
    public static final i a = new i();

    private i() {
    }

    private final boolean b(d0 d0Var, Proxy.Type type) {
        return !d0Var.g() && type == Proxy.Type.HTTP;
    }

    public final String a(d0 d0Var, Proxy.Type type) {
        l.e(d0Var, "request");
        l.e(type, "proxyType");
        StringBuilder sb = new StringBuilder();
        sb.append(d0Var.h());
        sb.append(' ');
        if (a.b(d0Var, type)) {
            sb.append(d0Var.l());
        } else {
            sb.append(a.c(d0Var.l()));
        }
        sb.append(" HTTP/1.1");
        String string = sb.toString();
        l.d(string, "StringBuilder().apply(builderAction).toString()");
        return string;
    }

    public final String c(x xVar) {
        l.e(xVar, PaymentConstants.URL);
        String strD = xVar.d();
        String strF = xVar.f();
        if (strF == null) {
            return strD;
        }
        return strD + '?' + strF;
    }
}
