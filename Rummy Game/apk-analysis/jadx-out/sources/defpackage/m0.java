package defpackage;

import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import org.apache.http.HttpResponse;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class m0 extends a0 {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f6540e = "m0";
    private JSONObject d;

    public m0(HttpResponse httpResponse) {
        super(httpResponse);
    }

    private boolean o(String str) {
        return "insufficient_scope".equals(str);
    }

    private boolean p(String str, String str2) {
        return "invalid_token".equals(str) || ("invalid_request".equals(str) && !TextUtils.isEmpty(str2) && str2.contains("access_token"));
    }

    @Override // defpackage.a0
    public String c() {
        return "3.0.1";
    }

    @Override // defpackage.a0
    protected JSONObject g(JSONObject jSONObject) throws JSONException {
        return jSONObject;
    }

    @Override // defpackage.a0
    protected void m(JSONObject jSONObject) throws JSONException, AuthError, IOException {
        this.d = jSONObject;
    }

    @Override // defpackage.a0
    protected void n(JSONObject jSONObject) throws JSONException, AuthError {
        try {
            String string = jSONObject.getString("error");
            if (TextUtils.isEmpty(string)) {
                return;
            }
            String string2 = jSONObject.getString("error_description");
            if (o(string)) {
                q1.b(f6540e, "Insufficient scope in token in exchange.", "info=" + jSONObject);
                throw new AuthError("Profile request not valid for authorized scopes", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
            }
            if (p(string, string2)) {
                q1.b(f6540e, "Invalid Token in exchange.", "info=" + jSONObject);
                throw new AuthError("Invalid Token in exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN);
            }
            q1.b(f6540e, "Server error doing authorization exchange.", "info=" + jSONObject);
            throw new AuthError("Server error doing authorization exchange. " + jSONObject, AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        } catch (JSONException unused) {
            if (TextUtils.isEmpty(null)) {
                return;
            }
            throw new AuthError("Server Error : " + ((String) null), AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
    }

    public JSONObject q() {
        return this.d;
    }
}
