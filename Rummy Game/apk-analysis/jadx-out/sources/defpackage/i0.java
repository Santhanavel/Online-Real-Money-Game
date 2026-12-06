package defpackage;

import android.content.Context;
import com.amazon.identity.auth.device.AuthError;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpResponse;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: classes2.dex */
class i0 extends b0<j0> {
    private static final String p = "i0";
    private final g1 o;

    i0(Context context, g1 g1Var, ag agVar) throws AuthError {
        super(context, agVar);
        this.o = g1Var;
    }

    @Override // defpackage.b0
    protected List<BasicNameValuePair> A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("refresh_token", this.o.toString()));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.d0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public j0 c(HttpResponse httpResponse) {
        return new j0(httpResponse, B(), null);
    }

    @Override // defpackage.d0
    protected void m() {
        q1.b(p, "Executing OAuth access token exchange. appId=" + B(), "refreshAtzToken=" + this.o.toString());
    }

    @Override // defpackage.b0
    public String z() {
        return "refresh_token";
    }
}
