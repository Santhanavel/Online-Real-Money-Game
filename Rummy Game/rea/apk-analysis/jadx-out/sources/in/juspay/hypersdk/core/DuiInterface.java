package in.juspay.hypersdk.core;

import android.app.Activity;
import android.app.KeyguardManager;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import android.webkit.CookieSyncManager;
import android.webkit.JavascriptInterface;
import android.webkit.URLUtil;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.data.JuspayResponseHandler;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.data.SessionInfo;
import in.juspay.hypersdk.services.RemoteAssetService;
import in.juspay.hypersdk.ui.HyperPaymentsCallback;
import in.juspay.hypersdk.ui.JuspayWebView;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.mystique.DynamicUI;
import in.juspay.services.HyperServices;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class DuiInterface extends HyperJsInterface {
    private static final String LOG_TAG = "DuiInterface";
    private Activity activity;
    protected HyperFragment browserFragment;
    private ViewGroup container;
    private final Context context;
    private final DynamicUI dynamicUI;
    private final JuspayServices juspayServices;
    private int lastFocusedEditView;
    protected Map<String, Object> listenerMap;
    private ArrayList<Integer> merchantViewIds;
    private final RemoteAssetService remoteAssetService;
    private final SdkTracker sdkTracker;
    private final SessionInfo sessionInfo;

    public DuiInterface(JuspayServices juspayServices, Activity activity, HyperFragment hyperFragment) {
        super(juspayServices, hyperFragment);
        this.merchantViewIds = new ArrayList<>();
        this.lastFocusedEditView = -1;
        this.juspayServices = juspayServices;
        this.activity = activity;
        this.context = juspayServices.getContext();
        this.sdkTracker = juspayServices.getSdkTracker();
        this.dynamicUI = juspayServices.getDynamicUI();
        this.sessionInfo = juspayServices.getSessionInfo();
        this.remoteAssetService = juspayServices.getRemoteAssetService();
        this.browserFragment = hyperFragment;
        this.listenerMap = new HashMap();
    }

    @JavascriptInterface
    public void addDataToSharedPrefs(String str, String str2) {
        KeyValueStore.write(this.juspayServices, str, str2);
    }

    @JavascriptInterface
    public void attach(String str, String str2, String str3) {
        if (!isHookSupported(str)) {
            JuspayLogger.e(LOG_TAG, "Unsupported hook: " + str);
            return;
        }
        try {
            detach(new String[]{str});
            JuspayDuiHook deliveredSMSReceiver = null;
            if ("SMS_CONSENT".equals(str)) {
                deliveredSMSReceiver = PaymentUtils.getSMSConsent(this.browserFragment, str3);
            } else if (PaymentConstants.SMS_RECEIVE.equals(str)) {
                deliveredSMSReceiver = PaymentUtils.getSMSReceiver(this.browserFragment, str3);
            } else if (PaymentConstants.CLIPBOARD.equals(str)) {
                deliveredSMSReceiver = PaymentUtils.getClipboardListener(this.browserFragment, str3);
            } else if (PaymentConstants.NETWORK_STATUS.equals(str)) {
                deliveredSMSReceiver = PaymentUtils.getConnectivityReceiver(this.browserFragment, str3);
            } else if (PaymentConstants.SEND_SMS.equals(str)) {
                deliveredSMSReceiver = PaymentUtils.getSendSMSReceiver(this.browserFragment, str3);
            } else if (PaymentConstants.DELIVER_SMS.equals(str)) {
                deliveredSMSReceiver = PaymentUtils.getDeliveredSMSReceiver();
            } else {
                this.juspayServices.sdkDebug(LOG_TAG, "Unknown Hook: " + str);
            }
            if (deliveredSMSReceiver == null || this.activity == null) {
                this.juspayServices.sdkDebug(LOG_TAG, "Nothing to attach");
            } else {
                this.listenerMap.put(str, deliveredSMSReceiver);
                deliveredSMSReceiver.attach(this.activity);
            }
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while retrieving arguments", e2);
        }
    }

    @JavascriptInterface
    public void attachMerchantView(final int i, final String str) {
        HyperFragment hyperFragment;
        if (this.activity == null || (hyperFragment = this.browserFragment) == null || hyperFragment.getJuspayCallback() == null) {
            return;
        }
        this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    ViewGroup viewGroup = DuiInterface.this.activity != null ? (ViewGroup) DuiInterface.this.activity.findViewById(i) : null;
                    if (viewGroup == null && DuiInterface.this.container != null) {
                        viewGroup = (ViewGroup) DuiInterface.this.container.findViewById(i);
                    }
                    JuspayCallback juspayCallback = DuiInterface.this.browserFragment.getJuspayCallback();
                    if (viewGroup == null || !(juspayCallback instanceof HyperPaymentsCallback)) {
                        return;
                    }
                    DuiInterface.this.merchantViewIds.add(Integer.valueOf(i));
                    View merchantView = ((HyperPaymentsCallback) juspayCallback).getMerchantView(viewGroup, MerchantViewType.valueOf(str));
                    if (merchantView != null) {
                        viewGroup.addView(merchantView);
                    }
                } catch (Exception e2) {
                    DuiInterface.this.sdkTracker.trackAndLogException(DuiInterface.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while attaching merchant view", e2);
                }
            }
        });
    }

    @Override // in.juspay.hypersdk.core.HyperJsInterface
    @JavascriptInterface
    public String checkPermission(String[] strArr) {
        JSONObject jSONObject = new JSONObject();
        for (int i = 0; i < strArr.length; i++) {
            try {
                jSONObject.put(strArr[i].replace("android.permission.", ""), Utils.checkIfGranted(this.juspayServices, strArr[i]));
            } catch (JSONException e2) {
                this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.READ_SMS_PERMISSION, "Error while inserting in json", e2);
            }
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public String checkReadSMSPermission() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("android.permission.READ_SMS".replace("android.permission.", ""), Utils.checkIfGranted(this.juspayServices, "android.permission.READ_SMS"));
            jSONObject.put("android.permission.RECEIVE_SMS".replace("android.permission.", ""), Utils.checkIfGranted(this.juspayServices, "android.permission.RECEIVE_SMS"));
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.READ_SMS_PERMISSION, "Error while inserting in json", e2);
        }
        return jSONObject.toString();
    }

    public void clearMerchantViews(final Activity activity) {
        if (activity == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.1
            @Override // java.lang.Runnable
            public void run() {
                Iterator it = DuiInterface.this.merchantViewIds.iterator();
                while (it.hasNext()) {
                    View viewFindViewById = activity.findViewById(((Integer) it.next()).intValue());
                    if (viewFindViewById instanceof ViewGroup) {
                        ((ViewGroup) viewFindViewById).removeAllViews();
                    }
                }
            }
        });
    }

    @JavascriptInterface
    public void closeBrowser(String str) {
        reset();
    }

    @JavascriptInterface
    public void detach(String[] strArr) {
        for (String str : strArr) {
            if (this.listenerMap.containsKey(str) && this.activity != null) {
                if (this.listenerMap.get(str) instanceof JuspayDuiHook) {
                    ((JuspayDuiHook) this.listenerMap.get(str)).detach(this.activity);
                }
                this.listenerMap.remove(str);
            }
        }
    }

    @JavascriptInterface
    public void doHandShake(String str, String str2) {
        try {
            this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.JBRIDGE, "dui_interface_do_handshake", "Doing handshake with following parameters: " + str);
            JSONObject jSONObject = new JSONObject(str);
            String string = jSONObject.getString("packageName");
            String string2 = jSONObject.getString("className");
            int i = jSONObject.getInt("code");
            JSONObject jSONObject2 = new JSONObject(jSONObject.getString(PaymentConstants.PAYLOAD));
            Bundle bundle = new Bundle();
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObject2.getString(next));
            }
            MPINUtil.communicate(string, string2, i, bundle, this.browserFragment, str2);
        } catch (Exception e2) {
            MPINUtil.reportBindFailure(-1, this.browserFragment, str2);
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception at doHandShake", e2);
        }
    }

    @JavascriptInterface
    public String execute(String str, String str2, String str3, String str4) {
        try {
            return (!this.listenerMap.containsKey(str) || this.activity == null) ? "" : ((JuspayDuiHook) this.listenerMap.get(str)).execute(this.activity, str2, new JSONObject(str3), str4);
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while executing " + str2 + " with args " + str3, e2);
            return "";
        }
    }

    @JavascriptInterface
    public String fetchFromInbox(String str) {
        Activity activity = this.activity;
        return activity != null ? PaymentUtils.readSmsFromInbox(this.juspayServices, activity, str) : "";
    }

    @JavascriptInterface
    public String getClipboardItems() {
        try {
            ClipboardManager clipboardManager = (ClipboardManager) this.context.getSystemService("clipboard");
            if (clipboardManager != null) {
                return new JSONArray((Collection) ClipboardListener.getClipboardItems(clipboardManager, this.juspayServices)).toString();
            }
            this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.CLIPBOARD, "missing", "clipboardManager");
            return new JSONArray().toString();
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.CLIPBOARD, "Error while trying to get clipboard items", e2);
            return "[]";
        }
    }

    @JavascriptInterface
    public String getConfigVariables() {
        try {
            return PaymentUtils.getConfigVariableDeclarations(this.juspayServices.getContext(), this.juspayServices.getSessionInfo());
        } catch (JSONException e2) {
            JuspayLogger.e(LOG_TAG, "", e2);
            return "var clientId = null;var juspayDeviceId = null;var juspayAndroidId = null;var godelRemotesVersion = null;var godelVersion = null;var buildVersion = null;var os_version = null;";
        }
    }

    @JavascriptInterface
    public String getDataFromSharedPrefs(String str, String str2) {
        return KeyValueStore.read(this.juspayServices, str, str2);
    }

    @JavascriptInterface
    public String getIndexBundleHash(String str) {
        String strReplace = str.replace(".zip", ".jsa");
        try {
            return this.remoteAssetService.getMetadata(strReplace.substring(strReplace.lastIndexOf("/") + 1).replace(".zip", ".jsa")).getString(PaymentConstants.ATTR_HASH_IN_DISK);
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "exception during IndexBundleHash", e2);
            return null;
        }
    }

    @JavascriptInterface
    public String getKeysInSharedPrefs() {
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator<String> it = KeyValueStore.getAll(this.juspayServices).keySet().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next());
            }
            return jSONArray.toString();
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.SHARED_PREF, "Exception while getting all keys from shared prefs", e2);
            return "[]";
        }
    }

    @JavascriptInterface
    public String getNetworkType() {
        return this.sessionInfo.getNetworkInfo();
    }

    @JavascriptInterface
    public String getPackageInfo(String str) {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null) {
            try {
                PackageInfo packageInfo = hyperFragment.getContext().getPackageManager().getPackageInfo(str, 0);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("packageName", packageInfo.packageName);
                jSONObject.put("versionName", packageInfo.versionName);
                jSONObject.put("versionCode", packageInfo.versionCode);
                return jSONObject.toString();
            } catch (Exception e2) {
                this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception at getPackageInfo", e2);
            }
        }
        return "{}";
    }

    @JavascriptInterface
    public String getPaymentDetails() {
        return this.browserFragment.getPaymentSessionInfo().getPaymentDetails().toString();
    }

    @JavascriptInterface
    public float getPixels() {
        Activity activity = this.activity;
        if (activity != null) {
            return activity.getResources().getDisplayMetrics().density;
        }
        return 0.0f;
    }

    @JavascriptInterface
    public int getResourceIdentifier(String str, String str2) {
        try {
            return this.context.getResources().getIdentifier(str, str2, this.context.getPackageName());
        } catch (Exception unused) {
            return 0;
        }
    }

    @JavascriptInterface
    public String getSessionAttribute(String str) {
        return getSessionAttribute(str, "");
    }

    @JavascriptInterface
    public String getSessionDetails() {
        return this.browserFragment.getPaymentSessionInfo().getSessionDetails().toString();
    }

    @Override // in.juspay.hypersdk.core.JsInterface
    @JavascriptInterface
    public String getSessionInfo() {
        this.browserFragment.getPaymentSessionInfo().createSessionDataMap();
        return this.sessionInfo.getSessionData().toString();
    }

    @JavascriptInterface
    public void invokeCallbackInACSWebview(String str, String str2) {
        if (this.browserFragment == null) {
            return;
        }
        final String str3 = String.format("window.__PROXY_FN['%s'](atob('%s'))", str, Base64.encodeToString(str2.getBytes(), 2));
        final JuspayWebView juspayWebView = getJuspayWebView();
        Activity activity = this.activity;
        if (activity == null || juspayWebView == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.5
            @Override // java.lang.Runnable
            public void run() {
                juspayWebView.addJsToWebView(str3);
            }
        });
    }

    @JavascriptInterface
    public void invokeCallbackInDUIWebview(String str, String str2) {
        String str3 = String.format("window.callUICallback('%s',atob('%s'));", str, Base64.encodeToString(str2.getBytes(), 2));
        DynamicUI dynamicUI = this.dynamicUI;
        if (dynamicUI != null) {
            dynamicUI.addJsToWebView(str3);
        }
    }

    @JavascriptInterface
    public void invokeCustomFnInDUIWebview(String str) {
        DynamicUI dynamicUI = this.dynamicUI;
        if (dynamicUI != null) {
            dynamicUI.addJsToWebView(str);
        }
    }

    @JavascriptInterface
    public void invokeFnInDUIWebview(String str, String str2) {
        this.dynamicUI.addJsToWebView(String.format("window[\"onEvent'\"]('%s',atob('%s'))", str, Base64.encodeToString(str2.getBytes(), 2)));
    }

    @JavascriptInterface
    public void invokeFnInDUIWebview(String str, String str2, String str3) {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment == null || hyperFragment.getAcsInterface() == null) {
            return;
        }
        this.browserFragment.getAcsInterface().invoke(str, str2, str3);
    }

    @JavascriptInterface
    public void invokeInACSWebview(String str, String str2) {
        if (this.browserFragment == null) {
            return;
        }
        final String str3 = String.format("javascript:window.onAcsFunctionCalled('%s',atob('%s'))", str, Base64.encodeToString(str2.getBytes(), 2));
        final JuspayWebView juspayWebView = getJuspayWebView();
        Activity activity = this.activity;
        if (activity == null || juspayWebView == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.4
            @Override // java.lang.Runnable
            public void run() {
                juspayWebView.addJsToWebView(str3);
            }
        });
    }

    @JavascriptInterface
    public void invokeInACSWebview(String str, String str2, String str3) {
        Activity activity;
        if (this.browserFragment == null) {
            return;
        }
        final String str4 = String.format("javascript:window.onAcsFunctionCalled('%s',atob('%s'),'%s')", str, Base64.encodeToString(str2.getBytes(), 2), str3);
        final JuspayWebView juspayWebView = getJuspayWebView();
        if (juspayWebView == null || (activity = this.activity) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.3
            @Override // java.lang.Runnable
            public void run() {
                juspayWebView.addJsToWebView(str4);
            }
        });
    }

    @JavascriptInterface
    public String isAppInstalled(String str) {
        String str2;
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment == null) {
            return "false";
        }
        for (ApplicationInfo applicationInfo : hyperFragment.getContext().getPackageManager().getInstalledApplications(0)) {
            if (applicationInfo != null && (str2 = applicationInfo.packageName) != null && str2.equals(str)) {
                return "true";
            }
        }
        return "false";
    }

    @JavascriptInterface
    public String isDeviceSecure() {
        KeyguardManager keyguardManager;
        try {
            if (Build.VERSION.SDK_INT < 23 || (keyguardManager = (KeyguardManager) this.context.getSystemService("keyguard")) == null) {
                return "UNKNOWN";
            }
            return keyguardManager.isDeviceSecure() ? "SECURE" : "NOT_SECURE";
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while checking KeyguardManager.isDeviceSecure()", e2);
            return "UNKNOWN";
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:23:0x004a  */
    @JavascriptInterface
    public boolean isHookSupported(String str) {
        byte b2;
        switch (str) {
            case "NETWORK_STATUS":
                b2 = 3;
                break;
            case "SMS_CONSENT":
                b2 = 1;
                break;
            case "SMS_RECEIVE":
                b2 = 0;
                break;
            case "CLIPBOARD":
                b2 = 2;
                break;
            case "DELIVER_SMS":
                b2 = 5;
                break;
            case "SEND_SMS":
                b2 = 4;
                break;
            default:
                b2 = -1;
                break;
        }
        return b2 == 0 || b2 == 1 || b2 == 2 || b2 == 3 || b2 == 4 || b2 == 5;
    }

    @JavascriptInterface
    public boolean isOnline() {
        NetworkInfo activeNetworkInfo;
        Activity activity = this.activity;
        ConnectivityManager connectivityManager = activity != null ? (ConnectivityManager) activity.getSystemService("connectivity") : null;
        return (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || !activeNetworkInfo.isConnected()) ? false : true;
    }

    @JavascriptInterface
    public void loadUrl(final String str, final String str2) {
        final JuspayWebView juspayWebView = getJuspayWebView();
        Activity activity = this.activity;
        if (activity == null || juspayWebView == null || str == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.10
            @Override // java.lang.Runnable
            public void run() {
                String str3 = str2;
                if (str3 != null) {
                    juspayWebView.postUrl(str, str3.getBytes());
                } else {
                    juspayWebView.loadUrl(str);
                }
            }
        });
    }

    public void onActivityResult(int i, int i2, Intent intent) {
        StringBuilder sb;
        String str;
        for (Object obj : this.listenerMap.values()) {
            if ((obj instanceof ResultAwaitingDuiHook) && ((ResultAwaitingDuiHook) obj).onActivityResult(i, i2, intent)) {
                this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.JBRIDGE, Labels.Android.ON_ACTIVITY_RESULT, "Result consumed by ResultAwaitingDuiHook " + obj.getClass().getName());
                return;
            }
        }
        if (intent != null) {
            JSONObject json = Utils.toJSON(intent.getExtras());
            String strEncodeToString = Base64.encodeToString(json.toString().getBytes(), 2);
            this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.JBRIDGE, Labels.Android.ON_ACTIVITY_RESULT, "Passing data to micro-app. Data is " + json.toString());
            sb = new StringBuilder();
            sb.append("window.onActivityResult('");
            sb.append(i);
            sb.append("', '");
            sb.append(i2);
            sb.append("', atob('");
            sb.append(strEncodeToString);
            str = "'))";
        } else {
            this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.JBRIDGE, Labels.Android.ON_ACTIVITY_RESULT, "Got empty data in onActivityResult. Passing callback to micro-app.");
            sb = new StringBuilder();
            sb.append("window.onActivityResult('");
            sb.append(i);
            sb.append("', '");
            sb.append(i2);
            str = "', '{}')";
        }
        sb.append(str);
        invokeFnInDUIWebview(sb.toString());
    }

    @JavascriptInterface
    public void onDuiReady() {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null) {
            hyperFragment.onDuiReady();
        }
    }

    @Override // in.juspay.hypersdk.core.HyperJsInterface
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        try {
            Object obj = this.listenerMap.get(PaymentConstants.REQUEST_PERMISSION_PREFIX + i);
            if (obj instanceof String) {
                JSONObject jSONObject = new JSONObject();
                for (int i2 = 0; i2 < strArr.length; i2++) {
                    jSONObject.put(strArr[i2].replace("android.permission.", ""), iArr[i2] == 0);
                }
                invokeCallbackInDUIWebview((String) obj, jSONObject.toString());
                return;
            }
            if (!(obj instanceof Handler.Callback)) {
                JuspayLogger.e(LOG_TAG, "callback instance not understandable");
                return;
            }
            Message messageObtain = Message.obtain();
            messageObtain.obj = iArr;
            ((Handler.Callback) obj).handleMessage(messageObtain);
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.ON_REQUEST_PERMISSION_RESULT, "Error while inserting in json", e2);
        }
    }

    @JavascriptInterface
    public void onWebViewReady(String str, String str2) {
        if (URLUtil.isValidUrl(str2)) {
            onWebViewReady(str, str2, null);
        } else {
            this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.ON_WEBVIEW_READY, "valid_url", Boolean.FALSE);
        }
    }

    @JavascriptInterface
    public void onWebViewReady(String str, String str2, String str3) {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null) {
            hyperFragment.onBrowserReady(str2, str3, str);
        }
    }

    @JavascriptInterface
    public void onWebViewReady(String str, String str2, String str3, String str4) {
        if (!str4.equalsIgnoreCase("base64")) {
            HyperFragment hyperFragment = this.browserFragment;
            if (hyperFragment != null) {
                hyperFragment.onBrowserReady(str2, str3, "text/html", "UTF-8", null, str);
                return;
            }
            return;
        }
        try {
            byte[] bArrDecode = Base64.decode(str3, 2);
            if (this.browserFragment != null) {
                this.browserFragment.onBrowserReady(str2, new String(bArrDecode), "text/html", "UTF-8", null, str);
            }
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.ON_WEBVIEW_READY, "Exception while trying to decode content", e2);
        }
    }

    @JavascriptInterface
    public void onWebViewReleased() {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null) {
            hyperFragment.onDuiReleased();
        }
    }

    @JavascriptInterface
    public void openAppWithExplicitIntent(String str, String str2, String str3, int i, int i2) {
        try {
            Bundle bundle = new Bundle();
            bundle.putString(Labels.Device.DATA, str3);
            Intent intent = new Intent();
            if (i2 >= 0) {
                intent.setFlags(i2);
            }
            intent.putExtras(bundle);
            intent.setComponent(new ComponentName(str, str2));
            if (i >= 0 && this.browserFragment != null) {
                this.browserFragment.startActivityForResult(intent, i);
            } else if (this.browserFragment != null) {
                this.browserFragment.startActivity(intent);
            }
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "on method openAppWithExplicitIntent: ", e2);
        }
    }

    @JavascriptInterface
    public void refreshPage() {
        PaymentUtils.refreshPage(getJuspayWebView());
    }

    @JavascriptInterface
    public void requestKeyboardHide() {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.13
                @Override // java.lang.Runnable
                public void run() {
                    SdkTracker sdkTracker;
                    String str;
                    String str2;
                    String str3;
                    String str4;
                    String str5;
                    try {
                        if (DuiInterface.this.browserFragment != null) {
                            View currentFocus = DuiInterface.this.activity.getCurrentFocus();
                            if (currentFocus == null) {
                                currentFocus = DuiInterface.this.activity.getWindow().getDecorView();
                            }
                            InputMethodManager inputMethodManager = (InputMethodManager) DuiInterface.this.activity.getSystemService("input_method");
                            if (inputMethodManager == null || currentFocus.getRootView() == null) {
                                sdkTracker = DuiInterface.this.sdkTracker;
                                str = PaymentConstants.SubCategory.Action.SYSTEM;
                                str2 = "error";
                                str3 = Labels.System.KEYBOARD;
                                str4 = "hidden";
                                str5 = "failed";
                            } else {
                                inputMethodManager.hideSoftInputFromWindow(currentFocus.getRootView().getWindowToken(), 0);
                                sdkTracker = DuiInterface.this.sdkTracker;
                                str = PaymentConstants.SubCategory.Action.SYSTEM;
                                str2 = "info";
                                str3 = Labels.System.KEYBOARD;
                                str4 = "hidden";
                                str5 = "success";
                            }
                        } else {
                            DuiInterface.this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.KEYBOARD, Labels.Device.DATA, "hide");
                            sdkTracker = DuiInterface.this.sdkTracker;
                            str = PaymentConstants.SubCategory.Action.SYSTEM;
                            str2 = "error";
                            str3 = Labels.System.KEYBOARD;
                            str4 = "missing";
                            str5 = "browserFragment";
                        }
                        sdkTracker.trackAction(str, str2, str3, str4, str5);
                    } catch (Exception e2) {
                        DuiInterface.this.sdkTracker.trackAndLogException(DuiInterface.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.KEYBOARD, "Hide Keyboard Exception", e2);
                    }
                }
            });
        }
    }

    @JavascriptInterface
    public void requestKeyboardShow() {
        InputMethodManager inputMethodManager;
        JuspayWebView juspayWebView = getJuspayWebView();
        Activity activity = this.activity;
        if (activity == null || juspayWebView == null || (inputMethodManager = (InputMethodManager) activity.getSystemService("input_method")) == null) {
            return;
        }
        inputMethodManager.showSoftInput(juspayWebView, 1);
    }

    @JavascriptInterface
    public void requestKeyboardShow(final String str) {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.11
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (DuiInterface.this.activity == null || DuiInterface.this.browserFragment == null) {
                            return;
                        }
                        int i = Integer.parseInt(str);
                        InputMethodManager inputMethodManager = (InputMethodManager) DuiInterface.this.activity.getSystemService("input_method");
                        View viewFindViewById = DuiInterface.this.activity.findViewById(i);
                        View viewFindViewById2 = DuiInterface.this.lastFocusedEditView != -1 ? DuiInterface.this.activity.findViewById(DuiInterface.this.lastFocusedEditView) : null;
                        if (inputMethodManager != null && viewFindViewById != null) {
                            if (viewFindViewById2 != null && DuiInterface.this.lastFocusedEditView != i) {
                                viewFindViewById2.clearFocus();
                            }
                            viewFindViewById.requestFocus();
                            inputMethodManager.showSoftInput(viewFindViewById, 1);
                        }
                        if (i != DuiInterface.this.lastFocusedEditView) {
                            DuiInterface.this.lastFocusedEditView = Integer.parseInt(str);
                        }
                    } catch (Exception e2) {
                        DuiInterface.this.sdkTracker.trackAndLogException(DuiInterface.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.KEYBOARD, "Show Keyboard Exception", e2);
                    }
                }
            });
        }
    }

    public void requestPermission(String[] strArr, String str, Handler.Callback callback) {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null) {
            hyperFragment.requestPermissionsCheckingAllowed(strArr, Integer.parseInt(str));
            this.listenerMap.put(PaymentConstants.REQUEST_PERMISSION_PREFIX + str, callback);
        }
    }

    @JavascriptInterface
    public void requestPermission(String[] strArr, String str, String str2) {
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null) {
            hyperFragment.requestPermissionsCheckingAllowed(strArr, Integer.parseInt(str));
            this.listenerMap.put(PaymentConstants.REQUEST_PERMISSION_PREFIX + str, str2);
        }
    }

    @JavascriptInterface
    public void requestSMSPermission(String str) {
        requestPermission(new String[]{"android.permission.READ_SMS", "android.permission.RECEIVE_SMS"}, String.valueOf(7), str);
    }

    public void reset() {
        try {
            ArrayList arrayList = new ArrayList();
            for (String str : this.listenerMap.keySet()) {
                if (this.listenerMap.get(str) instanceof JuspayDuiHook) {
                    arrayList.add(str);
                }
            }
            detach((String[]) arrayList.toArray(new String[arrayList.size()]));
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Exception while removing Dui Hooks", e2);
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:17:0x0039  */
    @JavascriptInterface
    public void runInJuspayBrowser(String str, final String str2, final String str3) {
        byte b2;
        String str4;
        HyperFragment hyperFragment;
        JSONObject bundleParameters;
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        switch (str) {
            case "onBundleLoaded":
                b2 = 1;
                break;
            case "onError":
                b2 = 0;
                break;
            case "onEvent":
                b2 = 3;
                break;
            case "onStartWaitingDialogCreated":
                b2 = 2;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            str4 = "not_loaded";
        } else {
            if (b2 != 1) {
                if (b2 == 2) {
                    Activity activity = this.activity;
                    if (activity == null || this.browserFragment == null) {
                        return;
                    }
                    activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.6
                        @Override // java.lang.Runnable
                        public void run() {
                            try {
                                View viewFindViewById = DuiInterface.this.activity.findViewById(Integer.parseInt(str2));
                                if (DuiInterface.this.browserFragment.getJuspayCallback() == null || !(DuiInterface.this.browserFragment.getJuspayCallback() instanceof HyperPaymentsCallback)) {
                                    return;
                                }
                                ((HyperPaymentsCallback) DuiInterface.this.browserFragment.getJuspayCallback()).onStartWaitingDialogCreated(viewFindViewById);
                            } catch (Exception e2) {
                                sdkTracker.trackAndLogException(DuiInterface.LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "Exception while trying to find a view", e2);
                            }
                        }
                    });
                    return;
                }
                if (b2 != 3) {
                    SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "missing", str);
                    return;
                }
                HyperFragment hyperFragment2 = this.browserFragment;
                String str5 = Labels.HyperSdk.PREFETCH;
                if (hyperFragment2 == null) {
                    try {
                        if (new JSONObject(str2).getString("event").equals("onJOSReady")) {
                            HyperServices.prefetchOnEvent(Labels.HyperSdk.PREFETCH);
                            return;
                        }
                        return;
                    } catch (JSONException e2) {
                        sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "error while dealing with json onEvent " + str2, e2);
                        return;
                    }
                }
                try {
                    if (new JSONObject(str2).optString("event", "").equals("onJOSReady")) {
                        if (this.browserFragment.getPreFetchMode()) {
                            hyperFragment = this.browserFragment;
                            bundleParameters = this.browserFragment.getBundleParameters();
                        } else {
                            hyperFragment = this.browserFragment;
                            str5 = Labels.HyperSdk.INITIATE;
                            bundleParameters = this.browserFragment.getBundleParameters();
                        }
                        hyperFragment.onMerchantEvent(str5, bundleParameters);
                        return;
                    }
                } catch (JSONException e3) {
                    sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "error while dealing with json onEvent", e3);
                }
                new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.7
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            if (DuiInterface.this.browserFragment.getJuspayCallback() == null || !(DuiInterface.this.browserFragment.getJuspayCallback() instanceof HyperPaymentsCallback)) {
                                return;
                            }
                            ((HyperPaymentsCallback) DuiInterface.this.browserFragment.getJuspayCallback()).onEvent(new JSONObject(str2), new JuspayResponseHandler() { // from class: in.juspay.hypersdk.core.DuiInterface.7.1
                                @Override // in.juspay.hypersdk.data.JuspayResponseHandler
                                public void onError(String str6) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("status", "onError");
                                        try {
                                            jSONObject.put(PaymentConstants.PAYLOAD, new JSONObject(str6));
                                        } catch (Exception unused) {
                                            jSONObject.put(PaymentConstants.PAYLOAD, str6);
                                        }
                                        DuiInterface.this.invokeCallbackInDUIWebview(str3, jSONObject.toString());
                                    } catch (Exception e4) {
                                        sdkTracker.trackAndLogException(DuiInterface.LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "Exception while manipulating JSON", e4);
                                    }
                                }

                                @Override // in.juspay.hypersdk.data.JuspayResponseHandler
                                public void onResponse(Bundle bundle) {
                                    onResponse(Utils.toJSON(bundle).toString());
                                }

                                @Override // in.juspay.hypersdk.data.JuspayResponseHandler
                                public void onResponse(String str6) {
                                    try {
                                        JSONObject jSONObject = new JSONObject();
                                        jSONObject.put("status", "onResponse");
                                        try {
                                            jSONObject.put(PaymentConstants.PAYLOAD, new JSONObject(str6));
                                        } catch (Exception unused) {
                                            jSONObject.put(PaymentConstants.PAYLOAD, str6);
                                        }
                                        DuiInterface.this.invokeCallbackInDUIWebview(str3, jSONObject.toString());
                                    } catch (Exception e4) {
                                        sdkTracker.trackException(PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "Exception while manipulating JSON", e4);
                                    }
                                }

                                @Override // java.lang.Runnable
                                public void run() {
                                }
                            });
                        } catch (Exception e4) {
                            sdkTracker.trackAndLogException(DuiInterface.LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.RUN_IN_JUSPAY_BROWSER, "Exception in onEvent handler", e4);
                        }
                    }
                });
                return;
            }
            str4 = "loaded";
        }
        updateLoaded(str2, str4);
    }

    @JavascriptInterface
    public void runInJuspayWebView(final String str) {
        Activity activity;
        final JuspayWebView juspayWebView = getJuspayWebView();
        if (this.browserFragment == null || juspayWebView == null || (activity = this.activity) == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.8
            /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
            /* JADX WARN: Code duplicated, block: B:26:0x0050  */
            @Override // java.lang.Runnable
            public void run() {
                switch (str) {
                    case "requestNumericKeyboardShow":
                        juspayWebView.requestNumericKeyboardShow();
                        break;
                    case "requestPhoneKeyboardShow":
                        juspayWebView.requestPhoneKeyboardShow();
                        break;
                    case "requestPasswordKeyboardShow":
                        juspayWebView.requestPasswordKeyboardShow();
                        break;
                    case "reload":
                        PaymentUtils.refreshPage(juspayWebView);
                        break;
                    case "goBack":
                        juspayWebView.goBack();
                        break;
                    case "goForward":
                        juspayWebView.goForward();
                        break;
                    case "loadFirstPage":
                        DuiInterface.this.browserFragment.loadPage();
                        break;
                    default:
                        SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.RUN_IN_JUSPAY_WEBVIEW, "missing", str);
                        break;
                }
            }
        });
    }

    @JavascriptInterface
    public void runInJuspayWebView(final String str, final String str2) {
        final JuspayWebView juspayWebView = getJuspayWebView();
        Activity activity = this.activity;
        if (activity == null || juspayWebView == null) {
            return;
        }
        activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.9
            /* JADX WARN: Code duplicated, block: B:14:0x006c  */
            /* JADX WARN: Code duplicated, block: B:19:? A[RETURN, SYNTHETIC] */
            @Override // java.lang.Runnable
            public void run() {
                Throwable th;
                SdkTracker sdkTracker;
                String str3;
                String str4;
                String str5;
                String str6;
                String str7;
                String str8;
                try {
                    String strValueOf = String.valueOf(juspayWebView.getClass().getMethod(str, null).invoke(juspayWebView, null));
                    if (str2 != null) {
                        DuiInterface.this.invokeCallbackInDUIWebview(str2, strValueOf);
                    }
                } catch (IllegalAccessException e2) {
                    th = e2;
                    sdkTracker = DuiInterface.this.sdkTracker;
                    str3 = DuiInterface.LOG_TAG;
                    str4 = PaymentConstants.LogCategory.ACTION;
                    str5 = PaymentConstants.SubCategory.Action.SYSTEM;
                    str6 = Labels.System.RUN_IN_JUSPAY_WEBVIEW;
                    str7 = "Not allowed to access";
                    sdkTracker.trackAndLogException(str3, str4, str5, str6, str7, th);
                    str8 = str2;
                    if (str8 != null) {
                        DuiInterface.this.invokeCallbackInDUIWebview(str8, "");
                    }
                } catch (NoSuchMethodException e3) {
                    th = e3;
                    sdkTracker = DuiInterface.this.sdkTracker;
                    str3 = DuiInterface.LOG_TAG;
                    str4 = PaymentConstants.LogCategory.ACTION;
                    str5 = PaymentConstants.SubCategory.Action.SYSTEM;
                    str6 = Labels.System.RUN_IN_JUSPAY_WEBVIEW;
                    str7 = "Method Not found";
                    sdkTracker.trackAndLogException(str3, str4, str5, str6, str7, th);
                    str8 = str2;
                    if (str8 != null) {
                        DuiInterface.this.invokeCallbackInDUIWebview(str8, "");
                    }
                } catch (InvocationTargetException e4) {
                    th = e4;
                    sdkTracker = DuiInterface.this.sdkTracker;
                    str3 = DuiInterface.LOG_TAG;
                    str4 = PaymentConstants.LogCategory.ACTION;
                    str5 = PaymentConstants.SubCategory.Action.SYSTEM;
                    str6 = Labels.System.RUN_IN_JUSPAY_WEBVIEW;
                    str7 = "Error while Invoking";
                    sdkTracker.trackAndLogException(str3, str4, str5, str6, str7, th);
                    str8 = str2;
                    if (str8 != null) {
                        DuiInterface.this.invokeCallbackInDUIWebview(str8, "");
                    }
                }
            }
        });
    }

    public void setActivity(Activity activity) {
        this.activity = activity;
    }

    @JavascriptInterface
    public void setCardBrand(String str) {
        this.browserFragment.getPaymentSessionInfo().setPaymentDetails("card_brand", str);
    }

    @JavascriptInterface
    public void setConfig(String str) {
        try {
            this.browserFragment.setConfig(new JSONObject(str));
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Error while capturing config json", e2);
        }
    }

    public void setContainer(ViewGroup viewGroup) {
        this.container = viewGroup;
    }

    @JavascriptInterface
    public void setIsRupaySupportedAdded(boolean z) {
        PaymentUtils.setIsRupaySupportedAdded(z);
    }

    @JavascriptInterface
    public void setSessionDetails(String str, String str2) {
        this.browserFragment.getPaymentSessionInfo().addToSessionDetails(str, str2);
    }

    @JavascriptInterface
    public void setSessionInfo() {
    }

    @JavascriptInterface
    public String shouldShowRequestPermissionRationale(String str) {
        try {
            if (this.activity == null || Build.VERSION.SDK_INT < 23) {
                return null;
            }
            return String.valueOf(this.activity.shouldShowRequestPermissionRationale(str));
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PERMISSION, "Exception while checking shouldShowRequestPermissionRationale", e2);
            return null;
        }
    }

    @JavascriptInterface
    public void storeCookies() {
        CookieSyncManager.getInstance().sync();
    }

    @JavascriptInterface
    public void suppressKeyboard() {
        Activity activity = this.activity;
        if (activity != null) {
            activity.runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.core.DuiInterface.12
                @Override // java.lang.Runnable
                public void run() {
                    DuiInterface.this.activity.getWindow().setSoftInputMode(3);
                }
            });
        }
    }

    @JavascriptInterface
    public void updateLoaded(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        String string = "";
        try {
            JSONObject jSONObject = new JSONObject(str);
            string = jSONObject.has("fileName") ? jSONObject.getString("fileName") : "";
            JSONObject jSONObject2 = new JSONObject(getDataFromSharedPrefs(PaymentConstants.JP_HASH_AND_STATUS, "{}"));
            JSONObject jSONObject3 = new JSONObject();
            if (jSONObject2.has(string)) {
                jSONObject3 = jSONObject2.getJSONObject(string);
            } else {
                SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.SYSTEM, PaymentConstants.LogLevel.CRITICAL, Labels.HyperSdk.AUTO_FALLBACK, "loaded", "hash doesn't have a filename");
            }
            jSONObject3.put("status", str2);
            jSONObject2.put(string, jSONObject3);
            addDataToSharedPrefs(PaymentConstants.JP_HASH_AND_STATUS, jSONObject2.toString());
            JuspayLogger.d(LOG_TAG, "udpateLoaded: ");
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.AUTO_FALLBACK, "Exception while updating the loaded status for file " + string, e2);
        }
    }
}
