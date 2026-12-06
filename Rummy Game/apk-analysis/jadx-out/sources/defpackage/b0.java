package defpackage;

import android.content.Context;
import com.amazon.identity.auth.device.AuthError;
import defpackage.k0;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.Header;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: classes2.dex */
public abstract class b0<T extends k0> extends d0<T> {
    private final String m;
    private final String n;

    public b0(Context context, ag agVar) throws AuthError {
        super(context, agVar);
        if (agVar == null) {
            throw new AuthError("Appinfo can not be null to make an OAuthTokenRequest", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
        }
        this.m = agVar.l();
        this.n = agVar.y();
    }

    protected abstract List<BasicNameValuePair> A();

    protected String B() {
        return this.m;
    }

    @Override // defpackage.d0
    protected String d() {
        return "/auth/o2/token";
    }

    @Override // defpackage.d0
    protected List<Header> e() {
        return new ArrayList();
    }

    @Override // defpackage.d0
    protected List<BasicNameValuePair> l() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("grant_type", z()));
        arrayList.add(new BasicNameValuePair(PaymentConstants.CLIENT_ID, this.n));
        List<BasicNameValuePair> listA = A();
        if (listA != null) {
            arrayList.addAll(listA);
        }
        return arrayList;
    }

    protected abstract String z();
}
