package defpackage;

import android.content.Context;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Base64;
import com.amazon.identity.auth.device.AuthError;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URL;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class c2 {
    private static final String a = "c2";

    class a implements Runnable {
        final /* synthetic */ Bundle a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Context f1926b;
        final /* synthetic */ String c;
        final /* synthetic */ String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f1927e;
        final /* synthetic */ p0 f;
        final /* synthetic */ z1 g;
        final /* synthetic */ boolean h;
        final /* synthetic */ Bundle i;
        final /* synthetic */ n j;

        a(Bundle bundle, Context context, String str, String str2, String str3, p0 p0Var, z1 z1Var, boolean z, Bundle bundle2, n nVar) {
            this.a = bundle;
            this.f1926b = context;
            this.c = str;
            this.d = str2;
            this.f1927e = str3;
            this.f = p0Var;
            this.g = z1Var;
            this.h = z;
            this.i = bundle2;
            this.j = nVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            Bundle bundle = this.a;
            if (bundle != null) {
                c2.this.i(this.f1926b, this.c, this.d, this.f1927e, this.f, this.g, bundle, this.h, this.i, this.j);
            } else {
                this.j.b(new AuthError("Response bundle from Authorization was null", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE));
            }
        }
    }

    private static String a() {
        return "&language=" + Locale.getDefault().toString();
    }

    private static String b(Context context, String str) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("package", str);
            for (ce ceVar : ce.values()) {
                jSONObject.put(ceVar.a(), new JSONArray((Collection) m1.b(str, ceVar, context)));
            }
            return Base64.encodeToString(jSONObject.toString().getBytes(), 0);
        } catch (JSONException e2) {
            q1.e(a, "Encountered exception while generating app identifier blob", e2);
            return null;
        }
    }

    private static String c(Context context, String str, String str2, String[] strArr, String str3, boolean z, boolean z2, Bundle bundle) {
        StringBuffer stringBuffer = new StringBuffer("?");
        String strF = f(str);
        stringBuffer.append(g("response_type", "code"));
        stringBuffer.append("&");
        stringBuffer.append(g("redirect_uri", strF));
        if (str2 != null) {
            stringBuffer.append("&");
            stringBuffer.append(g(PaymentConstants.CLIENT_ID, str2));
        }
        stringBuffer.append("&");
        if (z) {
            stringBuffer.append(g("amzn_respectRmrMeAuthState", BuildConfig.DISABLE_CONSOLE));
            stringBuffer.append("&");
            stringBuffer.append(g("amzn_showRmrMe", BuildConfig.DISABLE_CONSOLE));
            stringBuffer.append("&");
            stringBuffer.append(g("amzn_rmrMeDefaultSelected", BuildConfig.DISABLE_CONSOLE));
            stringBuffer.append("&");
        }
        if (z2) {
            stringBuffer.append(g("skipSignIn", BuildConfig.DISABLE_CONSOLE));
            stringBuffer.append("&");
        }
        if (bundle.getBoolean(ch$b.SANDBOX.f19a, false)) {
            stringBuffer.append(g(PaymentConstants.ENVIRONMENT.SANDBOX, "true"));
            stringBuffer.append("&");
        }
        if (str2 == null) {
            str2 = str3;
        }
        boolean z3 = bundle.getBoolean(ch$b.GET_AUTH_CODE.f19a, false);
        StringBuilder sb = new StringBuilder();
        sb.append("clientId=" + str2 + "&");
        sb.append("redirectUri=" + strF + "&");
        sb.append("clientRequestId=" + str3 + "&");
        if (bundle.containsKey("InteractiveRequestType")) {
            sb.append("InteractiveRequestType=" + bundle.getString("InteractiveRequestType") + "&");
        }
        sb.append(ch$b.GET_AUTH_CODE.f19a + "=" + String.valueOf(z3));
        stringBuffer.append(g("state", sb.toString()));
        stringBuffer.append("&");
        stringBuffer.append(g("scope", p2.a(strArr)));
        stringBuffer.append("&");
        stringBuffer.append(g("appIdentifier", b(context, str)));
        if (bundle.containsKey(ch$b.SDK_VERSION.f19a) || bundle.containsKey(ch$b.SSO_VERSION.f19a)) {
            stringBuffer.append("&");
            stringBuffer.append(g("sw_ver", n(bundle)));
        }
        stringBuffer.append("&");
        stringBuffer.append(o(bundle.getBundle(ch$b.EXTRA_URL_PARAMS.f19a)));
        return stringBuffer.toString();
    }

    public static String d(Context context, String str, String str2, String[] strArr, String str3, boolean z, boolean z2, Bundle bundle, ag agVar) throws AuthError {
        try {
            k2 k2Var = new k2(context, agVar);
            k2Var.f(y.AUTHORIZATION);
            if (bundle.containsKey(ch$a.REGION.f17a)) {
                k2Var.e(o2.a(bundle.getString(ch$a.REGION.f17a)));
            }
            String string = new URL(k2Var.b() + m() + c(context, str, str2, strArr, str3, z, z2, bundle) + a() + e(bundle)).toString();
            String str4 = a;
            StringBuilder sb = new StringBuilder();
            sb.append("url=");
            sb.append(string);
            q1.b(str4, "Generating OAUTH2 URL", sb.toString());
            return string;
        } catch (MalformedURLException e2) {
            throw new AuthError("MalformedURLException", e2, AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
        }
    }

    public static String e(Bundle bundle) {
        Bundle bundle2 = bundle.getBundle("authzParams");
        StringBuffer stringBuffer = new StringBuffer("");
        if (bundle2 != null) {
            for (String str : bundle2.keySet()) {
                stringBuffer.append('&');
                stringBuffer.append(g(str, bundle2.getString(str)));
            }
        }
        return stringBuffer.toString();
    }

    private static String f(String str) {
        String str2 = "amzn://" + str;
        q1.b(a, "Generating Redirect URI", "rediectUri=" + str2);
        return str2;
    }

    private static String g(String str, String str2) {
        StringBuilder sb = new StringBuilder(URLEncoder.encode(str));
        sb.append("=");
        if (str2 != null) {
            sb.append(URLEncoder.encode(str2));
        }
        return sb.toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i(Context context, String str, String str2, String str3, p0 p0Var, z1 z1Var, Bundle bundle, boolean z, Bundle bundle2, n nVar) {
        AuthError e2;
        if (e1.b()) {
            q1.h(a, "code for token exchange started on main thread");
            throw new IllegalStateException("authorize started on main thread");
        }
        String string = bundle.getString("code");
        if (TextUtils.isEmpty(string)) {
            e2 = new AuthError("Response bundle from Authorization was empty", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
        } else {
            String string2 = bundle.getString(PaymentConstants.CLIENT_ID_CAMEL);
            String string3 = bundle.getString("redirectUri");
            String[] stringArray = bundle.getStringArray("scope");
            String string4 = bundle.getString("responseUrl");
            q1.b(a, "Params extracted from OAuth2 response", "code=" + string + "clientId=" + string2 + " redirectUri=" + string3 + " directedId=" + str3 + " scopes=" + Arrays.toString(stringArray));
            ag agVarA = z1Var.a(str, context);
            if (agVarA != null) {
                try {
                    Bundle bundleA = p0Var.a(string, str2, string3, stringArray, str3, context, agVarA, bundle2);
                    if (z) {
                        bundleA.putString("responseUrl", string4);
                    }
                    nVar.onSuccess(bundleA);
                    return;
                } catch (AuthError e3) {
                    e2 = e3;
                    q1.h(a, "Failed doing code for token exchange " + e2.getMessage());
                } catch (IOException e4) {
                    nVar.b(new AuthError("Failed to exchange code for token", e4, AuthError.ERROR_TYPE.ERROR_IO));
                    return;
                }
            } else {
                q1.h(a, "Unable to extract AppInfo for " + str);
                e2 = new AuthError("Unable to extract AppInfo", AuthError.ERROR_TYPE.ERROR_UNKNOWN);
            }
        }
        nVar.b(e2);
    }

    public static void j(String str, String str2, String str3, n nVar) {
        try {
            if (TextUtils.isEmpty(str)) {
                throw new AuthError("Response bundle from Authorization does not contain authorization code", AuthError.ERROR_TYPE.ERROR_SERVER_REPSONSE);
            }
            Bundle bundle = new Bundle();
            bundle.putString(ch$b.AUTHORIZATION_CODE.f19a, str);
            bundle.putString(ch$b.CLIENT_ID.f19a, str2);
            bundle.putString(ch$b.REDIRECT_URI.f19a, str3);
            q1.i(a, "Return auth code success");
            if (nVar != null) {
                nVar.onSuccess(bundle);
            }
        } catch (AuthError e2) {
            q1.h(a, "Return auth code error. " + e2.getMessage());
            if (nVar != null) {
                nVar.b(e2);
            }
        }
    }

    public static String[] l(Context context, String[] strArr, List<ak> list) {
        List listAsList = Arrays.asList(strArr);
        ArrayList arrayList = new ArrayList();
        arrayList.addAll(listAsList);
        if (list != null) {
            Iterator<ak> it = list.iterator();
            while (it.hasNext()) {
                String strL = it.next().l();
                if (!arrayList.contains(strL)) {
                    arrayList.add(strL);
                }
            }
        }
        return (String[]) arrayList.toArray(new String[arrayList.size()]);
    }

    private static String m() {
        return "/ap/oa";
    }

    private static String n(Bundle bundle) {
        StringBuilder sb = new StringBuilder();
        if (bundle.containsKey(ch$b.SDK_VERSION.f19a)) {
            sb.append(bundle.getString(ch$b.SDK_VERSION.f19a));
            if (bundle.containsKey(ch$b.SSO_VERSION.f19a)) {
                sb.append(Constants.ACCEPT_TIME_SEPARATOR_SERVER);
            }
        }
        if (bundle.containsKey(ch$b.SSO_VERSION.f19a)) {
            sb.append(bundle.getString(ch$b.SSO_VERSION.f19a));
        }
        return sb.toString();
    }

    private static String o(Bundle bundle) {
        if (bundle == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        Iterator<String> it = bundle.keySet().iterator();
        while (true) {
            boolean z = true;
            if (!it.hasNext()) {
                break;
            }
            String next = it.next();
            String string = bundle.getString(next);
            ch$b[] ch_bArrValues = ch$b.values();
            int length = ch_bArrValues.length;
            int i = 0;
            while (true) {
                if (i >= length) {
                    z = false;
                    break;
                }
                if (ch_bArrValues[i].f19a.equalsIgnoreCase(next)) {
                    break;
                }
                i++;
            }
            if (!z) {
                sb.append(g(next, string));
                sb.append("&");
            }
        }
        if (sb.length() > 0) {
            sb.deleteCharAt(sb.length() - 1);
        }
        return sb.toString();
    }

    void h(Context context, String str, String str2, Bundle bundle, boolean z, String str3, p0 p0Var, z1 z1Var, Bundle bundle2, n nVar) {
        e1.f5602b.execute(new a(bundle, context, str, str2, str3, p0Var, z1Var, z, bundle2, nVar));
    }
}
