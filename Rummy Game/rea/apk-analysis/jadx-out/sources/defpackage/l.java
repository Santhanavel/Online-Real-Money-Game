package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.os.RemoteException;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import java.util.Arrays;

/* JADX INFO: loaded from: classes2.dex */
public final class l {
    private static final String a = "l";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static p0 f6056b = new p0();

    static class a extends j1<String> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String[] f6057b;
        final /* synthetic */ String c;

        a(String[] strArr, String str) {
            this.f6057b = strArr;
            this.c = str;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // defpackage.j1
        /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
        public String b(Context context, a2 a2Var) throws AuthError, RemoteException {
            return l.e(context, this.f6057b, this.c, a2Var);
        }
    }

    private static String a(Context context, String str, String[] strArr) throws AuthError {
        return new a(strArr, str).a(context, new k());
    }

    public static String b(Context context, String str, String[] strArr, ag agVar, Bundle bundle) throws AuthError {
        try {
            String strE = f6056b.e(null, strArr, context, bundle, agVar);
            if (strE == null) {
                strE = a(context, str, strArr);
            }
            q1.b(a, "GetToken", " appid=" + agVar.l() + " atzToken=" + strE);
            return strE;
        } catch (IOException e2) {
            q1.e(a, e2.getMessage(), e2);
            throw new AuthError("Error communicating with server", e2, AuthError.ERROR_TYPE.ERROR_IO);
        }
    }

    public static void d(Context context, String str, String str2, String[] strArr, com.amazon.identity.auth.device.c.a aVar, z1 z1Var, Bundle bundle) throws AuthError {
        q1.i(a, "clientId=" + str2 + "GetToken pkg=" + str + " scopes=" + Arrays.toString(strArr));
        ag agVarA = z1Var.a(str, context);
        if (agVarA != null) {
            try {
                String strB = b(context, str, strArr, agVarA, bundle);
                aVar.onSuccess(strB == null ? new Bundle() : z0.a(ch$b.TOKEN.f19a, strB));
                return;
            } catch (AuthError e2) {
                aVar.b(e2);
                return;
            }
        }
        q1.h(a, "appInfo is null for " + str);
        aVar.b(new AuthError("APIKey info is unavailable for " + str, null, AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static String e(Context context, String[] strArr, String str, a2 a2Var) throws AuthError, RemoteException {
        v.f(context);
        w.t(context).a();
        Bundle bundleK = a2Var.K(null, str, strArr);
        if (bundleK != null) {
            bundleK.setClassLoader(context.getClassLoader());
            String string = bundleK.getString("accessAtzToken");
            if (!TextUtils.isEmpty(string)) {
                return string;
            }
            AuthError authError = (AuthError) bundleK.getParcelable("AUTH_ERROR_EXECEPTION");
            if (authError == null) {
                q1.i(a, "No results from service");
            } else {
                if (AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN != authError.m()) {
                    q1.i(a, "AuthError from service " + authError.getMessage());
                    k.k(context);
                    throw authError;
                }
                q1.h(a, "Invalid token. Cleaning up.");
                w.t(context).a();
            }
        }
        return null;
    }
}
