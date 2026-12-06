package defpackage;

import android.content.Context;
import android.os.Bundle;
import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
public class p0 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String f6906b = "p0";
    protected o0 a = new o0();

    private static f1 b(ak[] akVarArr, Context context) {
        q1.i(f6906b, "Try finding a common access token for requested scopes");
        if (akVarArr == null || akVarArr.length == 0) {
            return null;
        }
        s sVarT = s.t(context);
        f1 f1Var = (f1) sVarT.r(akVarArr[0].n());
        if (f1Var == null) {
            return null;
        }
        for (int i = 1; i < akVarArr.length; i++) {
            ah ahVarR = sVarT.r(akVarArr[i].n());
            if (ahVarR == null || ahVarR.a() != f1Var.a()) {
                q1.i(f6906b, "Common access token not found!");
                return null;
            }
        }
        q1.b(f6906b, "Common access token found.", "accessAtzToken=" + f1Var);
        return f1Var;
    }

    private static g1 c(ak[] akVarArr, Context context) {
        q1.i(f6906b, "Try finding a common refresh token for requested scopes");
        if (akVarArr == null || akVarArr.length == 0) {
            return null;
        }
        s sVarT = s.t(context);
        g1 g1Var = (g1) sVarT.r(akVarArr[0].r());
        if (g1Var == null) {
            return null;
        }
        for (int i = 1; i < akVarArr.length; i++) {
            ah ahVarR = sVarT.r(akVarArr[i].r());
            if (ahVarR == null || ahVarR.a() != g1Var.a()) {
                q1.i(f6906b, "Common refresh token not found!");
                return null;
            }
        }
        q1.b(f6906b, "Common refresh token found.", "refreshAtzToken=" + g1Var);
        return g1Var;
    }

    private String d(g1 g1Var, String str, String[] strArr, f1 f1Var, Context context, ag agVar) throws AuthError, IOException {
        ah ahVar;
        g1 g1Var2 = g1Var;
        q1.b(f6906b, "Updating existing token", "token=" + f1Var);
        if (g1Var2 != null) {
            if (strArr != null) {
                try {
                    if (strArr.length != 0) {
                        ah[] ahVarArrC = this.a.c(g1Var2, strArr, context, agVar);
                        boolean z = false;
                        ahVar = ahVarArrC[0];
                        if (ahVarArrC[1] != null) {
                            q1.b(f6906b, "Refresh token", "token=" + g1Var2);
                            g(ahVarArrC[1], g1Var2, context);
                            g1Var2 = (g1) ahVarArrC[1];
                        }
                        if (ahVar != null) {
                            q1.b(f6906b, "Refreshed token", "token=" + f1Var);
                            if (f1Var != null) {
                                ahVar.e(f1Var.a());
                            } else {
                                z = true;
                            }
                            w.t(context).a();
                            if (!ahVar.h(context)) {
                                throw new IOException("Updating token failed unexpectedly!");
                            }
                            if (z) {
                                i(agVar.l(), strArr, context, (f1) ahVar, g1Var2, str);
                            }
                            q1.i(f6906b, "Update success!");
                        }
                    }
                } catch (Throwable th) {
                    k.f(context);
                    throw th;
                }
            }
            k.f(context);
            return null;
        }
        ahVar = null;
        k.f(context);
        if (ahVar != null) {
            return ahVar.q();
        }
        return null;
    }

    private void g(ah ahVar, ah ahVar2, Context context) throws IOException {
        ahVar.e(ahVar2.a());
        if (!ahVar.f(context)) {
            throw new IOException("Updating token failed unexpectedly!");
        }
    }

    private void h(Context context, ah ahVar) throws AuthError {
        if (ahVar.b(context) != -1) {
            return;
        }
        throw new AuthError("Unable to insert " + ahVar.v() + " token into db", AuthError.ERROR_TYPE.ERROR_DATA_STORAGE);
    }

    private void i(String str, String[] strArr, Context context, f1 f1Var, g1 g1Var, String str2) {
        String str3;
        String str4;
        ak[] akVarArrK = k(str2, str, strArr, context);
        for (ak akVar : akVarArrK) {
            if (akVar.a() == -1) {
                akVar.p(f1Var.a());
                akVar.t(g1Var.a());
                str3 = f6906b;
                str4 = "Inserting " + akVar + " : rowid=" + akVar.b(context);
            } else {
                ah ahVarE = f1Var.c(context).e(akVar.n());
                if (ahVarE != null) {
                    q1.b(f6906b, "Deleting old access token.", "accessAtzToken=" + ahVarE + " : " + ahVarE.i(context));
                }
                akVar.p(f1Var.a());
                ah ahVarE2 = g1Var.c(context).e(akVar.r());
                if (ahVarE2 != null) {
                    q1.b(f6906b, "Deleting old refresh token ", "refreshAtzToken=" + ahVarE2 + " : " + ahVarE2.i(context));
                }
                akVar.t(g1Var.a());
                str3 = f6906b;
                str4 = "Updating " + akVar + " : " + akVar.f(context);
            }
            q1.i(str3, str4);
        }
    }

    private boolean j(f1 f1Var, Bundle bundle) {
        return f1Var != null && f1Var.p(bundle != null ? bundle.getInt(ch$b.MINIMUM_TOKEN_LIFETIME.f19a, 300) : 300);
    }

    public Bundle a(String str, String str2, String str3, String[] strArr, String str4, Context context, ag agVar, Bundle bundle) throws AuthError, IOException {
        if (strArr == null || strArr.length == 0) {
            throw new AuthError("No scopes provided in parameters", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM);
        }
        q1.i(f6906b, "Vending new tokens from Code");
        ah[] ahVarArrD = this.a.d(str, str2, str3, strArr, str4, context, agVar);
        if (ahVarArrD == null) {
            throw new AuthError("No tokens returned", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        f1 f1Var = (f1) ahVarArrD[0];
        if (f1Var == null) {
            throw new AuthError("Access Atz token was null from server communication", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        h(context, f1Var);
        g1 g1Var = (g1) ahVarArrD[1];
        if (g1Var == null) {
            throw new AuthError("Refresh Atz token was null from server communication", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        }
        h(context, g1Var);
        i(agVar.l(), strArr, context, f1Var, g1Var, str4);
        Bundle bundle2 = new Bundle();
        bundle2.putString(ch$b.AUTHORIZE.f19a, "authorized");
        if (f1Var != null && bundle != null && bundle.getBoolean(ch$a.RETURN_ACCESS_TOKEN.f17a)) {
            bundle2.putString(ch$b.TOKEN.f19a, f1Var.q());
        }
        return bundle2;
    }

    public String e(String str, String[] strArr, Context context, Bundle bundle, ag agVar) throws AuthError, IOException {
        q1.b(f6906b, "Vending out token: appId=" + agVar.l() + ", scopes=" + Arrays.toString(strArr), "directedId=" + str);
        if (strArr == null || strArr.length == 0) {
            q1.i(f6906b, "Vend token - No scopes passed in");
        }
        ak[] akVarArrK = k(str, agVar.l(), strArr, context);
        f1 f1VarB = b(akVarArrK, context);
        g1 g1VarC = c(akVarArrK, context);
        if (!j(f1VarB, bundle)) {
            return d(g1VarC, str, strArr, f1VarB, context, agVar);
        }
        q1.i(f6906b, "Common token still has acceptable life, returning it back to caller");
        return f1VarB.q();
    }

    public List<ak> f(Context context) {
        return x.t(context).k();
    }

    public ak[] k(String str, String str2, String[] strArr, Context context) {
        int length = strArr.length;
        ak[] akVarArr = new ak[length];
        for (int i = 0; i < length; i++) {
            ak akVarS = x.t(context).s(strArr[i], str2, str);
            if (akVarS != null) {
                akVarArr[i] = akVarS;
            } else {
                q1.j(f6906b, "RequestedScope shouldn't be null!!!! - " + akVarS + ", but continuing anyway...");
                akVarArr[i] = new ak(strArr[i], str2, str);
            }
        }
        return akVarArr;
    }
}
