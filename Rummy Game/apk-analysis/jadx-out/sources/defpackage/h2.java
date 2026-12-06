package defpackage;

import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amazon.identity.auth.device.AuthError;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class h2 {
    private static final String a = "h2";

    h2() {
    }

    private Bundle b(Bundle bundle, String str, String str2) throws AuthError {
        if ("access_denied".equals(str) && !TextUtils.isEmpty(str2) && ("Access not permitted.".equals(str2) || "Access+not+permitted.".equals(str2))) {
            q1.a(a, "Cancel response due to access denied");
            bundle.putInt(ch$b.CAUSE_ID.f19a, 0);
            bundle.putString(ch$b.ON_CANCEL_TYPE.f19a, str);
            bundle.putString(ch$b.ON_CANCEL_DESCRIPTION.f19a, str2);
            return bundle;
        }
        AuthError.ERROR_TYPE error_type = AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE;
        if ("invalid_atn_token".equals(str)) {
            error_type = AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN;
        }
        throw new AuthError("Error=" + str + " error_description=" + str2, error_type);
    }

    private Bundle c(Bundle bundle, Map<String, String> map, String str, String[] strArr) {
        bundle.putString(PaymentConstants.CLIENT_ID_CAMEL, map.get(PaymentConstants.CLIENT_ID_CAMEL));
        bundle.putString("redirectUri", map.get("redirectUri"));
        bundle.putBoolean(ch$b.GET_AUTH_CODE.f19a, Boolean.valueOf(map.get(ch$b.GET_AUTH_CODE.f19a)).booleanValue());
        if (str != null) {
            bundle.putStringArray("scope", p2.b(str));
        } else {
            q1.a(a, "No scopes from OAuth2 response, using requested scopes");
            bundle.putStringArray("scope", strArr);
        }
        return bundle;
    }

    Bundle a(Uri uri, String[] strArr) throws AuthError {
        Bundle bundle = new Bundle();
        q1.b(a, "Received response from WebBroswer for OAuth2 flow", "response=" + uri.toString());
        bundle.putString("responseUrl", Base64.encodeToString(uri.toString().getBytes(), 0));
        String queryParameter = uri.getQueryParameter("code");
        bundle.putString("code", queryParameter);
        q1.b(a, "Code extracted from response", "code=" + queryParameter);
        String queryParameter2 = uri.getQueryParameter("error");
        if (!TextUtils.isEmpty(queryParameter2)) {
            b(bundle, queryParameter2, uri.getQueryParameter("error_description"));
            return bundle;
        }
        if (TextUtils.isEmpty(queryParameter)) {
            throw new AuthError("No code in OAuth2 response", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        c(bundle, new n0(uri).a(), uri.getQueryParameter("scope"), strArr);
        return bundle;
    }
}
