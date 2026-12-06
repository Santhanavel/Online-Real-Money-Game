package in.juspay.vies;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.provider.Settings;
import android.util.Base64;
import android.util.Log;
import com.google.android.gms.common.e;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.security.EncryptionHelper;
import in.juspay.hypersdk.services.FileProviderService;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class VIESHelper {
    private static Boolean a(String str, JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.getString(i).equalsIgnoreCase(str)) {
                return Boolean.TRUE;
            }
        }
        return Boolean.FALSE;
    }

    private static String a(Context context, String str, String str2) {
        return "jp_dev_" + Settings.Secure.getString(context.getContentResolver(), "android_id") + "_cust_" + getSHA256Hash(new String(Base64.encode(str2.getBytes(), 2))) + "_card_alias_" + getSHA256Hash(new String(Base64.encode(str.getBytes(), 2)));
    }

    private static String a(Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7) {
        if (!bool.booleanValue()) {
            return "device not eligible";
        }
        if (!bool6.booleanValue()) {
            return "webview version not supported";
        }
        if (!bool7.booleanValue()) {
            return "os version is disabled";
        }
        if (!bool2.booleanValue()) {
            return "bin not configured";
        }
        if (!bool3.booleanValue()) {
            return "amount not valid";
        }
        if (bool4.booleanValue()) {
            return "card deenrolled";
        }
        return !bool5.booleanValue() ? "card not enrolled" : "";
    }

    private static JSONObject a(JuspayServices juspayServices, String str, String str2) throws JSONException {
        String str3 = KeyValueStore.read(juspayServices, a(juspayServices.getContext(), str, str2), "");
        JSONObject jSONObject = new JSONObject();
        boolean z = false;
        if (str3.equals("")) {
            jSONObject.put("enrolled", false);
            jSONObject.put("deenrolled", false);
        } else {
            JSONObject jSONObject2 = new JSONObject(str3);
            Boolean bool = Boolean.FALSE;
            if (jSONObject2.has("idToken")) {
                bool = Boolean.TRUE;
            }
            Boolean boolValueOf = Boolean.valueOf(jSONObject2.getBoolean("deenrolled"));
            if (bool.booleanValue() && !boolValueOf.booleanValue()) {
                z = true;
            }
            jSONObject.put("enrolled", z);
            jSONObject.put("deenrolled", boolValueOf);
        }
        return jSONObject;
    }

    private static boolean a(String str, Boolean bool, Boolean bool2) {
        if (!str.equals("ONBOARDING")) {
            bool = bool2;
        }
        return bool.booleanValue();
    }

    private static boolean a(String str, Double d, Double d3) {
        return str.equals("ONBOARDING") || d3.doubleValue() <= d.doubleValue();
    }

    private static boolean a(JSONArray jSONArray, String str) {
        for (int i = 0; i < jSONArray.length(); i++) {
            if (jSONArray.getString(i).equalsIgnoreCase(str)) {
                return true;
            }
        }
        return false;
    }

    public static String getLocalEligibility(Activity activity, JSONObject jSONObject) {
        String str;
        PackageInfo packageInfo;
        int i;
        JSONObject jSONObject2 = jSONObject;
        Context applicationContext = activity.getApplicationContext();
        JuspayServices juspayServices = new JuspayServices(activity, null, new String[0]);
        FileProviderService fileProviderService = juspayServices.getFileProviderService();
        try {
            JSONObject jSONObject3 = new JSONObject();
            Double dValueOf = Double.valueOf(jSONObject2.getDouble(PaymentConstants.AMOUNT));
            String string = jSONObject2.getString(PaymentConstants.CUSTOMER_ID);
            JSONArray jSONArray = new JSONArray(jSONObject2.getString("cards"));
            String fromFile = fileProviderService.readFromFile(applicationContext, "payments/in.juspay.vies/v1-config.jsa", 60);
            String str2 = fromFile.substring(fromFile.indexOf("eligibilityConfigsStart"), fromFile.indexOf("eligibilityConfigsEnd")).split("\\+")[1];
            JSONObject jSONObject4 = new JSONObject(fromFile.substring(fromFile.indexOf("var " + str2 + "=") + str2.length() + 5, fromFile.indexOf(";console.log(\"eligibilityConfigsStart")));
            Double dValueOf2 = Double.valueOf(jSONObject4.getDouble("max_amount"));
            JSONArray jSONArray2 = jSONObject4.getJSONArray("disabled_webview_versions");
            JSONArray jSONArray3 = jSONObject4.getJSONArray("disabled_os_versions");
            jSONObject4.getString("min_os_version_req");
            Boolean boolValueOf = Boolean.valueOf(Math.random() * 100.0d < ((double) Integer.valueOf(jSONObject4.getInt("onboarding_enabled")).intValue()));
            Boolean boolValueOf2 = Boolean.valueOf(jSONObject4.getString("repeat_enabled").equalsIgnoreCase("true"));
            JSONArray jSONArray4 = jSONObject4.getJSONArray(jSONObject2.getString(PaymentConstants.ENV).equalsIgnoreCase(PaymentConstants.ENVIRONMENT.SANDBOX) ? "sandbox_bins" : "prod_bins");
            try {
                try {
                    packageInfo = applicationContext.getPackageManager().getPackageInfo("com.android.chrome", 0);
                } catch (Exception e2) {
                    e = e2;
                    jSONObject2 = jSONObject;
                    str = "request_id";
                    Log.i("TEST", "Error while processing eligiblity check " + e.getMessage());
                    return "{\"action\":\"VIES_ELIGIBILITY\",\"request_id\":\"" + jSONObject2.getString(str) + "\",\"payload\":{\"error_code\":\"JP500\",\"error_message\":\"Error while processing eligibility check\",\"session_id\":\"" + UUID.randomUUID() + "\",\"status\": \"ERROR\"}}";
                }
            } catch (PackageManager.NameNotFoundException unused) {
                packageInfo = null;
            }
            String strSubstring = "";
            if (packageInfo != null) {
                i = 0;
                strSubstring = packageInfo.versionName.substring(0, packageInfo.versionName.indexOf("."));
            } else {
                i = 0;
            }
            Boolean boolValueOf3 = Boolean.valueOf(!a(Build.VERSION.RELEASE, jSONArray3).booleanValue());
            Boolean boolValueOf4 = Boolean.valueOf(!a(strSubstring, jSONArray2).booleanValue());
            JSONObject jSONObject5 = new JSONObject();
            while (i < jSONArray.length()) {
                try {
                    JSONObject jSONObject6 = jSONObject3;
                    String string2 = jSONArray.getJSONObject(i).getString("alias");
                    JSONArray jSONArray5 = jSONArray;
                    String string3 = jSONArray.getJSONObject(i).getString("bin");
                    JSONObject jSONObjectA = a(juspayServices, string2, string);
                    Boolean boolValueOf5 = Boolean.valueOf(a(jSONArray4, string3));
                    String str3 = (jSONObjectA.has("enrolled") && jSONObjectA.getBoolean("enrolled")) ? "REPEAT" : "ONBOARDING";
                    Boolean boolValueOf6 = Boolean.valueOf(a(str3, dValueOf2, dValueOf));
                    JuspayServices juspayServices2 = juspayServices;
                    JSONArray jSONArray6 = jSONArray4;
                    Boolean boolValueOf7 = Boolean.valueOf(Build.VERSION.SDK_INT >= 18 && e.r().i(applicationContext) == 0);
                    boolean z = boolValueOf7.booleanValue() && boolValueOf5.booleanValue() && a(str3, boolValueOf, boolValueOf2) && boolValueOf4.booleanValue() && boolValueOf3.booleanValue() && !jSONObjectA.getBoolean("deenrolled") && boolValueOf6.booleanValue();
                    JSONObject jSONObject7 = new JSONObject();
                    jSONObject7.put("eligibility", z);
                    jSONObject7.put("enrolled", jSONObjectA.getBoolean("enrolled"));
                    jSONObject7.put("response_msg", a(boolValueOf7, boolValueOf5, boolValueOf6, Boolean.valueOf(jSONObjectA.getBoolean("deenrolled")), Boolean.valueOf(jSONObjectA.getBoolean("enrolled")), boolValueOf4, boolValueOf3));
                    jSONObject5.put(string2, jSONObject7);
                    i++;
                    jSONObject3 = jSONObject6;
                    jSONArray = jSONArray5;
                    juspayServices = juspayServices2;
                    jSONArray4 = jSONArray6;
                    applicationContext = applicationContext;
                } catch (Exception e3) {
                    e = e3;
                    jSONObject2 = jSONObject;
                    str = "request_id";
                }
            }
            JSONObject jSONObject8 = jSONObject3;
            jSONObject8.put(PaymentConstants.LogCategory.ACTION, PaymentConstants.VIES_ELIGIBILITY);
            jSONObject2 = jSONObject;
            str = "request_id";
            try {
                jSONObject8.put("event", jSONObject2.getString(str));
                jSONObject8.put(str, jSONObject2.getString(str));
                jSONObject5.put("status", "SUCCESS");
                jSONObject5.put("session_id", UUID.randomUUID() + "");
                jSONObject8.put(PaymentConstants.PAYLOAD, jSONObject5);
                return jSONObject8.toString();
            } catch (Exception e4) {
                e = e4;
                Log.i("TEST", "Error while processing eligiblity check " + e.getMessage());
                return "{\"action\":\"VIES_ELIGIBILITY\",\"request_id\":\"" + jSONObject2.getString(str) + "\",\"payload\":{\"error_code\":\"JP500\",\"error_message\":\"Error while processing eligibility check\",\"session_id\":\"" + UUID.randomUUID() + "\",\"status\": \"ERROR\"}}";
            }
        } catch (Exception e5) {
            e = e5;
        }
    }

    public static String getSHA256Hash(String str) {
        if (str == null) {
            return null;
        }
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
            messageDigest.update(str.getBytes());
            return EncryptionHelper.bytesToHexString(messageDigest.digest());
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }
}
