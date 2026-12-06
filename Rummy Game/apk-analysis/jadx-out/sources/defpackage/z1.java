package defpackage;

import android.content.Context;
import android.content.pm.PackageManager;
import com.amazon.identity.auth.device.AuthError;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.PaymentConstants;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.security.cert.CertificateException;
import java.util.List;
import java.util.Locale;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public final class z1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ boolean f7065b = !z1.class.desiredAssertionStatus();
    private static final String a = z1.class.getName();

    static class a {
        private static final String a = "z1$a";

        public static ag a(String str, String str2, Context context) {
            return b(str, str2, true, context);
        }

        private static ag b(String str, String str2, boolean z, Context context) {
            String str3;
            StringBuilder sb;
            String message;
            String str4;
            StringBuilder sb2;
            q1.i(a, "Begin decoding API Key for packageName=" + str);
            JSONObject jSONObjectB = new cg().b(str2);
            q1.b(a, "APIKey", "payload=" + jSONObjectB);
            if (jSONObjectB != null) {
                if (z) {
                    try {
                        e(str, jSONObjectB, context);
                    } catch (PackageManager.NameNotFoundException e2) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e2.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    } catch (AuthError e3) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e3.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    } catch (IOException e4) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e4.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    } catch (SecurityException e5) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e5.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    } catch (NoSuchAlgorithmException e6) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e6.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    } catch (CertificateException e7) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e7.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    } catch (JSONException e8) {
                        str3 = a;
                        sb = new StringBuilder();
                        sb.append("Failed to decode: ");
                        message = e8.getMessage();
                        sb.append(message);
                        q1.j(str3, sb.toString());
                        str4 = a;
                        sb2 = new StringBuilder();
                        sb2.append("Unable to decode APIKey for pkg=");
                        sb2.append(str);
                        q1.j(str4, sb2.toString());
                        return null;
                    }
                }
                return c(jSONObjectB);
            }
            str4 = a;
            sb2 = new StringBuilder();
            sb2.append("Unable to decode APIKey for pkg=");
            sb2.append(str);
            q1.j(str4, sb2.toString());
            return null;
        }

        /* JADX WARN: Code duplicated, block: B:26:0x0076  */
        private static ag c(JSONObject jSONObject) throws JSONException, AuthError {
            String string;
            String string2;
            JSONObject jSONObject2;
            String str;
            String str2;
            String string3;
            String string4 = jSONObject.getString("ver");
            if (string4.equals(BuildConfig.DISABLE_CONSOLE)) {
                string = jSONObject.getString("appId");
                string2 = string;
            } else {
                string = jSONObject.getString("appFamilyId");
                string2 = jSONObject.getString("appVariantId");
            }
            if (string4.equals("3")) {
                try {
                    jSONObject2 = jSONObject.getJSONObject("endpoints");
                } catch (JSONException unused) {
                    q1.j(a, "APIKey does not contain endpoints object");
                    jSONObject2 = null;
                }
                if (jSONObject2 != null) {
                    String string5 = jSONObject2.getString("authz");
                    String string6 = jSONObject2.getString("tokenExchange");
                    if (string5 != null && !string5.startsWith("https")) {
                        throw new AuthError("Authorization Host in APIKey is invalid", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
                    }
                    if (string6 != null && !string6.startsWith("https")) {
                        throw new AuthError("Exchange Host in APIKey is invalid", AuthError.ERROR_TYPE.ERROR_BAD_PARAM);
                    }
                    str = string6;
                    str2 = string5;
                } else {
                    str2 = null;
                    str = null;
                }
            } else {
                str2 = null;
                str = null;
            }
            String string7 = jSONObject.getString("pkg");
            String[] strArrB = i1.b(jSONObject, "scopes");
            try {
                string3 = jSONObject.getString(PaymentConstants.CLIENT_ID_CAMEL);
            } catch (JSONException unused2) {
                q1.j(a, "APIKey does not contain a client id");
                string3 = null;
            }
            return new ag(string, string2, string7, strArrB, i1.b(jSONObject, "perm"), string3, str2, str, jSONObject);
        }

        private static void d(String str, String str2, ce ceVar, Context context) {
            if (str == null) {
                q1.a(a, "App Signature is null. pkg=" + str2);
                throw new SecurityException("Decoding failed: certificate fingerprint can't be verified! pkg=" + str2);
            }
            String strReplace = str.replace(Constants.COLON_SEPARATOR, "");
            List<String> listB = m1.b(str2, ceVar, context);
            q1.i(a, "Number of signatures = " + listB.size());
            q1.b(a, "Fingerprint checking", listB.toString());
            if (listB.contains(strReplace.toLowerCase(Locale.US))) {
                return;
            }
            throw new SecurityException("Decoding failed: certificate fingerprint can't be verified! pkg=" + str2);
        }

        private static void e(String str, JSONObject jSONObject, Context context) throws JSONException, PackageManager.NameNotFoundException, NoSuchAlgorithmException, SecurityException, IOException, CertificateException {
            q1.i(a, "verifyPayload for packageName=" + str);
            if (!jSONObject.getString("iss").equals("Amazon")) {
                throw new SecurityException("Decoding fails: issuer (" + jSONObject.getString("iss") + ") is not = Amazon pkg=" + str);
            }
            if (str != null && !str.equals(jSONObject.getString("pkg"))) {
                throw new SecurityException("Decoding fails: package names don't match! - " + str + " != " + jSONObject.getString("pkg"));
            }
            if (jSONObject.has("appsig")) {
                String string = jSONObject.getString("appsig");
                q1.b(a, "Validating MD5 signature in API key", String.format("pkg = %s and signature %s", str, string));
                d(string, str, ce.MD5, context);
            }
            if (jSONObject.has("appsigSha256")) {
                String string2 = jSONObject.getString("appsigSha256");
                q1.b(a, "Validating SHA256 signature in API key", String.format("pkg = %s and signature %s", str, string2));
                d(string2, str, ce.SHA_256, context);
            }
        }
    }

    private o1 b(Context context, String str) {
        return new o1(context, str);
    }

    private String d(String str, Context context) {
        q1.i(a, "Finding API Key for " + str);
        if (f7065b || str != null) {
            return b(context, str).f();
        }
        throw new AssertionError();
    }

    private boolean f(String str, Context context) {
        q1.i(a, "isAPIKeyValid : packageName=" + str);
        if (str != null) {
            return a(str, context) != null;
        }
        q1.j(a, "packageName can't be null!");
        return false;
    }

    private ag g(String str, Context context) {
        q1.i(a, "getAppInfoFromAPIKey : packageName=" + str);
        if (str != null) {
            return a.a(str, d(str, context), context);
        }
        q1.j(a, "packageName can't be null!");
        return null;
    }

    public ag a(String str, Context context) {
        q1.i(a, "getAppInfo : packageName=" + str);
        return g(str, context);
    }

    public String c(Context context) {
        return "amzn://" + context.getPackageName();
    }

    public boolean e(Context context) {
        if (context != null) {
            return f(context.getPackageName(), context);
        }
        q1.j(a, "context can't be null!");
        return false;
    }
}
