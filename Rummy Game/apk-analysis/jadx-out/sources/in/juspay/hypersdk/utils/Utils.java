package in.juspay.hypersdk.utils;

import android.content.Context;
import android.os.Build;
import android.os.Bundle;
import android.util.Base64;
import androidx.annotation.Keep;
import androidx.core.content.d;
import in.juspay.hypersdk.core.JuspayLogger;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.services.SdkConfigService;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.NetworkInterface;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class Utils {
    private static final char[] CHARACTER_SET = {'A', 'B', 'C', 'D', 'E', 'F', 'G', 'H', 'I', 'J', 'K', 'L', 'M', 'N', 'O', 'P', 'Q', 'R', 'S', 'T', 'U', 'V', 'W', 'X', 'Y', 'Z', 'a', 'b', 'c', 'd', 'e', 'f', 'g', 'h', 'i', 'j', 'k', 'l', 'm', 'n', 'o', 'p', 'q', 'r', 's', 't', 'u', 'v', 'w', 'x', 'y', 'z', '0', '1', '2', '3', '4', '5', '6', '7', '8', '9', '-', '_', '.', '~'};
    private static final int LENGTH = 128;
    private static final String LOG_TAG = "Utils";

    private static String base64UrlEncode(byte[] bArr) {
        return Base64.encodeToString(bArr, 0).split("=")[0].replace('+', '-').replace('/', '_');
    }

    public static boolean checkIfGranted(JuspayServices juspayServices, String str) {
        Context context = juspayServices.getContext();
        if (Build.VERSION.SDK_INT >= 23) {
            return d.b(context, str) == 0;
        }
        try {
            if (context.getPackageManager().checkPermission(str, context.getPackageName()) == 0) {
                return true;
            }
            juspayServices.sdkDebug(LOG_TAG, "permissions not found:" + str);
            return false;
        } catch (Throwable th) {
            juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.UTIL, "Exception trying to fetch permission info: " + str + " returning FALSE", th);
            return false;
        }
    }

    public static boolean contains(JSONArray jSONArray, Object obj) {
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                if (jSONArray.get(i).equals(obj)) {
                    return true;
                }
            } catch (JSONException unused) {
            }
        }
        return false;
    }

    public static JSONArray defaultNonNull(JSONArray jSONArray) {
        return jSONArray == null ? new JSONArray() : jSONArray;
    }

    public static JSONObject defaultNonNull(JSONObject jSONObject) {
        return jSONObject == null ? new JSONObject() : jSONObject;
    }

    @Keep
    public static void deleteRecursive(File file) {
        if (file.exists()) {
            if (file.isDirectory()) {
                for (File file2 : file.listFiles()) {
                    deleteRecursive(file2);
                }
            }
            file.delete();
        }
    }

    public static String generateCodeChallenge(String str) {
        MessageDigest messageDigest;
        try {
            messageDigest = MessageDigest.getInstance("SHA-256");
        } catch (NoSuchAlgorithmException unused) {
            messageDigest = null;
        }
        return base64UrlEncode(messageDigest.digest(str.getBytes(Charset.defaultCharset())));
    }

    public static String getCodeVerifier() {
        SecureRandom secureRandom = new SecureRandom();
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < LENGTH; i++) {
            char[] cArr = CHARACTER_SET;
            sb.append(cArr[secureRandom.nextInt(cArr.length)]);
        }
        return sb.toString();
    }

    public static String getIPAddress(JuspayServices juspayServices) {
        try {
            Iterator it = Collections.list(NetworkInterface.getNetworkInterfaces()).iterator();
            while (it.hasNext()) {
                for (InetAddress inetAddress : Collections.list(((NetworkInterface) it.next()).getInetAddresses())) {
                    if (!inetAddress.isLoopbackAddress()) {
                        String upperCase = inetAddress.getHostAddress().toUpperCase();
                        if (isIPv4Address(upperCase)) {
                            return upperCase;
                        }
                    }
                }
            }
            return "";
        } catch (Exception e2) {
            juspayServices.getSdkTracker().trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.UTIL, "Failed to Retreive IP address", e2);
            return "";
        }
    }

    public static String getLogLevelFromThrowable(Throwable th) {
        if (th instanceof Error) {
            return PaymentConstants.LogLevel.CRITICAL;
        }
        return th instanceof Exception ? "error" : PaymentConstants.LogLevel.WARNING;
    }

    public static byte[] gzipContent(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(bArr.length);
        try {
            GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
            try {
                gZIPOutputStream.write(bArr);
                gZIPOutputStream.close();
                JuspayLogger.d(LOG_TAG, "Gzipping complete");
                byte[] byteArray = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
                return byteArray;
            } catch (Throwable th) {
                try {
                    throw th;
                } catch (Throwable th2) {
                    try {
                        gZIPOutputStream.close();
                    } catch (Throwable th3) {
                        th.addSuppressed(th3);
                    }
                    throw th2;
                }
            }
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                try {
                    byteArrayOutputStream.close();
                } catch (Throwable th6) {
                    th4.addSuppressed(th6);
                }
                throw th5;
            }
        }
    }

    public static <T> boolean includes(JSONArray jSONArray, T t2) {
        if (jSONArray == null) {
            return false;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            if (t2.equals(jSONArray.opt(i))) {
                return true;
            }
        }
        return false;
    }

    public static boolean isIPv4Address(String str) {
        String[] strArrSplit = str.split("\\.");
        if (strArrSplit.length != 4) {
            return false;
        }
        for (String str2 : strArrSplit) {
            try {
                int i = Integer.parseInt(str2);
                if (i < 0 || i > 255) {
                    return false;
                }
            } catch (NumberFormatException unused) {
            }
        }
        return true;
    }

    public static boolean isUiFeatureEnabled(JuspayServices juspayServices, String str) {
        JSONObject cachedSdkConfig = juspayServices == null ? SdkConfigService.getCachedSdkConfig() : juspayServices.getSdkConfigService().getSdkConfig();
        if (cachedSdkConfig == null) {
            cachedSdkConfig = SdkConfigService.getCachedSdkConfig();
        }
        if (cachedSdkConfig == null) {
            return true;
        }
        JSONObject jSONObjectOptJSONObject = optJSONObject(optJSONObject(cachedSdkConfig, "uiFeatures"), str);
        if (!jSONObjectOptJSONObject.optBoolean("enabled")) {
            return false;
        }
        if (juspayServices == null) {
            return true;
        }
        JSONArray jSONArrayOptJSONArray = optJSONArray(jSONObjectOptJSONObject, "blacklistedClientIds");
        String clientId = null;
        try {
            clientId = juspayServices.getSessionInfo().getClientId();
        } catch (JSONException e2) {
            juspayServices.getSdkTracker().trackException(PaymentConstants.Category.CONFIG, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.UTIL, "Exception while getting client ID", e2);
        }
        return !includes(jSONArrayOptJSONArray, clientId);
    }

    public static JSONArray optJSONArray(JSONObject jSONObject, String str) {
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(str);
        return jSONArrayOptJSONArray == null ? new JSONArray() : jSONArrayOptJSONArray;
    }

    public static JSONObject optJSONObject(JSONObject jSONObject, String str) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(str);
        return jSONObjectOptJSONObject == null ? new JSONObject() : jSONObjectOptJSONObject;
    }

    @Keep
    public static JSONObject toJSON(Bundle bundle) {
        Object json;
        JSONObject jSONObject = new JSONObject();
        if (bundle != null) {
            try {
                for (String str : bundle.keySet()) {
                    Object obj = bundle.get(str);
                    if (obj == null) {
                        json = JSONObject.NULL;
                    } else if (obj instanceof ArrayList) {
                        json = toJSONArray((ArrayList) obj);
                    } else {
                        json = obj instanceof Bundle ? toJSON((Bundle) obj) : String.valueOf(obj);
                    }
                    jSONObject.put(str, json);
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        return jSONObject;
    }

    @Keep
    public static JSONArray toJSONArray(ArrayList<Object> arrayList) {
        JSONArray jSONArray = new JSONArray();
        for (Object objValueOf : arrayList) {
            if (objValueOf instanceof ArrayList) {
                objValueOf = toJSONArray((ArrayList) objValueOf);
            } else if (!(objValueOf instanceof JSONObject)) {
                objValueOf = String.valueOf(objValueOf);
            }
            jSONArray.put(objValueOf);
        }
        return jSONArray;
    }
}
