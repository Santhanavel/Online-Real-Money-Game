package defpackage;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import java.util.Arrays;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class o0 {
    private static final String a = "o0";

    private static void b(Context context) throws IOException {
        ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
        if (connectivityManager == null || connectivityManager.getActiveNetworkInfo() == null) {
            throw new IOException("Network is unavailable");
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public JSONObject a(Context context, String str, Bundle bundle, ag agVar) throws AuthError, IOException {
        b(context);
        m0 m0Var = (m0) new l0(bundle, str, context, agVar).b();
        m0Var.h();
        return m0Var.q();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ah[] c(g1 g1Var, String[] strArr, Context context, ag agVar) throws AuthError, IOException {
        q1.i(a, "getAuthorizationTokens : appId=" + agVar.l() + ", scopes=" + Arrays.toString(strArr));
        b(context);
        try {
            j0 j0Var = (j0) new i0(context, g1Var, agVar).b();
            j0Var.h();
            return j0Var.t();
        } catch (AuthError e2) {
            if (AuthError.ERROR_TYPE.ERROR_INVALID_GRANT.equals(e2.m())) {
                q1.h(a, "Invalid grant request given to the server. Cleaning up local state");
                v.f(context);
            }
            throw e2;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ah[] d(String str, String str2, String str3, String[] strArr, String str4, Context context, ag agVar) throws AuthError, IOException {
        q1.i(a, "getTokensFromCode : appId=" + agVar.l() + ", scopes=" + Arrays.toString(strArr));
        b(context);
        h0 h0Var = (h0) new f0(str, str2, str3, str4, agVar, context).b();
        h0Var.h();
        return h0Var.t();
    }
}
