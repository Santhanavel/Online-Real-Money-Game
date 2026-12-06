package defpackage;

import android.content.Context;
import com.amazon.identity.auth.device.AuthError;
import java.util.ArrayList;
import java.util.List;
import org.apache.http.HttpResponse;
import org.apache.http.message.BasicNameValuePair;

/* JADX INFO: loaded from: classes2.dex */
class f0 extends b0<h0> {
    private static final String s = "f0";
    private final String o;
    private final String p;
    private final String q;
    private final String r;

    f0(String str, String str2, String str3, String str4, ag agVar, Context context) throws AuthError {
        super(context, agVar);
        this.o = str;
        this.p = str3;
        this.q = str4;
        this.r = str2;
    }

    @Override // defpackage.b0
    protected List<BasicNameValuePair> A() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new BasicNameValuePair("code", this.o));
        arrayList.add(new BasicNameValuePair("redirect_uri", this.p));
        arrayList.add(new BasicNameValuePair("code_verifier", this.r));
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // defpackage.d0
    /* JADX INFO: renamed from: C, reason: merged with bridge method [inline-methods] */
    public h0 c(HttpResponse httpResponse) {
        return new h0(httpResponse, B(), this.q);
    }

    @Override // defpackage.d0
    protected void m() {
        q1.b(s, "Executing OAuth Code for Token Exchange. redirectUri=" + this.p + " appId=" + B(), "code=" + this.o);
    }

    @Override // defpackage.b0
    public String z() {
        return "authorization_code";
    }
}
