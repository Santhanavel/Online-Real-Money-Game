package defpackage;

import com.amazon.identity.auth.device.AuthError;
import org.apache.http.HttpResponse;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
class h0 extends j0 {
    private static final String i = "h0";

    h0(HttpResponse httpResponse, String str, String str2) {
        super(httpResponse, str, str2);
        q1.i(i, "Creating OauthCodeForTokenResponse appId=" + str);
    }

    @Override // defpackage.j0
    public g1 p(JSONObject jSONObject) throws AuthError {
        g1 g1VarP = super.p(jSONObject);
        if (g1VarP != null) {
            return g1VarP;
        }
        throw new AuthError("JSON response did not contain an AccessAtzToken", AuthError.ERROR_TYPE.ERROR_JSON);
    }

    @Override // defpackage.j0
    boolean s(String str, String str2) {
        return false;
    }
}
