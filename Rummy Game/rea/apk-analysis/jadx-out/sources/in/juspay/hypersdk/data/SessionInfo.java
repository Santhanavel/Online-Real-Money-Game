package in.juspay.hypersdk.data;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.wifi.WifiManager;
import android.os.Build;
import android.provider.Settings;
import android.telephony.TelephonyManager;
import android.util.DisplayMetrics;
import androidx.annotation.Keep;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.JuspayCoreLib;
import in.juspay.hypersdk.core.JuspayLogger;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.security.EncryptionHelper;
import in.juspay.hypersdk.utils.Utils;
import io.sentry.protocol.OperatingSystem;
import java.io.File;
import java.net.NetworkInterface;
import java.util.Collections;
import java.util.Locale;
import java.util.UUID;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class SessionInfo {
    private static final String LOG_TAG = "in.juspay.hypersdk.data.SessionInfo";
    private JSONObject bundleParams;
    private Context context;
    private DisplayMetrics displayMetrics;
    private JuspayServices juspayServices;
    private String sdkName;
    private String sessionId;
    private final JSONObject sessionInfo;

    public SessionInfo(JuspayServices juspayServices) {
        this(juspayServices, true);
    }

    public SessionInfo(JuspayServices juspayServices, boolean z) {
        this.juspayServices = juspayServices;
        this.context = juspayServices.getContext().getApplicationContext();
        this.sessionInfo = new JSONObject();
        this.sdkName = juspayServices.getSdkInfo().getSdkName();
        if (z) {
            setSessionId(UUID.randomUUID().toString());
        }
    }

    public SessionInfo(JSONObject jSONObject, JuspayServices juspayServices) throws JSONException {
        this(juspayServices);
        this.bundleParams = jSONObject;
        this.sessionInfo.put("bundleParams", jSONObject);
    }

    private boolean devOptionsEnabled() {
        Context context = this.context;
        if (context != null) {
            try {
                return (Build.VERSION.SDK_INT >= 17 ? Settings.Secure.getInt(context.getContentResolver(), "development_settings_enabled", 0) : 0) == 1;
            } catch (Exception e2) {
                this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception while getting dev options enabled", e2);
            }
        }
        return false;
    }

    private DisplayMetrics getDisplayMetrics() {
        try {
            if (this.displayMetrics == null) {
                this.displayMetrics = this.context.getResources().getDisplayMetrics();
            }
            return this.displayMetrics;
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception caught trying to get display metrics", e2);
            return null;
        }
    }

    @SuppressLint({"HardwareIds"})
    private String getMacAddress() {
        try {
            if (Build.VERSION.SDK_INT < 23) {
                return EncryptionHelper.getSHA256Hash(((WifiManager) this.context.getApplicationContext().getSystemService("wifi")).getConnectionInfo().getMacAddress());
            }
            for (NetworkInterface networkInterface : Collections.list(NetworkInterface.getNetworkInterfaces())) {
                if (networkInterface.getName().equalsIgnoreCase("wlan0")) {
                    byte[] hardwareAddress = networkInterface.getHardwareAddress();
                    if (hardwareAddress == null) {
                        return "";
                    }
                    StringBuilder sb = new StringBuilder();
                    for (byte b2 : hardwareAddress) {
                        sb.append(String.format("%02X:", Byte.valueOf(b2)));
                    }
                    if (sb.length() > 0) {
                        sb.deleteCharAt(sb.length() - 1);
                    }
                    return EncryptionHelper.getSHA256Hash(sb.toString());
                }
            }
            return EncryptionHelper.getSHA256Hash("02:00:00:00:00:00");
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception while trying to fetch MAC address", e2);
        }
    }

    public static String getNewSessionId() {
        return UUID.randomUUID().toString();
    }

    public static String getOSVersion() {
        return Build.VERSION.RELEASE;
    }

    private String getScreenPpi() {
        DisplayMetrics displayMetrics = getDisplayMetrics();
        if (displayMetrics != null) {
            return String.valueOf(displayMetrics.xdpi);
        }
        return null;
    }

    private String getVersionName() {
        try {
            return this.context.getPackageManager().getPackageInfo(this.context.getPackageName(), 0).versionName;
        } catch (PackageManager.NameNotFoundException e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception trying to getVersionName", e2);
            return null;
        }
    }

    private static boolean isRooted() {
        String str = Build.TAGS;
        if (str != null && str.contains("test-keys")) {
            return true;
        }
        try {
            return new File("/system/app/Superuser.apk").exists();
        } catch (Exception unused) {
            return false;
        }
    }

    public void createSessionDataMap() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(Constants.PHONE_BRAND, Build.BRAND);
            jSONObject.put("model", Build.MODEL);
            jSONObject.put("manufacturer", Build.MANUFACTURER);
            jSONObject.put("device_id", getDeviceId());
            jSONObject.put("android_id", getAndroidId());
            jSONObject.put(OperatingSystem.TYPE, PaymentConstants.SubCategory.LifeCycle.ANDROID);
            jSONObject.put("os_version", Build.VERSION.RELEASE);
            jSONObject.put("android_api_level", String.valueOf(Build.VERSION.SDK_INT));
            jSONObject.put("locale", Locale.getDefault().getDisplayLanguage());
            jSONObject.put("app_name", this.context.getApplicationInfo().loadLabel(this.context.getPackageManager()));
            jSONObject.put(Constants.EXTRA_KEY_APP_VERSION, getVersionName());
            String clientId = getClientId();
            if (clientId != "") {
                jSONObject.put(PaymentConstants.CLIENT_ID, clientId);
            }
            String merchantId = getMerchantId();
            if (merchantId != "") {
                jSONObject.put(PaymentConstants.MERCHANT_ID, merchantId);
            }
            jSONObject.put("dir_name", this.context.getApplicationInfo().sourceDir);
            jSONObject.put("package_name", this.context.getApplicationInfo().packageName);
            jSONObject.put("network_info", getNetworkInfo());
            jSONObject.put("network_type", String.valueOf(getNetworkType()));
            jSONObject.put("ip_address", Utils.getIPAddress(this.juspayServices));
            jSONObject.put("is_rooted", String.valueOf(isRooted()));
            jSONObject.put("is_dev_enabled", String.valueOf(devOptionsEnabled()));
            jSONObject.put("app_debuggable", JuspayCoreLib.isAppDebuggable());
            jSONObject.put("sdk_debuggable", this.juspayServices.getSdkInfo().isSdkDebuggable());
            jSONObject.put("screen_width", getScreenWidth());
            jSONObject.put("screen_height", getScreenHeight());
            jSONObject.put("screen_ppi", getScreenPpi());
            jSONObject.put("geocode", "");
            jSONObject.put("location", "");
            jSONObject.put("capability", "");
            updateSessionData(jSONObject);
        } catch (Throwable th) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception while creatingSession Data Map", th);
        }
    }

    public String get(String str, String str2) {
        return this.sessionInfo.optString(str, str2);
    }

    @Keep
    @SuppressLint({"HardwareIds"})
    public String getAndroidId() {
        return EncryptionHelper.getSHA256Hash(Settings.Secure.getString(this.context.getContentResolver(), "android_id"));
    }

    public String getAppName() {
        return this.sessionInfo.has("app_name") ? this.sessionInfo.getString("app_name") : getClientId();
    }

    public JSONObject getBundleParams() {
        return this.bundleParams;
    }

    public String getClientId() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.bundleParams;
        if (jSONObject2 == null || !jSONObject2.has(PaymentConstants.PAYLOAD) || (jSONObject = this.bundleParams.getJSONObject(PaymentConstants.PAYLOAD)) == null) {
            return "";
        }
        if (jSONObject.has(PaymentConstants.CLIENT_ID_CAMEL)) {
            return jSONObject.getString(PaymentConstants.CLIENT_ID_CAMEL);
        }
        return jSONObject.has(PaymentConstants.CLIENT_ID) ? jSONObject.getString(PaymentConstants.CLIENT_ID) : "";
    }

    @SuppressLint({"HardwareIds", "MissingPermission"})
    public String getDeviceId() {
        try {
            if (KeyValueStore.contains(this.juspayServices.getContext(), this.sdkName, "device_id")) {
                return KeyValueStore.read(this.juspayServices.getContext(), this.sdkName, "device_id", "");
            }
            if (!isPermissionAvailable("android.permission.READ_PHONE_STATE")) {
                return null;
            }
            TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
            KeyValueStore.write(this.juspayServices.getContext(), this.sdkName, "device_id", EncryptionHelper.getSHA256Hash(telephonyManager.getDeviceId()));
            return EncryptionHelper.getSHA256Hash(telephonyManager.getDeviceId());
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception trying to get device id", e2);
            return null;
        }
    }

    public String getMerchantId() {
        JSONObject jSONObject;
        JSONObject jSONObject2 = this.bundleParams;
        if (jSONObject2 == null || !jSONObject2.has(PaymentConstants.PAYLOAD) || (jSONObject = this.bundleParams.getJSONObject(PaymentConstants.PAYLOAD)) == null) {
            return "";
        }
        if (jSONObject.has(PaymentConstants.SIGNATURE_PAYLOAD_CAMEL)) {
            JSONObject jSONObject3 = new JSONObject(jSONObject.getString(PaymentConstants.SIGNATURE_PAYLOAD_CAMEL));
            if (jSONObject3.has(PaymentConstants.MERCHANT_ID_CAMEL)) {
                return jSONObject3.getString(PaymentConstants.MERCHANT_ID_CAMEL);
            }
            if (jSONObject3.has(PaymentConstants.MERCHANT_ID)) {
                return jSONObject3.getString(PaymentConstants.MERCHANT_ID);
            }
        }
        if (jSONObject.has(PaymentConstants.MERCHANT_ID_CAMEL)) {
            return jSONObject.getString(PaymentConstants.MERCHANT_ID_CAMEL);
        }
        return jSONObject.has(PaymentConstants.MERCHANT_ID) ? jSONObject.getString(PaymentConstants.MERCHANT_ID) : "";
    }

    public String getNetworkInfo() {
        NetworkInfo networkInfo;
        try {
            this.context.getApplicationContext().getSystemService("wifi");
            ConnectivityManager connectivityManager = (ConnectivityManager) this.context.getSystemService("connectivity");
            return (connectivityManager == null || (networkInfo = connectivityManager.getNetworkInfo(1)) == null || !networkInfo.isConnected()) ? "cellular" : "wifi";
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception trying to get network info", e2);
            return null;
        }
    }

    public String getNetworkName() {
        if (this.context == null) {
            return "OTHER";
        }
        int networkType = getNetworkType();
        if ("wifi".equals(getNetworkInfo())) {
            return "WIFI";
        }
        switch (networkType) {
            case 1:
            case 2:
            case 4:
            case 7:
            case 11:
                return "2G";
            case 3:
            case 5:
            case 6:
            case 8:
            case 9:
            case 10:
            case 12:
            case 14:
            case 15:
                return "3G";
            case 13:
            default:
                return "OTHER";
        }
    }

    public int getNetworkType() {
        try {
            TelephonyManager telephonyManager = (TelephonyManager) this.context.getSystemService("phone");
            if (telephonyManager != null) {
                return telephonyManager.getNetworkType();
            }
            return -1;
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackException(PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception trying to get network type", e2);
            return -1;
        }
    }

    public String getPackageName() {
        return this.context.getPackageName();
    }

    public String getScreenHeight() {
        DisplayMetrics displayMetrics = getDisplayMetrics();
        if (displayMetrics != null) {
            return String.valueOf(displayMetrics.heightPixels);
        }
        return null;
    }

    public String getScreenSizeDensity() {
        try {
            DisplayMetrics displayMetrics = getDisplayMetrics();
            if (displayMetrics == null) {
                throw new Exception("display metrics null");
            }
            float f = displayMetrics.density;
            return (this.context.getResources().getConfiguration().screenLayout & 15) + Constants.ACCEPT_TIME_SEPARATOR_SERVER + f;
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception trying to get screen size density", e2);
            return null;
        }
    }

    public String getScreenWidth() {
        DisplayMetrics displayMetrics = getDisplayMetrics();
        if (displayMetrics != null) {
            return String.valueOf(displayMetrics.widthPixels);
        }
        return null;
    }

    public JSONObject getSessionData() {
        return this.sessionInfo.optJSONObject("sessionData");
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public boolean isNetworkAvailable() {
        NetworkInfo activeNetworkInfo = ((ConnectivityManager) this.context.getSystemService("connectivity")).getActiveNetworkInfo();
        return activeNetworkInfo != null && activeNetworkInfo.isConnectedOrConnecting();
    }

    public boolean isPermissionAvailable(String str) {
        try {
            if (this.context.getPackageManager().checkPermission(str, this.context.getPackageName()) == 0) {
                return true;
            }
            this.juspayServices.sdkDebug(LOG_TAG, "Permission not found: " + str);
            return false;
        } catch (Throwable th) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception trying to fetch permission info: " + str + " returning FALSE", th);
            return false;
        }
    }

    public boolean isVerifyAssetsEnabled() {
        return !this.sessionInfo.has(in.juspay.hypersdk.core.Constants.VERIFY_ASSETS) || this.sessionInfo.getBoolean(in.juspay.hypersdk.core.Constants.VERIFY_ASSETS);
    }

    public void logDeviceIdentifiers() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("device_id", getDeviceId());
            jSONObject.put("android_id", getAndroidId());
            this.juspayServices.getSdkTracker().trackContext("device", "info", Labels.Device.IDENTIFIERS, jSONObject);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    public void logSessionInfo() {
        try {
            this.juspayServices.getSdkTracker().trackContext("device", "info", "session_info", this.sessionInfo);
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception while logging ", e2);
        }
    }

    public void removeAttribute(String str) {
        this.sessionInfo.remove(str);
    }

    public void set(String str, String str2) {
        try {
            this.sessionInfo.put(str, str2);
        } catch (Exception e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception while trying to set session attribute", e2);
        }
    }

    public void setBundleParams(JSONObject jSONObject) {
        if (this.bundleParams == null) {
            this.bundleParams = new JSONObject();
        }
        try {
            JSONArray jSONArrayNames = this.bundleParams.names();
            if (jSONArrayNames != null) {
                for (int i = 0; i < jSONArrayNames.length(); i++) {
                    this.bundleParams.remove(jSONArrayNames.getString(i));
                }
            }
            JSONArray jSONArrayNames2 = jSONObject.names();
            if (jSONArrayNames2 != null) {
                for (int i2 = 0; i2 < jSONArrayNames2.length(); i2++) {
                    String string = jSONArrayNames2.getString(i2);
                    this.bundleParams.put(string, jSONObject.get(string));
                }
            }
            set("bundleParams", this.bundleParams.toString());
        } catch (JSONException e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Failed to set bundle parameters", e2);
        }
    }

    public void setSessionId(String str) {
        this.sessionId = str;
        JuspayLogger.d(LOG_TAG, "Session ID: " + str);
    }

    public void updateSessionData(JSONObject jSONObject) {
        this.sessionInfo.remove("sessionData");
        try {
            this.sessionInfo.put("sessionData", jSONObject);
        } catch (JSONException e2) {
            this.juspayServices.sdkDebug(LOG_TAG, "Unable to update sessionInfo: " + e2);
        }
    }
}
