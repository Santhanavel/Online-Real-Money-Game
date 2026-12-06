package in.juspay.hypersdk;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.ViewGroup;
import android.view.ViewManager;
import android.view.ViewParent;
import android.view.WindowInsets;
import android.webkit.CookieManager;
import android.webkit.WebView;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import in.juspay.hypersdk.core.AcsInterface;
import in.juspay.hypersdk.core.Constants;
import in.juspay.hypersdk.core.DuiInterface;
import in.juspay.hypersdk.core.GodelJsInterface;
import in.juspay.hypersdk.core.JBridge;
import in.juspay.hypersdk.core.JuspayCallback;
import in.juspay.hypersdk.core.JuspayCoreLib;
import in.juspay.hypersdk.core.JuspayLogger;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.JuspayWebViewConfigurationCallback;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.MPINUtil;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.PaymentUtils;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.core.SmsConsentHandler;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.data.PaymentSessionInfo;
import in.juspay.hypersdk.services.FileProviderService;
import in.juspay.hypersdk.services.RemoteAssetService;
import in.juspay.hypersdk.services.SdkConfigService;
import in.juspay.hypersdk.ui.ActivityLaunchDelegate;
import in.juspay.hypersdk.ui.DefaultActivityLaunchDelegate;
import in.juspay.hypersdk.ui.DefaultRequestPermissionDelegate;
import in.juspay.hypersdk.ui.HyperPaymentsCallback;
import in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter;
import in.juspay.hypersdk.ui.JuspayPaymentsCallback;
import in.juspay.hypersdk.ui.JuspayWebChromeClient;
import in.juspay.hypersdk.ui.JuspayWebView;
import in.juspay.hypersdk.ui.JuspayWebViewClient;
import in.juspay.hypersdk.ui.RequestPermissionDelegate;
import in.juspay.hypersdk.utils.IntegrationUtils;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.hypersdk.utils.network.NetUtils;
import in.juspay.mystique.DynamicUI;
import in.juspay.services.HyperServices;
import java.io.File;
import java.io.UnsupportedEncodingException;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HyperFragment extends Fragment {
    private static final String LOG_TAG = "HyperFragment";
    private static final long ON_EXCEPTION_GODEL_OFF_STICKINESS = 86400000;
    private AcsInterface acsInterface;
    private Activity activity;
    private boolean bootLoaderDownloadAttempted;
    private JSONObject bundleParameters;
    private FrameLayout duiContainer;
    private DuiInterface duiInterface;
    private boolean duiLoaded;
    private DynamicUI dynamicUI;
    private boolean isPreFetchMode;
    private boolean isWebViewAdded;
    private JuspayCallback juspayCallback;
    private JuspayServices juspayServices;
    private JuspayWebView juspayWebView;
    private Bundle juspayWebviewState;
    private PaymentSessionInfo paymentSessionInfo;
    private SmsConsentHandler smsConsentHandler;
    private JuspayWebChromeClient webChromeClient;
    private JuspayWebViewClient webViewClient;
    private JuspayWebViewConfigurationCallback webViewConfigurationCallback;
    private boolean paused = false;
    private int requestCode = -1;
    private boolean isLoggingEndpointSandbox = false;
    private JSONObject config = new JSONObject();
    private List<String> allowedDeeplinkPackages = new ArrayList();
    private List<String> disallowedPermissions = new ArrayList();
    private ActivityLaunchDelegate activityLaunchDelegate = new DefaultActivityLaunchDelegate(this);
    private RequestPermissionDelegate requestPermissionDelegate = new DefaultRequestPermissionDelegate(this);

    private boolean addIfPrefetchAndReturnStatus(SdkTracker sdkTracker) {
        if (!this.isPreFetchMode) {
            return true;
        }
        JSONObject bundleParameters = getBundleParameters();
        if (bundleParameters == null) {
            bundleParameters = new JSONObject();
        }
        try {
            bundleParameters.put("pre_fetch", "true");
            setBundleParameters(bundleParameters);
            return true;
        } catch (JSONException e2) {
            JuspayLogger.e(LOG_TAG, "Error writing to JSON", e2);
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.HYPER_FRAGMENT, "failed_during_add_if_prefetch", e2);
            return false;
        }
    }

    private void addInSharedPref(Intent intent, int i, int i2, SdkTracker sdkTracker) {
        JSONObject jSONObject = new JSONObject();
        if (intent != null) {
            jSONObject = Utils.toJSON(intent.getExtras());
        }
        try {
            KeyValueStore.write(this.juspayServices, "jus_oar_" + i, new JSONObject().put("resultCode", i2).put("in/juspay/godel/data", jSONObject.toString()).toString());
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.SHARED_PREF, "key", "jus_oar_" + i);
        } catch (JSONException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.SHARED_PREF, "Failed to store intent response of onActivityResult in Shared Prefs", e2);
        }
    }

    private FrameLayout createSubLayout(Activity activity) {
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        frameLayout.setVisibility(this.isPreFetchMode ? 8 : 0);
        return frameLayout;
    }

    private void doHeadCalls() {
        new Thread() { // from class: in.juspay.hypersdk.HyperFragment.2
            @Override // java.lang.Thread, java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObjectOptJSONObject = HyperFragment.this.bundleParameters != null ? HyperFragment.this.bundleParameters.optJSONObject(PaymentConstants.PAYLOAD) : null;
                    JSONObject jSONObjectOptJSONObject2 = HyperFragment.this.juspayServices.getSdkConfigService().getSdkConfig().optJSONObject("headURLs");
                    if (jSONObjectOptJSONObject != null && jSONObjectOptJSONObject2 != null) {
                        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optString(PaymentConstants.ENV, "production").equals(PaymentConstants.ENVIRONMENT.SANDBOX) ? jSONObjectOptJSONObject2.optJSONArray(PaymentConstants.ENVIRONMENT.SANDBOX) : jSONObjectOptJSONObject2.optJSONArray("production");
                        if (jSONArrayOptJSONArray != null && (HyperFragment.this.duiInterface instanceof JBridge)) {
                            NetUtils netUtils = ((JBridge) HyperFragment.this.duiInterface).getNetUtils(false);
                            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                                netUtils.doHead(jSONArrayOptJSONArray.get(i).toString(), null, null);
                            }
                        }
                    }
                } catch (Exception e2) {
                    SdkTracker.trackAndLogBootException(HyperFragment.LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.NETWORK, Labels.HyperSdk.HYPER_FRAGMENT, "Exception while trying to make head calls to urls", e2);
                }
            }
        }.start();
    }

    private Bundle extractBundle() {
        Bundle arguments = getArguments() != null ? getArguments() : new Bundle();
        this.requestCode = arguments.getInt("requestCode", -1);
        return arguments;
    }

    private JSONObject extractBundleParameters() {
        JSONObject bundleParameters = getBundleParameters() != null ? getBundleParameters() : Utils.toJSON(extractBundle());
        this.bundleParameters = bundleParameters;
        this.requestCode = bundleParameters.optInt("requestCode", -1);
        return this.bundleParameters;
    }

    public static void firstTimeSetup(Context context, JuspayServices juspayServices) {
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        PaymentConstants.setBuildId("jus_" + IntegrationUtils.getSdkInfo(context).getSdkVersion() + "_" + getBuildVersion(context));
        String sdkName = juspayServices.getSdkInfo().getSdkName();
        FileProviderService fileProviderService = juspayServices.getFileProviderService();
        RemoteAssetService remoteAssetService = juspayServices.getRemoteAssetService();
        if (KeyValueStore.read(context, sdkName, PaymentConstants.BUILD_ID, "false").equals("false")) {
            sdkTracker.trackLifecycle("hypersdk", "info", Labels.HyperSdk.FIRST_TIME_SETUP, "started", null);
            KeyValueStore.write(context, sdkName, PaymentConstants.BUILD_ID, "true");
            KeyValueStore.remove(context, sdkName, "asset_metadata.json");
            File file = new File(context.getDir("juspay", 0), "payments");
            if (file.exists()) {
                Utils.deleteRecursive(file);
            }
            File file2 = new File(context.getDir("juspay", 0), fileProviderService.appendSdkNameAndVersion("manifest.json"));
            File file3 = new File(context.getDir("juspay", 0), fileProviderService.appendSdkNameAndVersion("v1-boot_loader.jsa"));
            Utils.deleteRecursive(new File(context.getDir("juspay", 0), fileProviderService.appendSdkNameAndVersion("v1-config.jsa")));
            Utils.deleteRecursive(file2);
            Utils.deleteRecursive(file3);
            try {
                remoteAssetService.getMetadata("manifest.json");
                sdkTracker.trackLifecycle("hypersdk", "info", Labels.HyperSdk.FIRST_TIME_SETUP, "completed", null);
                new File(context.getCacheDir(), "juspay-logs-queue.dat").delete();
                new File(context.getCacheDir(), "temp-logs-queue.dat").delete();
                new File(context.getCacheDir(), "juspay-pre-logs-queue.dat").delete();
            } catch (Exception e2) {
                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.FIRST_TIME_SETUP, "Exception while fetching meta-data for manifest.json file", e2);
            }
        }
    }

    private static String getBootloaderEndpoint(Context context, JSONObject jSONObject) {
        return String.format(Constants.BOOTLOADER_REMOTE_ASSET_PATH_FORMAT, (jSONObject == null || !jSONObject.optBoolean(PaymentConstants.BETA_ASSETS, false)) ? "release" : "beta", context.getString(R.string.remotes_version));
    }

    @Keep
    public static String getBuildVersion(Context context) {
        return context.getString(R.string.godel_build_version);
    }

    private static boolean hasPackageEverExisted(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        int i = Build.VERSION.SDK_INT;
        Iterator<ApplicationInfo> it = packageManager.getInstalledApplications(8192).iterator();
        while (it.hasNext()) {
            if (it.next().packageName.equals(str)) {
                return true;
            }
        }
        return false;
    }

    private void initializeJuspayWebview(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        JuspayWebView juspayWebView = this.juspayWebView;
        String str5 = PaymentConstants.SubCategory.Action.SYSTEM;
        if (juspayWebView == null) {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "started", context);
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
            JuspayWebView juspayWebView2 = new JuspayWebView(context);
            this.juspayWebView = juspayWebView2;
            juspayWebView2.setId(R.id.juspay_browser_view);
            this.juspayWebView.setLayoutParams(layoutParams);
            this.juspayWebView.setHorizontalScrollBarEnabled(false);
            this.juspayWebView.setVerticalScrollBarEnabled(false);
            FileProviderService fileProviderService = this.juspayServices.getFileProviderService();
            this.isWebViewAdded = false;
            this.paymentSessionInfo.setPaymentDetails(getBundleParameters() != null ? getBundleParameters() : new JSONObject());
            fileProviderService.addToFileCacheWhiteList("acs.jsa");
            prepareWebView(context);
            DuiInterface duiInterface = this.duiInterface;
            if (duiInterface != null) {
                duiInterface.setJuspayWebView(this.juspayWebView);
                return;
            }
            str5 = PaymentConstants.SubCategory.Action.SYSTEM;
            str = "error";
            str2 = Labels.System.INITIALISE_JUSPAY_WEBVIEW;
            str3 = "missing";
            str4 = "DuiInterface";
        } else {
            str = "error";
            str2 = Labels.System.INITIALISE_JUSPAY_WEBVIEW;
            str3 = "missing";
            str4 = "JuspayWebView";
        }
        sdkTracker.trackAction(str5, str, str2, str3, str4);
    }

    private void injectWebView(FrameLayout frameLayout) {
        JuspayWebView juspayWebView;
        if (frameLayout == null || (juspayWebView = this.juspayWebView) == null || frameLayout.findViewById(juspayWebView.getId()) != null || this.isWebViewAdded) {
            return;
        }
        frameLayout.addView(this.juspayWebView, 0);
        this.isWebViewAdded = true;
    }

    private boolean isClientWhitelistedForWebViewAccess(String str) {
        JuspayServices juspayServices = this.juspayServices;
        JSONObject sdkConfig = juspayServices != null ? juspayServices.getSdkConfigService().getSdkConfig() : SdkConfigService.getCachedSdkConfig();
        if (sdkConfig == null) {
            return false;
        }
        JSONArray jSONArrayOptJSONArray = Utils.optJSONArray(Utils.optJSONObject(Utils.optJSONObject(sdkConfig, "godelConfig"), "webViewAccess"), "whitelistedClientIds");
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                if (str.contains(jSONArrayOptJSONArray.getString(i))) {
                    return true;
                }
            } catch (JSONException e2) {
                this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.GODEL_WEBVIEW_WHITELIST, "Failed to read whitelisted config", e2);
            }
        }
        return false;
    }

    public static boolean isPackageExisting(Context context, String str) {
        PackageManager packageManager = context.getPackageManager();
        if (packageManager == null) {
            return false;
        }
        Iterator<ApplicationInfo> it = packageManager.getInstalledApplications(0).iterator();
        while (it.hasNext()) {
            if (it.next().packageName.equals(str)) {
                return true;
            }
        }
        return false;
    }

    public static boolean isWebViewInstalled(Context context) {
        int i = Build.VERSION.SDK_INT;
        if (i <= 21) {
            JuspayLogger.d(LOG_TAG, "WebView always present for " + Build.VERSION.SDK_INT);
            return true;
        }
        try {
            if (i >= 26) {
                JuspayLogger.d(LOG_TAG, "WebView package name - " + ((PackageInfo) Objects.requireNonNull(WebView.getCurrentWebViewPackage())).packageName);
                return isPackageExisting(context, ((PackageInfo) Objects.requireNonNull(WebView.getCurrentWebViewPackage())).packageName);
            }
            PackageInfo packageInfo = (PackageInfo) Class.forName("android.webkit.WebViewFactory").getMethod("getLoadedPackageInfo", new Class[0]).invoke(null, new Object[0]);
            JuspayLogger.d(LOG_TAG, "WebView package name - " + packageInfo.packageName);
            return isPackageExisting(context, packageInfo.packageName);
        } catch (Exception unused) {
            JuspayLogger.d(LOG_TAG, "WebView default package name - check if com.google.android.webview is present or atleast it's never installed indicating the package never existed to get updated.");
            JuspayLogger.d(LOG_TAG, "WebView isExisting: " + isPackageExisting(context, "com.google.android.webview"));
            JuspayLogger.d(LOG_TAG, "WebView hasExisted: " + hasPackageEverExisted(context, "com.google.android.webview"));
            return isPackageExisting(context, "com.google.android.webview") || !hasPackageEverExisted(context, "com.google.android.webview");
        }
    }

    public static void prefetchBootLoaderFile(Context context, JSONObject jSONObject, JuspayServices juspayServices) {
        String str;
        if (juspayServices == null || context == null) {
            str = "juspayServices";
        } else {
            RemoteAssetService remoteAssetService = juspayServices.getRemoteAssetService();
            if (remoteAssetService != null) {
                remoteAssetService.renewFile(context, getBootloaderEndpoint(context, jSONObject), null);
                return;
            }
            str = "remoteAssetService";
        }
        SdkTracker.trackBootLifecycle("hypersdk", "error", Labels.HyperSdk.HYPER_FRAGMENT, "missing", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void resetInterfaces() {
        if (getDuiInterface() != null) {
            getDuiInterface().reset();
        }
    }

    private void setupAllowedDeeplinkPackages(JSONObject jSONObject) {
        JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
        if (jSONObjectOptJSONObject == null) {
            return;
        }
        JSONArray jSONArrayOptJSONArray = jSONObjectOptJSONObject.optJSONArray("allowedDeepLinkPackages");
        this.allowedDeeplinkPackages.clear();
        if (jSONArrayOptJSONArray != null) {
            for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                String strOptString = jSONArrayOptJSONArray.optString(i);
                if (strOptString != null) {
                    this.allowedDeeplinkPackages.add(strOptString);
                }
            }
        }
    }

    private boolean shouldDisableGodel(Context context) {
        long jCurrentTimeMillis;
        if (context == null) {
            return false;
        }
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        if (!KeyValueStore.contains(this.juspayServices, "GODEL_EXCEPTION_OFF")) {
            return false;
        }
        JSONObject config = getConfig();
        long jOptLong = ON_EXCEPTION_GODEL_OFF_STICKINESS;
        if (config != null) {
            jOptLong = config.optLong("ON_EXCEPTION_GODEL_OFF_STICKINESS", ON_EXCEPTION_GODEL_OFF_STICKINESS);
        }
        long j = jOptLong;
        try {
            jCurrentTimeMillis = System.currentTimeMillis() - Long.parseLong(KeyValueStore.read(this.juspayServices, "GODEL_EXCEPTION_OFF", String.valueOf(System.currentTimeMillis())));
        } catch (NumberFormatException e2) {
            jCurrentTimeMillis = System.currentTimeMillis();
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.USER, Labels.User.SHOULD_DISABLE_GODEL, "Failed while parsing number", e2);
        }
        sdkTracker.trackAction(PaymentConstants.SubCategory.Action.USER, "info", Labels.User.SHOULD_DISABLE_GODEL, "exception_info", KeyValueStore.read(this.juspayServices, "EXCEPTION_INFO", null));
        if (jCurrentTimeMillis <= j) {
            return true;
        }
        KeyValueStore.remove(this.juspayServices, "GODEL_EXCEPTION_OFF");
        KeyValueStore.remove(this.juspayServices, "EXCEPTION_OFF");
        return false;
    }

    private void turnOffGodelIfNeeded() {
        if (shouldDisableGodel(getAttachedActivity())) {
            this.paymentSessionInfo.setGodelDisabled(PaymentConstants.GodelOffReasons.ON_GODEL_EXCEPTION);
        }
        if (!PaymentUtils.hasTelephonyService(this.juspayServices)) {
            this.juspayServices.sdkDebug(LOG_TAG, "No telephony service found.. disabling JB");
            this.paymentSessionInfo.setGodelDisabled(PaymentConstants.GodelOffReasons.TELEPHONY_NOT_FOUND);
        }
        PaymentUtils.switchOffGodelIfLowOnMemory(this, this.juspayServices, this.paymentSessionInfo);
    }

    private void udpateJuspayWebviewStateAndActivityRecreatedState(Bundle bundle) {
        boolean z = false;
        try {
            if (bundle != null) {
                this.juspayWebviewState = bundle.getBundle("juspay_webview");
                z = true;
            } else {
                this.juspayWebviewState = null;
                if (!this.isPreFetchMode) {
                    HyperServices.exitPreFetch((FragmentActivity) getAttachedActivity());
                }
            }
            if (getBundleParameters() != null) {
                getBundleParameters().put("activity_recreated", Boolean.toString(z));
            }
        } catch (JSONException e2) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, PaymentConstants.SubCategory.LifeCycle.ANDROID, Labels.Android.ON_CREATE_VIEW, "during update state", e2);
        }
    }

    private boolean validateWebviewInstall(Context context) {
        if (isWebViewInstalled(context)) {
            return true;
        }
        exitOnError(new Intent().putExtra(PaymentConstants.PAYLOAD, "{\"status\":\"FAILURE\",\"message\":\"error - com.google.android.webview not found\"}"));
        return false;
    }

    public void addWebView(String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        if (getContext() == null) {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.ADD_WEBVIEW, "missing", "Context");
            return;
        }
        initializeJuspayWebview(getContext());
        FrameLayout frameLayout = null;
        try {
            frameLayout = (FrameLayout) getAttachedActivity().findViewById(Integer.parseInt(str));
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.ADD_WEBVIEW, "Exception while trying to attach WebView", e2);
        }
        if (frameLayout == null) {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.ADD_WEBVIEW, "missing", "view");
        } else {
            turnOffGodelIfNeeded();
            injectWebView(frameLayout);
        }
    }

    public void backPressHandler(boolean z) {
        if (getDuiInterface() == null) {
            onBackPressedCopy();
            return;
        }
        this.duiInterface.requestKeyboardHide();
        getDuiInterface().invokeFnInDUIWebview("onBackPressed", "{\"shouldShowBackPressDialog\":" + z + "}");
    }

    protected DuiInterface createDuiInterface() {
        return new JBridge(this.juspayServices, getAttachedActivity(), this);
    }

    public void destroy() {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        sdkTracker.trackLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_DESTROY, "Clearing ACS interface and DUI interface.", null);
        AcsInterface acsInterface = this.acsInterface;
        if (acsInterface != null) {
            acsInterface.invoke("onDestroy", "{}");
            this.acsInterface = null;
        }
        DuiInterface duiInterface = this.duiInterface;
        if (duiInterface != null) {
            duiInterface.onWebViewReleased();
            this.duiInterface.closeBrowser("fragment being detached");
            this.duiInterface = null;
        }
        if (this.smsConsentHandler != null) {
            getAttachedActivity().unregisterReceiver(this.smsConsentHandler);
            this.smsConsentHandler = null;
        }
        MPINUtil.closeAllConnections(getContext());
        sdkTracker.trackLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_DESTROY, "Clearing JuspayServices instance.", null);
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices != null) {
            juspayServices.destroy();
            this.juspayServices = null;
        }
        FrameLayout frameLayout = this.duiContainer;
        if (frameLayout != null) {
            if (frameLayout.getParent() instanceof ViewGroup) {
                ((ViewGroup) this.duiContainer.getParent()).removeView(this.duiContainer);
            }
            this.duiContainer = null;
        }
        if (this.activity != null) {
            this.activity = null;
        }
    }

    public void exit() {
        getAttachedActivity().runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.HyperFragment.4
            @Override // java.lang.Runnable
            public void run() {
                HyperFragment.this.config = null;
                HyperFragment.this.resetInterfaces();
                HyperFragment.this.resetWebView();
            }
        });
    }

    public void exitApp(final int i, String str) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        sdkTracker.trackAction("hypersdk", "info", Labels.HyperSdk.EXIT_APP, "started", Labels.HyperSdk.HYPER_FRAGMENT);
        if (this.juspayCallback == null) {
            sdkTracker.trackLifecycle("hypersdk", PaymentConstants.LogLevel.CRITICAL, Labels.HyperSdk.EXIT_APP, "integration_error", "JuspayCallback is null");
            JuspayLogger.e("Integration Error", "juspayCallback is null");
            return;
        }
        final Intent intent = new Intent();
        intent.putExtra(PaymentConstants.PAYLOAD, str);
        if (Looper.getMainLooper().getThread() == Thread.currentThread()) {
            this.juspayCallback.onResult(this.requestCode, i, intent);
        } else {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: in.juspay.hypersdk.HyperFragment.3
                @Override // java.lang.Runnable
                public void run() {
                    HyperFragment.this.juspayCallback.onResult(HyperFragment.this.requestCode, i, intent);
                }
            });
        }
        sdkTracker.trackLifecycle("hypersdk", "info", Labels.HyperSdk.EXIT_APP, "completed", null);
    }

    @Keep
    protected void exitOnError(Intent intent) {
        if (this.juspayCallback != null) {
            this.juspayCallback.onResult(extractBundleParameters().optInt("requestCode", -1), 0, intent);
        }
    }

    public AcsInterface getAcsInterface() {
        return this.acsInterface;
    }

    public List<String> getAllowedDeeplinkPackages() {
        return this.allowedDeeplinkPackages;
    }

    public Activity getAttachedActivity() {
        return (!isAdded() || getActivity() == null) ? this.activity : getActivity();
    }

    protected String getBaseUrl() {
        return "file:///android_asset/base.html";
    }

    public JSONObject getBundleParameters() {
        return this.bundleParameters;
    }

    public JSONObject getConfig() {
        return this.config;
    }

    @Override // androidx.fragment.app.Fragment
    public Context getContext() {
        Context context = super.getContext();
        return context == null ? JuspayCoreLib.getApplicationContext() : context;
    }

    public DuiInterface getDuiInterface() {
        return this.duiInterface;
    }

    public JuspayCallback getJuspayCallback() {
        return this.juspayCallback;
    }

    public JuspayServices getJuspayServices() {
        return this.juspayServices;
    }

    public PaymentSessionInfo getPaymentSessionInfo() {
        return this.paymentSessionInfo;
    }

    public boolean getPreFetchMode() {
        return this.isPreFetchMode;
    }

    public RequestPermissionDelegate getRequestPermissionDelegate() {
        return this.requestPermissionDelegate;
    }

    public SmsConsentHandler getSmsConsentHandler() {
        return this.smsConsentHandler;
    }

    public void insetUpdated(WindowInsets windowInsets) {
        float f;
        float stableInsetLeft;
        float systemWindowInsetRight;
        float systemWindowInsetBottom;
        float systemWindowInsetLeft;
        float stableInsetRight;
        float stableInsetBottom;
        Activity activity = this.activity;
        if (activity == null || this.dynamicUI == null) {
            return;
        }
        float f3 = -1.0f;
        if (Build.VERSION.SDK_INT >= 20) {
            float f4 = activity.getResources().getDisplayMetrics().density;
            float systemWindowInsetTop = windowInsets.getSystemWindowInsetTop() / f4;
            systemWindowInsetRight = windowInsets.getSystemWindowInsetRight() / f4;
            systemWindowInsetBottom = windowInsets.getSystemWindowInsetBottom() / f4;
            systemWindowInsetLeft = windowInsets.getSystemWindowInsetLeft() / f4;
            if (Build.VERSION.SDK_INT >= 21) {
                float stableInsetTop = windowInsets.getStableInsetTop() / f4;
                stableInsetRight = windowInsets.getStableInsetRight() / f4;
                stableInsetBottom = windowInsets.getStableInsetBottom() / f4;
                stableInsetLeft = windowInsets.getStableInsetLeft() / f4;
                f = stableInsetTop;
                f3 = systemWindowInsetTop;
            } else {
                f3 = systemWindowInsetTop;
                f = -1.0f;
                stableInsetLeft = -1.0f;
            }
            this.dynamicUI.addJsToWebView("window.insetUpdated(" + f3 + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + systemWindowInsetRight + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + systemWindowInsetBottom + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + systemWindowInsetLeft + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + f + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + stableInsetRight + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + stableInsetBottom + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + stableInsetLeft + ",)");
        }
        f = -1.0f;
        stableInsetLeft = -1.0f;
        systemWindowInsetRight = -1.0f;
        systemWindowInsetBottom = -1.0f;
        systemWindowInsetLeft = -1.0f;
        stableInsetRight = -1.0f;
        stableInsetBottom = -1.0f;
        this.dynamicUI.addJsToWebView("window.insetUpdated(" + f3 + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + systemWindowInsetRight + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + systemWindowInsetBottom + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + systemWindowInsetLeft + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + f + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + stableInsetRight + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + stableInsetBottom + com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP + stableInsetLeft + ",)");
    }

    public boolean isDuiLoaded() {
        return this.duiLoaded;
    }

    public boolean isNetworkAvailable(Context context) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            NetworkInfo activeNetworkInfo = connectivityManager != null ? connectivityManager.getActiveNetworkInfo() : null;
            return activeNetworkInfo != null && activeNetworkInfo.isConnected();
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.IS_NETWORK_AVAILABLE, "network failure", e2);
            return false;
        }
    }

    public boolean isOnPause() {
        return this.paused;
    }

    public void loadPage() {
        if (getBundleParameters().has(PaymentConstants.URL)) {
            loadPage("file:///android_assets/juspay/acs_blank.html", null);
        } else {
            loadPage(getBundleParameters().optString(PaymentConstants.URL), getBundleParameters().optString(PaymentConstants.POST_DATA));
        }
    }

    public void loadPage(String str, String str2) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            getBundleParameters().put(PaymentConstants.URL, str);
            getBundleParameters().put(PaymentConstants.POST_DATA, str2);
        } catch (JSONException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.System.LOAD_PAGE, "Failed to write to JSON bundle parameters", e2);
        }
        JuspayWebView juspayWebView = this.juspayWebView;
        if (juspayWebView == null) {
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.LOAD_PAGE, "missing", "JuspayWebView");
        } else if (str2 != null) {
            juspayWebView.postUrl(str, str2.getBytes());
        } else {
            juspayWebView.loadUrl(str);
        }
    }

    protected JuspayWebChromeClient newWebChromeClient() {
        return new JuspayWebChromeClient(this);
    }

    protected JuspayWebViewClient newWebViewClient(JuspayWebView juspayWebView) {
        return new JuspayWebViewClient(this, juspayWebView);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        udpateJuspayWebviewStateAndActivityRecreatedState(bundle);
        super.onActivityCreated(bundle);
        if (getContext() == null) {
            SdkTracker.trackBootLifecycle("hypersdk", PaymentConstants.LogLevel.CRITICAL, Labels.HyperSdk.HYPER_FRAGMENT, "on_activity_created", "Hyper Fragment context is null. Should not happen.");
            exitOnError(new Intent().putExtra(PaymentConstants.PAYLOAD, "{\"status\":\"FAILURE\", \"message\":\"Fragment context is null\"}"));
        } else if (this.juspayServices == null) {
            start(getAttachedActivity());
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        String str;
        String str2;
        String str3;
        String str4;
        Object json;
        super.onActivityResult(i, i2, intent);
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices == null) {
            return;
        }
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        addInSharedPref(intent, i, i2, sdkTracker);
        if (i2 == -1) {
            sdkTracker.trackLifecycle("hypersdk", "info", Labels.Android.ON_ACTIVITY_RESULT, "result_code", "RESULT_OK");
            if (intent != null && intent.getExtras() != null) {
                json = Utils.toJSON(intent.getExtras());
                str = "hypersdk";
                str2 = "info";
                str3 = Labels.Android.ON_ACTIVITY_RESULT;
                str4 = "result_code";
                sdkTracker.trackLifecycle(str, str2, str3, str4, json);
            }
        } else if (i2 == 0) {
            str = "hypersdk";
            str2 = "info";
            str3 = Labels.Android.ON_ACTIVITY_RESULT;
            str4 = "result_code";
            json = "RESULT_CANCELLED";
            sdkTracker.trackLifecycle(str, str2, str3, str4, json);
        }
        DuiInterface duiInterface = this.duiInterface;
        if (duiInterface != null) {
            duiInterface.onActivityResult(i, i2, intent);
        } else {
            SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.SYSTEM, PaymentConstants.LogLevel.CRITICAL, Labels.Android.ON_ACTIVITY_RESULT, "dui_interface_missing", "DUI Interface is missing in HyperFragment#onActivityResult method.");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof Activity) {
            this.activity = (Activity) context;
        }
    }

    public void onBackPressed() {
        SdkTracker sdkTracker;
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices == null || (sdkTracker = juspayServices.getSdkTracker()) == null) {
            SdkTracker.trackBootLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.BACK_PRESSED, "class", "hyperFragment");
        } else {
            sdkTracker.trackLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.BACK_PRESSED, "class", "hyperFragment");
        }
        backPressHandler(true);
    }

    public void onBackPressedCopy() {
        DynamicUI dynamicUI = this.dynamicUI;
        if (dynamicUI != null) {
            dynamicUI.addJsToWebView("window.onBackPressed()");
        }
    }

    public void onBrowserReady(final String str, final String str2, final String str3) {
        getAttachedActivity().runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.HyperFragment.5
            @Override // java.lang.Runnable
            public void run() {
                HyperFragment.this.addWebView(str3);
                if (HyperFragment.this.juspayWebviewState == null || HyperFragment.this.juspayWebviewState.size() == 0) {
                    HyperFragment.this.loadPage(str, str2);
                } else if (HyperFragment.this.juspayWebView != null) {
                    HyperFragment.this.juspayWebView.restoreState(HyperFragment.this.juspayWebviewState);
                }
            }
        });
    }

    public void onBrowserReady(final String str, final String str2, final String str3, final String str4, final String str5, final String str6) {
        final SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        getAttachedActivity().runOnUiThread(new Runnable() { // from class: in.juspay.hypersdk.HyperFragment.6
            @Override // java.lang.Runnable
            public void run() {
                HyperFragment.this.addWebView(str6);
                if ((HyperFragment.this.juspayWebviewState == null || HyperFragment.this.juspayWebviewState.size() == 0) && HyperFragment.this.juspayWebView != null) {
                    HyperFragment.this.juspayWebView.loadDataWithBaseURL(str, str2, str3, str4, str5);
                } else if (HyperFragment.this.juspayWebView != null) {
                    HyperFragment.this.juspayWebView.restoreState(HyperFragment.this.juspayWebviewState);
                } else {
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.ON_BROWSER_READY, "missing", "JuspayWebView");
                }
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        SdkTracker.trackBootLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_DESTROY, "started", null);
        AcsInterface acsInterface = this.acsInterface;
        if (acsInterface != null) {
            acsInterface.invoke("onDestroy", "{}");
        }
        SmsConsentHandler smsConsentHandler = this.smsConsentHandler;
        if (smsConsentHandler != null) {
            smsConsentHandler.unregisterConsent();
            this.smsConsentHandler = null;
        }
        super.onDestroy();
    }

    public void onDuiReady() {
        this.duiLoaded = true;
        this.juspayServices.getSdkTracker().trackLifecycle("hypersdk", "info", Labels.HyperSdk.ON_DUI_READY, "class", LOG_TAG);
    }

    public void onDuiReleased() {
        this.juspayServices.getSdkTracker().trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.ON_DUI_RELEASED, "exit_sdk", JSONObject.NULL);
        exit();
    }

    public void onMerchantEvent(JSONObject jSONObject) {
        onMerchantEvent("default", jSONObject);
    }

    public boolean onMerchantEvent(String str, JSONObject jSONObject) {
        String str2;
        if (str.equals(Labels.HyperSdk.PROCESS)) {
            setupAllowedDeeplinkPackages(jSONObject);
        }
        try {
            str2 = String.format("window.onMerchantEvent('%s',decodeURIComponent('%s'));", str, URLEncoder.encode(jSONObject.toString(), "UTF-8").replace("+", "%20"));
        } catch (UnsupportedEncodingException unused) {
            str2 = String.format("window.onMerchantEvent('%s',atob('%s'));", str, Base64.encodeToString(jSONObject.toString().getBytes(), 2));
            JuspayLogger.e(LOG_TAG, "Failed to encode using URLEncoder");
        }
        DuiInterface duiInterface = this.duiInterface;
        if (duiInterface != null) {
            duiInterface.invokeCustomFnInDUIWebview(str2);
            return true;
        }
        JuspayLogger.e(LOG_TAG, "duiInterface not Found on Merchant Event");
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices == null) {
            super.onPause();
            return;
        }
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        this.paused = true;
        sdkTracker.trackLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_PAUSE, "class", LOG_TAG);
        if (getDuiInterface() != null) {
            getDuiInterface().invokeFnInDUIWebview("onPause", "{}");
        }
        AcsInterface acsInterface = this.acsInterface;
        if (acsInterface != null) {
            acsInterface.invoke("onPause", "{}");
        }
        super.onPause();
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        this.juspayServices.getSdkTracker().trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.ON_REQUEST_PERMISSION_RESULT, Labels.Device.DATA, "requestCode = [" + i + "],permissions = [" + Arrays.toString(strArr) + "], grantResults = [" + Arrays.toString(iArr) + "]");
        DuiInterface duiInterface = this.duiInterface;
        if (duiInterface != null) {
            duiInterface.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        this.paused = false;
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices == null) {
            return;
        }
        juspayServices.getSdkTracker().trackLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_RESUME, "class", LOG_TAG);
        if (getDuiInterface() != null) {
            getDuiInterface().invokeFnInDUIWebview("onResume", "{}");
        }
        AcsInterface acsInterface = this.acsInterface;
        if (acsInterface != null) {
            acsInterface.invoke("onResume", "{}");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices == null) {
            super.onSaveInstanceState(bundle);
            return;
        }
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        if (getDuiInterface() != null) {
            getDuiInterface().invokeFnInDUIWebview("OnSaveInstanceState", "{}");
        }
        if (this.juspayWebView != null) {
            Bundle bundle2 = new Bundle();
            this.juspayWebviewState = bundle2;
            this.juspayWebView.saveState(bundle2);
            bundle.putBundle("juspay_webview", this.juspayWebviewState);
        }
        super.onSaveInstanceState(bundle);
        sdkTracker.trackLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_SAVE_INSTANCE_STATE, "began", null);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        SdkTracker.trackBootLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.ON_STOP, "class", LOG_TAG);
        super.onStop();
        if (getDuiInterface() != null) {
            getDuiInterface().invokeFnInDUIWebview("onStop", "{}");
        }
        AcsInterface acsInterface = this.acsInterface;
        if (acsInterface != null) {
            acsInterface.invoke("onStop", "{}");
        }
    }

    @SuppressLint({"SetJavaScriptEnabled", "AddJavascriptInterface"})
    protected void prepareWebView(Context context) {
        String str;
        String str2;
        String str3;
        String str4;
        JSONObject jSONObject;
        JuspayWebViewConfigurationCallback juspayWebViewConfigurationCallback;
        JuspayWebViewClient juspayWebViewClientNewWebViewClient = this.webViewClient;
        if (juspayWebViewClientNewWebViewClient == null) {
            juspayWebViewClientNewWebViewClient = newWebViewClient(this.juspayWebView);
        }
        this.webViewClient = juspayWebViewClientNewWebViewClient;
        JuspayWebChromeClient juspayWebChromeClientNewWebChromeClient = this.webChromeClient;
        if (juspayWebChromeClientNewWebChromeClient == null) {
            juspayWebChromeClientNewWebChromeClient = newWebChromeClient();
        }
        this.webChromeClient = juspayWebChromeClientNewWebChromeClient;
        this.acsInterface = new AcsInterface(this, this.juspayServices);
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        JuspayWebView juspayWebView = this.juspayWebView;
        if (juspayWebView != null) {
            juspayWebView.getSettings().setJavaScriptEnabled(true);
            this.juspayWebView.getSettings().setDomStorageEnabled(true);
            this.juspayWebView.addJavascriptInterface(this.acsInterface, "ACSGatekeeper");
            JSONObject jSONObject2 = null;
            try {
                jSONObject2 = extractBundleParameters().getJSONObject(PaymentConstants.PAYLOAD);
                if (jSONObject2.optBoolean("godel_receive_merchant_messages")) {
                    this.juspayWebView.addJavascriptInterface(new GodelJsInterface(this), "GodelInterface");
                }
                jSONObject = jSONObject2;
            } catch (JSONException e2) {
                jSONObject = jSONObject2;
                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.INITIALISE_JUSPAY_WEBVIEW, "Initiate payload is missing", e2);
            }
            this.juspayWebView.setDefaultWebViewClient(this.webViewClient);
            this.juspayWebView.setDefaultWebChromeClient(this.webChromeClient);
            this.juspayWebView.getSettings().setAppCacheMaxSize(5242880L);
            this.juspayWebView.getSettings().setAppCachePath(context.getApplicationContext().getCacheDir().getAbsolutePath());
            this.juspayWebView.getSettings().setAllowFileAccess(true);
            this.juspayWebView.getSettings().setAppCacheEnabled(true);
            this.juspayWebView.getSettings().setCacheMode(-1);
            if (Build.VERSION.SDK_INT >= 21) {
                sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "enabling_third_party_cookies", Boolean.TRUE);
                CookieManager.getInstance().setAcceptThirdPartyCookies(this.juspayWebView, true);
            }
            if (!isNetworkAvailable(context)) {
                sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "no_network", "Setting web view to load from cache if there is no network");
                this.juspayWebView.getSettings().setCacheMode(1);
            }
            if (getBundleParameters() == null) {
                return;
            }
            if (getBundleParameters().has("clearCookies") && getBundleParameters().optBoolean("clearCookies")) {
                sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "clearing", "cookies");
                PaymentUtils.clearCookies(this.juspayServices);
            }
            if (jSONObject == null || !isClientWhitelistedForWebViewAccess(jSONObject.optString(PaymentConstants.CLIENT_ID_CAMEL, "")) || (juspayWebViewConfigurationCallback = this.webViewConfigurationCallback) == null) {
                return;
            }
            juspayWebViewConfigurationCallback.configureJuspayWebView(this.juspayWebView);
            str = PaymentConstants.SubCategory.Action.SYSTEM;
            str2 = "info";
            str3 = Labels.System.GODEL_WEBVIEW_WHITELIST;
            str4 = "configured";
        } else {
            str = PaymentConstants.SubCategory.Action.SYSTEM;
            str2 = "error";
            str3 = Labels.System.INITIALISE_JUSPAY_WEBVIEW;
            str4 = "missing";
        }
        sdkTracker.trackAction(str, str2, str3, str4, "JuspayWebView");
    }

    public void removeActivityAndContainer() {
        DuiInterface duiInterface = this.duiInterface;
        if (duiInterface instanceof JBridge) {
            duiInterface.clearMerchantViews(this.activity);
        }
        this.activity = null;
        FrameLayout frameLayout = this.duiContainer;
        if (frameLayout != null) {
            ViewParent parent = frameLayout.getParent();
            if (parent instanceof ViewGroup) {
                ((ViewGroup) parent).removeView(this.duiContainer);
            }
            this.duiContainer = null;
        }
        DuiInterface duiInterface2 = this.duiInterface;
        if (duiInterface2 instanceof JBridge) {
            duiInterface2.setActivity(null);
        }
        JuspayServices juspayServices = this.juspayServices;
        if (juspayServices != null) {
            juspayServices.setContainer(null);
            this.juspayServices.updateActivity(null);
        }
    }

    public void requestPermissionsCheckingAllowed(String[] strArr, int i) {
        ArrayList arrayList = new ArrayList();
        for (String str : strArr) {
            if (!this.disallowedPermissions.contains(str)) {
                arrayList.add(str);
            }
        }
        getRequestPermissionDelegate().requestPermission((String[]) arrayList.toArray(new String[0]), i);
    }

    public void resetSmsConsentHandler() {
        SmsConsentHandler smsConsentHandler = this.smsConsentHandler;
        if (smsConsentHandler != null) {
            smsConsentHandler.unregisterConsent();
        }
        SmsConsentHandler smsConsentHandler2 = new SmsConsentHandler(this.activity, this.juspayServices) { // from class: in.juspay.hypersdk.HyperFragment.7
            @Override // in.juspay.hypersdk.core.SmsConsentHandler
            public void resetConsentHandler() {
                HyperFragment.this.resetSmsConsentHandler();
            }
        };
        this.smsConsentHandler = smsConsentHandler2;
        smsConsentHandler2.setIntentReceivedCallback(null);
    }

    protected void resetWebView() {
        this.juspayServices.getSdkTracker();
        JuspayWebView juspayWebView = this.juspayWebView;
        if (juspayWebView != null) {
            juspayWebView.setDefaultWebChromeClient(juspayWebView.getWebChromeClient());
            JuspayWebView juspayWebView2 = this.juspayWebView;
            juspayWebView2.setDefaultWebViewClient(juspayWebView2.getWebViewClient());
            this.juspayWebView.stopLoading();
            this.juspayWebView.removeJavascriptInterface("ACSGatekeeper");
            this.juspayWebView.clearHistory();
            this.juspayWebView.destroy();
            if (this.juspayWebView.getParent() != null) {
                ((ViewManager) this.juspayWebView.getParent()).removeView(this.juspayWebView);
            }
            this.juspayWebView = null;
            this.webViewClient = null;
            this.webChromeClient = null;
            this.isWebViewAdded = false;
        } else {
            SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.Android.RESET_WEBVIEW, "missing", "JuspayWebView");
        }
        DuiInterface duiInterface = this.duiInterface;
        if (duiInterface != null) {
            duiInterface.setJuspayWebView(null);
        }
        this.duiLoaded = false;
        this.juspayWebviewState = null;
    }

    public void setActivityLaunchDelegate(ActivityLaunchDelegate activityLaunchDelegate) {
        this.activityLaunchDelegate = activityLaunchDelegate;
    }

    @Override // androidx.fragment.app.Fragment
    public void setArguments(Bundle bundle) {
        super.setArguments(bundle);
        setBundleParameters(Utils.toJSON(bundle));
    }

    public void setAssetManagementFlag(Activity activity) {
        if (activity != null) {
            KeyValueStore.write(activity.getApplicationContext(), activity.getString(R.string.godel_app_name), PaymentConstants.ASSET_MANAGE, "true");
        }
    }

    public void setBundleParameters(JSONObject jSONObject) {
        this.bundleParameters = jSONObject;
        if (jSONObject == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(PaymentConstants.PAYLOAD);
            if (jSONObject2.has("disallowedPermissions")) {
                JSONArray jSONArray = jSONObject2.getJSONArray("disallowedPermissions");
                this.disallowedPermissions = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    this.disallowedPermissions.add(jSONArray.getString(i));
                }
            }
            if (jSONObject2.has(PaymentConstants.ENV)) {
                this.isLoggingEndpointSandbox = jSONObject2.getString(PaymentConstants.ENV).toLowerCase().equals(PaymentConstants.ENVIRONMENT.SANDBOX);
            }
            setUpMerchantFragments(jSONObject2);
        } catch (JSONException e2) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.USER, "missing_payload", "Missing payload in parameters", e2);
        }
    }

    public <T extends HyperPaymentsCallback & JuspayCallback> void setCallback(T t2) {
        setJuspayCallback(HyperPaymentsCallbackAdapter.createDelegate(t2));
    }

    public void setConfig(JSONObject jSONObject) {
        this.config = jSONObject;
    }

    public void setContainerAndActivity(Activity activity, ViewGroup viewGroup) {
        if (activity != null) {
            DuiInterface duiInterface = this.duiInterface;
            if (duiInterface instanceof JBridge) {
                duiInterface.clearMerchantViews(this.activity);
                this.duiInterface.setActivity(activity);
            }
            this.activity = activity;
            if (viewGroup != null) {
                FrameLayout frameLayoutCreateSubLayout = createSubLayout(activity);
                viewGroup.addView(frameLayoutCreateSubLayout);
                FrameLayout frameLayout = this.duiContainer;
                if (frameLayout != null && (frameLayout.getParent() instanceof ViewGroup)) {
                    ((ViewGroup) this.duiContainer.getParent()).removeView(this.duiContainer);
                }
                this.duiContainer = frameLayoutCreateSubLayout;
                DuiInterface duiInterface2 = this.duiInterface;
                if (duiInterface2 instanceof JBridge) {
                    duiInterface2.setContainer(viewGroup);
                }
                JuspayServices juspayServices = this.juspayServices;
                if (juspayServices != null) {
                    juspayServices.setContainer(frameLayoutCreateSubLayout);
                }
            }
        }
    }

    public void setHyperCallback(JuspayCallback juspayCallback) {
        setJuspayCallback(HyperPaymentsCallbackAdapter.createJuspayDelegate(juspayCallback));
    }

    public void setHyperCallback(HyperPaymentsCallback hyperPaymentsCallback) {
        setJuspayCallback(HyperPaymentsCallbackAdapter.createHyperDelegate(hyperPaymentsCallback));
    }

    @Keep
    public void setHyperPaymentsCallBack(HyperPaymentsCallback hyperPaymentsCallback) {
        this.juspayCallback = HyperPaymentsCallbackAdapter.createHyperDelegate(hyperPaymentsCallback);
    }

    public void setJuspayCallback(JuspayCallback juspayCallback) {
        if (juspayCallback instanceof JuspayPaymentsCallback) {
            setJuspayCallback(HyperPaymentsCallbackAdapter.createJuspayPaymentsDelegate((JuspayPaymentsCallback) juspayCallback));
        } else {
            this.juspayCallback = juspayCallback;
        }
    }

    public void setPreFetchMode(boolean z) {
        this.isPreFetchMode = z;
    }

    public void setRequestPermissionDelegate(RequestPermissionDelegate requestPermissionDelegate) {
        this.requestPermissionDelegate = requestPermissionDelegate;
    }

    public void setUpMerchantFragments(JSONObject jSONObject) {
        JuspayServices juspayServices;
        if (!jSONObject.has(PaymentConstants.FRAGMENT_VIEW_GROUPS) || this.activity == null || (juspayServices = this.juspayServices) == null || juspayServices.getDynamicUI() == null) {
            return;
        }
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(PaymentConstants.FRAGMENT_VIEW_GROUPS);
            Iterator<String> itKeys = jSONObject2.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                Object objOpt = jSONObject2.opt(next);
                if (objOpt instanceof ViewGroup) {
                    FrameLayout frameLayoutCreateSubLayout = createSubLayout(this.activity);
                    ((ViewGroup) objOpt).addView(frameLayoutCreateSubLayout);
                    jSONObject2.put(next, this.juspayServices.getDynamicUI().addToContainerList(frameLayoutCreateSubLayout));
                }
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @Keep
    public void setWebViewClient(JuspayWebViewClient juspayWebViewClient) {
        this.webViewClient = juspayWebViewClient;
        JuspayWebView juspayWebView = this.juspayWebView;
        if (juspayWebView != null) {
            juspayWebView.setWebViewClient(juspayWebViewClient);
        }
    }

    public void setWebViewConfigurationCallback(JuspayWebViewConfigurationCallback juspayWebViewConfigurationCallback) {
        this.webViewConfigurationCallback = juspayWebViewConfigurationCallback;
    }

    protected void start(Activity activity) {
        try {
            this.duiLoaded = false;
            JuspayServices juspayServices = new JuspayServices(activity, this.duiContainer, new String[]{getBaseUrl()});
            this.juspayServices = juspayServices;
            juspayServices.setSdkTrackerEndpointSandbox(Boolean.valueOf(this.isLoggingEndpointSandbox));
            SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
            sdkTracker.trackLifecycle("hypersdk", "info", Labels.HyperSdk.HYPER_FRAGMENT, "juspay_service", "created");
            if (!validateWebviewInstall(activity.getApplicationContext())) {
                sdkTracker.trackLifecycle("hypersdk", "error", Labels.HyperSdk.HYPER_FRAGMENT, "webview_installed", Boolean.FALSE);
                return;
            }
            sdkTracker.trackLifecycle("hypersdk", "info", Labels.HyperSdk.HYPER_FRAGMENT, "webview_installed", Boolean.TRUE);
            if (addIfPrefetchAndReturnStatus(sdkTracker)) {
                this.paymentSessionInfo = new PaymentSessionInfo(this, this.juspayServices);
                firstTimeSetup(activity, this.juspayServices);
                JSONObject jSONObjectExtractBundleParameters = extractBundleParameters();
                this.juspayServices.start(jSONObjectExtractBundleParameters);
                this.dynamicUI = this.juspayServices.getDynamicUI();
                DuiInterface duiInterfaceCreateDuiInterface = createDuiInterface();
                this.duiInterface = duiInterfaceCreateDuiInterface;
                this.dynamicUI.addJavascriptInterface(duiInterfaceCreateDuiInterface, "JBridge");
                if (!this.bootLoaderDownloadAttempted) {
                    this.bootLoaderDownloadAttempted = true;
                    prefetchBootLoaderFile(getContext(), jSONObjectExtractBundleParameters, this.juspayServices);
                }
                try {
                    if (activity.getPackageManager().checkPermission("android.permission.READ_SMS", "com.google.android.gms") == 0) {
                        SmsConsentHandler smsConsentHandler = new SmsConsentHandler(activity, this.juspayServices) { // from class: in.juspay.hypersdk.HyperFragment.1
                            @Override // in.juspay.hypersdk.core.SmsConsentHandler
                            public void resetConsentHandler() {
                                HyperFragment.this.resetSmsConsentHandler();
                            }
                        };
                        this.smsConsentHandler = smsConsentHandler;
                        smsConsentHandler.setIntentReceivedCallback(null);
                    }
                } catch (Exception e2) {
                    SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.HYPER_FRAGMENT, "Exception happened while initializing", e2);
                }
                doHeadCalls();
                String baseUrl = getBaseUrl();
                this.dynamicUI.loadURL(baseUrl);
                sdkTracker.trackLifecycle("hypersdk", "info", Labels.HyperSdk.HYPER_FRAGMENT, "url_loaded", baseUrl);
            }
        } catch (Exception e3) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.HYPER_FRAGMENT, "Exception happened while initializing", e3);
            exitOnError(new Intent().putExtra(PaymentConstants.PAYLOAD, "{\"status\":\"FAILURE\",\"message\":\"error while initializing\"}"));
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i) {
        startActivityForResult(intent, i, null, true);
    }

    @Override // androidx.fragment.app.Fragment
    public void startActivityForResult(Intent intent, int i, Bundle bundle) {
        startActivityForResult(intent, i, bundle, true);
    }

    public void startActivityForResult(Intent intent, int i, Bundle bundle, boolean z) {
        if (z) {
            this.activityLaunchDelegate.startActivityForResult(intent, i, bundle);
        } else {
            super.startActivityForResult(intent, i, bundle);
        }
    }
}
