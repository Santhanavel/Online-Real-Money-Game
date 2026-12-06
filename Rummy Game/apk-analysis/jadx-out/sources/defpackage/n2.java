package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import com.amazon.identity.auth.device.AuthError;
import java.io.IOException;
import java.util.Iterator;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n2 {
    private static final String a = "n2";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static o0 f6548b = new o0();

    static class a implements com.amazon.identity.auth.device.c.a {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Bundle f6549b;
        final /* synthetic */ com.amazon.identity.auth.device.c.a c;
        final /* synthetic */ ag d;

        a(Context context, Bundle bundle, com.amazon.identity.auth.device.c.a aVar, ag agVar) {
            this.a = context;
            this.f6549b = bundle;
            this.c = aVar;
            this.d = agVar;
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: c */
        public void b(AuthError authError) {
            this.c.b(authError);
        }

        @Override // com.amazon.identity.auth.device.a.a
        /* JADX INFO: renamed from: d */
        public void onSuccess(Bundle bundle) {
            com.amazon.identity.auth.device.c.a aVar;
            AuthError authError;
            String string = bundle.getString(ch$b.TOKEN.f19a);
            if (TextUtils.isEmpty(string)) {
                w.t(this.a).a();
                q1.h(n2.a, "Not authorized for getProfile");
                if (n2.o(this.f6549b)) {
                    this.c.b(new AuthError("Profile request not valid for authorized scopes", AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM));
                    return;
                } else {
                    this.c.onSuccess(n2.k(null));
                    return;
                }
            }
            Bundle bundleJ = n2.j(this.a, this.d.l());
            if (bundleJ != null) {
                q1.b(n2.a, "Returning local profile information", bundleJ.toString());
                this.c.onSuccess(n2.k(bundleJ));
                return;
            }
            try {
                JSONObject jSONObjectM = n2.m(this.a, string, this.f6549b, this.d);
                q1.a(n2.a, "Returning remote profile information");
                this.c.onSuccess(n2.k(n2.l(jSONObjectM)));
                n2.n(this.a, this.d.l(), jSONObjectM);
            } catch (AuthError e2) {
                if (AuthError.ERROR_TYPE.ERROR_BAD_API_PARAM.equals(e2.m())) {
                    q1.h(n2.a, e2.getMessage());
                    if (!n2.o(this.f6549b)) {
                        this.c.onSuccess(n2.k(null));
                        return;
                    }
                } else if (AuthError.ERROR_TYPE.ERROR_INVALID_TOKEN.equals(e2.m())) {
                    q1.h(n2.a, "Invalid token sent to the server. Cleaning up local state");
                    v.f(this.a);
                } else {
                    q1.h(n2.a, e2.getMessage());
                }
                this.c.b(e2);
            } catch (IOException e3) {
                q1.e(n2.a, e3.getMessage(), e3);
                aVar = this.c;
                authError = new AuthError(e3.getMessage(), AuthError.ERROR_TYPE.ERROR_IO);
                aVar.b(authError);
            } catch (JSONException e4) {
                q1.e(n2.a, e4.getMessage(), e4);
                aVar = this.c;
                authError = new AuthError(e4.getMessage(), AuthError.ERROR_TYPE.ERROR_JSON);
                aVar.b(authError);
            }
        }
    }

    public static void f(Context context, String str, Bundle bundle, com.amazon.identity.auth.device.c.a aVar) {
        ag agVarA = new z1().a(str, context);
        if (agVarA == null) {
            aVar.b(new AuthError("App info is null", AuthError.ERROR_TYPE.ERROR_ACCESS_DENIED));
            return;
        }
        try {
            l.d(context, str, agVarA.y(), i(context, agVarA), new a(context, bundle, aVar, agVarA), new z1(), bundle);
        } catch (AuthError e2) {
            aVar.b(e2);
        }
    }

    private static String[] i(Context context, ag agVar) {
        List<ak> listU = x.t(context).u(agVar.l());
        String[] strArr = new String[listU.size()];
        Iterator<ak> it = listU.iterator();
        int i = 0;
        while (it.hasNext()) {
            strArr[i] = it.next().l();
            i++;
        }
        return strArr;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle j(Context context, String str) {
        String str2;
        String str3;
        q1.a(a, "Accessing local profile information");
        aj ajVarS = w.t(context).s(str);
        if (ajVarS == null || ajVarS.p()) {
            str2 = a;
            str3 = "Local profile information does not exist, or has expired";
        } else {
            try {
                return ajVarS.j();
            } catch (AuthError unused) {
                str2 = a;
                str3 = "Local profile information invalid";
            }
        }
        q1.a(str2, str3);
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle k(Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putBundle(ch$b.PROFILE.f19a, bundle);
        return bundle2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static Bundle l(JSONObject jSONObject) throws JSONException {
        Bundle bundle = new Bundle();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            bundle.putString(next, jSONObject.getString(next));
        }
        q1.b(a, "Profile Information", bundle.toString());
        return bundle;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static JSONObject m(Context context, String str, Bundle bundle, ag agVar) throws AuthError, IOException {
        q1.a(a, "Fetching remote profile information");
        return f6548b.a(context, str, bundle, agVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void n(Context context, String str, JSONObject jSONObject) {
        q1.a(a, "Updating local profile information");
        w wVarT = w.t(context);
        wVarT.a();
        wVarT.d(new aj(str, jSONObject.toString()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static boolean o(Bundle bundle) {
        return bundle != null && bundle.containsKey(ch$c.FAIL_ON_INSUFFICIENT_SCOPE.f21a);
    }
}
