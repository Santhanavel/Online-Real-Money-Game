package in.juspay.services;

import android.R;
import android.content.Context;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Base64;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import android.webkit.WebViewClient;
import android.widget.FrameLayout;
import androidx.annotation.Keep;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.m;
import androidx.fragment.app.w;
import androidx.lifecycle.Lifecycle;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.core.DuiInterface;
import in.juspay.hypersdk.core.JBridge;
import in.juspay.hypersdk.core.JuspayCoreLib;
import in.juspay.hypersdk.core.JuspayLogger;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.JuspayWebViewConfigurationCallback;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.LogPusher;
import in.juspay.hypersdk.core.MerchantViewType;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.JuspayResponseHandler;
import in.juspay.hypersdk.data.JuspayResponseHandlerDummyImpl;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.ui.ActivityLaunchDelegate;
import in.juspay.hypersdk.ui.HyperPaymentsCallback;
import in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter;
import in.juspay.hypersdk.ui.JuspayPaymentsCallback;
import in.juspay.hypersdk.ui.RequestPermissionDelegate;
import in.juspay.hypersdk.utils.IntegrationUtils;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.mystique.DynamicUI;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
@Keep
public class HyperServices {
    private static final String CRASHED = "CRASHED";
    private static final String LOG_TAG = "HyperServices";
    private static final String REQUEST_ID = "requestId";
    private static DuiInterface duiInterface;
    private static JuspayServices preFetchJuspayServices;
    private static JSONObject prefetchBundleParams;
    private String activeTag;
    protected FragmentActivity activity;
    private HashMap<WeakReference<FragmentActivity>, String> activityIds;
    private ActivityLaunchDelegate activityLaunchDelegate;
    protected ViewGroup container;
    private String currentActivityId;
    protected HyperFragment fragment;
    private boolean fragmentAttachFailed;
    private final String fragmentTag;
    private a hyperExceptionHandler;
    private boolean initiateCalled;
    protected boolean isDUIReady;
    protected boolean jpConsumingBackPress;
    protected HyperPaymentsCallback merchantCallback;
    private final Queue<JSONObject> queue;
    private String requestId;
    private RequestPermissionDelegate requestPermissionDelegate;
    private JuspayWebViewConfigurationCallback webViewConfigurationCallback;

    private static class a implements Thread.UncaughtExceptionHandler {
        private WeakReference<HyperServices> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Thread.UncaughtExceptionHandler f5743b;

        a(HyperServices hyperServices) {
            this.a = new WeakReference<>(hyperServices);
            SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.EXCEPTION_HANDLER, "ExceptionHandler", "created HyperExceptionHandler");
        }

        public void a() {
            this.f5743b = Thread.getDefaultUncaughtExceptionHandler();
            Thread.setDefaultUncaughtExceptionHandler(this);
            SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.EXCEPTION_HANDLER, "ExceptionHandler", "registered HyperExceptionHandler as default uncaught exception handler");
        }

        public void b() {
            Thread.UncaughtExceptionHandler uncaughtExceptionHandler = this.f5743b;
            if (uncaughtExceptionHandler == null || !(uncaughtExceptionHandler instanceof a)) {
                Thread.setDefaultUncaughtExceptionHandler(this.f5743b);
            }
            this.a = new WeakReference<>(null);
            this.f5743b = null;
            SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.EXCEPTION_HANDLER, "ExceptionHandler", "destroyed HyperExceptionHandler and registered merchant's exception handler as default");
        }

        @Override // java.lang.Thread.UncaughtExceptionHandler
        public void uncaughtException(Thread thread, Throwable th) {
            HyperServices hyperServices = this.a.get();
            if (hyperServices != null) {
                JuspayLogger.w("UncaughtExceptionHandler", "sending crash to tracker");
                hyperServices.uncaughtException(thread, th);
            }
            if (this.f5743b != null) {
                JuspayLogger.w("UncaughtExceptionHandler", "forwarding crash to merchant");
                this.f5743b.uncaughtException(thread, th);
            } else {
                JuspayLogger.e("UncaughtExceptionHandler", "merchant exception handler not found, exiting");
                System.exit(1);
            }
        }
    }

    @Keep
    public HyperServices(Context context) {
        this.queue = new LinkedList();
        this.fragmentTag = UUID.randomUUID().toString();
        JuspayCoreLib.setApplicationContext(context.getApplicationContext());
        this.activityIds = new HashMap<>();
    }

    @Keep
    public HyperServices(FragmentActivity fragmentActivity) {
        this(fragmentActivity, (ViewGroup) fragmentActivity.getWindow().getDecorView().findViewById(R.id.content));
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.HYPER_SERVICE, "view_group", Boolean.FALSE);
    }

    @Keep
    public HyperServices(FragmentActivity fragmentActivity, ViewGroup viewGroup) {
        this((Context) fragmentActivity);
        this.activity = fragmentActivity;
        this.container = viewGroup;
        this.activeTag = null;
        this.jpConsumingBackPress = false;
        this.activityIds = new HashMap<>();
        this.currentActivityId = getIdForActivity(fragmentActivity);
        this.hyperExceptionHandler = new a(this);
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.HYPER_SERVICE, "sdk_create", "success");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void addFragment() {
        ViewGroup viewGroup;
        w wVarM = this.activity.getSupportFragmentManager().m();
        wVarM.e(this.fragment, this.fragmentTag);
        wVarM.k();
        if (Build.VERSION.SDK_INT < 20 || (viewGroup = this.container) == null) {
            return;
        }
        viewGroup.setOnApplyWindowInsetsListener(new View.OnApplyWindowInsetsListener() { // from class: in.juspay.services.HyperServices.5
            @Override // android.view.View.OnApplyWindowInsetsListener
            public WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
                view.onApplyWindowInsets(windowInsets);
                HyperFragment hyperFragment = HyperServices.this.fragment;
                if (hyperFragment != null) {
                    hyperFragment.insetUpdated(windowInsets);
                }
                return windowInsets;
            }
        });
    }

    private synchronized void addToQueue(JSONObject jSONObject) {
        this.queue.add(jSONObject);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void createAndSetupFragment(JSONObject jSONObject, HyperPaymentsCallback hyperPaymentsCallback) {
        this.merchantCallback = hyperPaymentsCallback;
        this.fragment = createFragment();
        configureFragment(jSONObject);
        this.fragment.setCallback(new HyperPaymentsCallbackAdapter() { // from class: in.juspay.services.HyperServices.2
            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public WebViewClient createJuspaySafeWebViewClient() {
                return HyperServices.this.merchantCallback.createJuspaySafeWebViewClient();
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public View getMerchantView(ViewGroup viewGroup, MerchantViewType merchantViewType) {
                return HyperServices.this.merchantCallback.getMerchantView(viewGroup, merchantViewType);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onEvent(JSONObject jSONObject2, JuspayResponseHandler juspayResponseHandler) {
                if (HyperServices.this.handleOnEvent(jSONObject2)) {
                    HyperServices.this.merchantCallback.onEvent(jSONObject2, juspayResponseHandler);
                }
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onStartWaitingDialogCreated(View view) {
                HyperServices.this.merchantCallback.onStartWaitingDialogCreated(view);
            }
        });
        try {
            addFragment();
        } catch (Exception e2) {
            this.fragmentAttachFailed = true;
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.INITIATE, "Failed to attach HyperFragment to activity", e2);
        }
    }

    private static JuspayServices createJuspayService(Context context, FrameLayout frameLayout) {
        return new JuspayServices(context, null, false, frameLayout, new String[]{"file:///android_asset/base.html"});
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void doProcess(JSONObject jSONObject) {
        try {
            logSafeEvents("info", Labels.HyperSdk.PROCESS, "started", jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(PaymentConstants.PAYLOAD);
            jSONObject2.put("merchant_root_view", String.valueOf(this.container.getId()));
            jSONObject2.put("merchant_keyboard_mode", this.activity.getWindow().getAttributes().softInputMode);
            jSONObject2.put("processStartedTime", System.currentTimeMillis());
            jSONObject2.put("currentActivityId", this.currentActivityId);
            jSONObject.put(PaymentConstants.PAYLOAD, jSONObject2);
            if (this.fragment != null) {
                this.fragment.setUpMerchantFragments(jSONObject2);
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        if (!jSONObject.has(REQUEST_ID)) {
            logSafeEvents("error", Labels.HyperSdk.PROCESS, "request_id_present", Boolean.FALSE);
            return;
        }
        this.requestId = jSONObject.optString(REQUEST_ID, Labels.HyperSdk.PROCESS);
        Context applicationContext = JuspayCoreLib.getApplicationContext();
        if (applicationContext != null && KeyValueStore.contains(applicationContext, IntegrationUtils.getAppName(applicationContext), CRASHED)) {
            KeyValueStore.remove(applicationContext, IntegrationUtils.getAppName(applicationContext), CRASHED, true);
            if (in.juspay.services.a.a(applicationContext, jSONObject)) {
                startSafeModeSDK(jSONObject, "JP_016", "Some error occurred in Juspay Safe Mode");
                return;
            }
        }
        if (this.fragment != null && this.isDUIReady) {
            this.fragment.onMerchantEvent(Labels.HyperSdk.PROCESS, jSONObject);
            this.activeTag = this.requestId;
        } else if (this.fragmentAttachFailed) {
            startSafeModeSDK(jSONObject, "JP500", "Fragment null or not attached");
            logSafeEvents("error", Labels.HyperSdk.PROCESS, "fragment_not_attached", "There's a problem with attaching fragment");
        } else {
            addToQueue(jSONObject);
        }
    }

    public static void exitPreFetch(FragmentActivity fragmentActivity) {
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.PREFETCH, "begin_exitPreFetch", Boolean.TRUE);
        JuspayServices juspayServices = preFetchJuspayServices;
        if (juspayServices != null) {
            juspayServices.destroy();
        } else {
            SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.PREFETCH, "juspayServices_is_null", Boolean.TRUE);
        }
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.PREFETCH, "completed", Boolean.TRUE);
    }

    protected static void exitSDK(HyperPaymentsCallback hyperPaymentsCallback, boolean z, String str, String str2, JSONObject jSONObject, JSONObject jSONObject2) {
        notifyMerchant(hyperPaymentsCallback, z, str, str2, "process_result", jSONObject, jSONObject2);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String getIdForActivity(FragmentActivity fragmentActivity) {
        for (Map.Entry<WeakReference<FragmentActivity>, String> entry : this.activityIds.entrySet()) {
            if (entry.getKey().get() == fragmentActivity) {
                return entry.getValue();
            }
        }
        String string = UUID.randomUUID().toString();
        this.activityIds.put(new WeakReference<>(fragmentActivity), string);
        return string;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void logSafeEvents(String str, String str2, String str3, Object obj) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment == null) {
            SdkTracker.trackBootLifecycle("hypersdk", str, str2, str3, obj);
            return;
        }
        JuspayServices juspayServices = hyperFragment.getJuspayServices();
        SdkTracker sdkTracker = juspayServices == null ? null : juspayServices.getSdkTracker();
        if (sdkTracker != null) {
            sdkTracker.trackLifecycle("hypersdk", str, str2, str3, obj);
        } else {
            SdkTracker.trackBootLifecycle("hypersdk", str, str2, str3, obj);
        }
    }

    private void logSafeExceptions(String str, String str2, String str3, Throwable th) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment == null) {
            SdkTracker.trackBootException(PaymentConstants.LogCategory.LIFECYCLE, str, str2, str3, th);
            return;
        }
        JuspayServices juspayServices = hyperFragment.getJuspayServices();
        SdkTracker sdkTracker = juspayServices == null ? null : juspayServices.getSdkTracker();
        if (sdkTracker != null) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, str, str2, str3, th);
        } else {
            SdkTracker.trackBootException(PaymentConstants.LogCategory.LIFECYCLE, str, str2, str3, th);
        }
    }

    private static void notifyMerchant(HyperPaymentsCallback hyperPaymentsCallback, boolean z, String str, String str2, String str3, JSONObject jSONObject, JSONObject jSONObject2) {
        JSONObject jSONObject3 = new JSONObject();
        try {
            jSONObject3.put(REQUEST_ID, jSONObject.optString(REQUEST_ID, ""));
            jSONObject3.put(PaymentConstants.SERVICE, jSONObject.optString(PaymentConstants.SERVICE, PaymentConstants.SERVICE));
            jSONObject3.put("error", z);
            jSONObject3.put("errorCode", str);
            jSONObject3.put("errorMessage", str2);
            jSONObject3.put("event", str3);
            if (jSONObject2 == null) {
                jSONObject2 = new JSONObject();
            }
            jSONObject3.put(PaymentConstants.PAYLOAD, jSONObject2);
            hyperPaymentsCallback.onEvent(jSONObject3, new JuspayResponseHandlerDummyImpl());
        } catch (Exception e2) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.HyperSdk.EXIT_SDK_ERROR, "Error while sending response to merchant", e2);
        }
    }

    private void notifyMerchant(String str, String str2, String str3, JSONObject jSONObject) {
        HyperPaymentsCallback hyperPaymentsCallback = this.merchantCallback;
        if (hyperPaymentsCallback != null) {
            notifyMerchant(hyperPaymentsCallback, true, str, str2, str3, jSONObject, null);
        }
    }

    @Keep
    public static void preFetch(Context context, String str) {
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.PREFETCH, PaymentConstants.CLIENT_ID, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PaymentConstants.SERVICE, "in.juspay.hyperpay");
            jSONObject.put(PaymentConstants.PAYLOAD, new JSONObject().put(PaymentConstants.CLIENT_ID_CAMEL, str));
        } catch (JSONException e2) {
            JuspayLogger.e(LOG_TAG, "Error writing to JSON", e2);
        }
        preFetch(context, jSONObject);
    }

    @Keep
    public static void preFetch(final Context context, final JSONObject jSONObject) {
        JuspayCoreLib.setApplicationContext(context.getApplicationContext());
        if (Looper.myLooper() != Looper.getMainLooper()) {
            new Handler(Looper.getMainLooper()).post(new Runnable() { // from class: in.juspay.services.HyperServices.1
                @Override // java.lang.Runnable
                public void run() {
                    HyperServices.preFetch(context, jSONObject);
                }
            });
            return;
        }
        try {
            if (Build.VERSION.SDK_INT <= 19) {
                SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.PREFETCH, "skipping_prefetch", "app is running on KitKat");
                return;
            }
            jSONObject.put("pre_fetch", "true");
            jSONObject.put("use_local_assets", context.getResources().getBoolean(in.juspay.hypersdk.R.bool.use_local_assets));
            prefetchBundleParams = jSONObject;
            JuspayServices juspayServicesCreateJuspayService = createJuspayService(context, null);
            preFetchJuspayServices = juspayServicesCreateJuspayService;
            juspayServicesCreateJuspayService.start(jSONObject);
            HyperFragment.firstTimeSetup(context, preFetchJuspayServices);
            HyperFragment.prefetchBootLoaderFile(context, jSONObject, preFetchJuspayServices);
            DynamicUI dynamicUI = preFetchJuspayServices.getDynamicUI();
            JBridge jBridge = new JBridge(preFetchJuspayServices, null, null);
            duiInterface = jBridge;
            dynamicUI.addJavascriptInterface(jBridge, "JBridge");
            dynamicUI.loadURL("file:///android_asset/base.html");
        } catch (Exception e2) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.PREFETCH, "Exception happened in PREFETCH", e2);
        }
    }

    @Keep
    public static void preFetch(FragmentActivity fragmentActivity, String str) {
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.PREFETCH, PaymentConstants.CLIENT_ID, str);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PaymentConstants.SERVICE, "in.juspay.hyperpay");
            jSONObject.put(PaymentConstants.PAYLOAD, new JSONObject().put(PaymentConstants.CLIENT_ID_CAMEL, str));
        } catch (JSONException e2) {
            JuspayLogger.e(LOG_TAG, "Error writing to JSON", e2);
        }
        preFetch(fragmentActivity, jSONObject);
    }

    @Keep
    public static void preFetch(FragmentActivity fragmentActivity, JSONObject jSONObject) {
        preFetch(fragmentActivity.getApplicationContext(), jSONObject);
    }

    public static void prefetchOnEvent(String str) {
        String str2 = String.format("window.onMerchantEvent('%s',atob('%s'));", str, Base64.encodeToString(prefetchBundleParams.toString().getBytes(), 2));
        DuiInterface duiInterface2 = duiInterface;
        if (duiInterface2 != null) {
            duiInterface2.invokeCustomFnInDUIWebview(str2);
        } else {
            JuspayLogger.e(LOG_TAG, "duiInterface not Found on Merchant Event");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void removeFragment() {
        FragmentActivity fragmentActivity;
        if (this.fragment == null) {
            return;
        }
        FragmentActivity fragmentActivity2 = this.activity;
        if ((fragmentActivity2 == null || fragmentActivity2.getLifecycle().b() != Lifecycle.State.DESTROYED) && (fragmentActivity = this.activity) != null) {
            m supportFragmentManager = fragmentActivity.getSupportFragmentManager();
            if (supportFragmentManager.G0() || supportFragmentManager.j0(this.fragmentTag) == null) {
                return;
            }
            w wVarM = supportFragmentManager.m();
            wVarM.o(this.fragment);
            wVarM.k();
        }
    }

    private void startSafeModeSDK(JSONObject jSONObject, String str, String str2) {
        in.juspay.services.a.a(this.merchantCallback, this.activity, jSONObject, str, str2);
    }

    @Deprecated
    private JSONObject transformToNewPayload(String str, JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (str != null) {
            try {
                jSONObject2.put(REQUEST_ID, str);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
        if (jSONObject.has(PaymentConstants.SERVICE)) {
            jSONObject2.put(PaymentConstants.SERVICE, jSONObject.get(PaymentConstants.SERVICE));
        }
        jSONObject2.put(PaymentConstants.PAYLOAD, jSONObject);
        return jSONObject2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:6:0x001e  */
    public void uncaughtException(Thread thread, Throwable th) {
        String exceptionLog;
        Context applicationContext = JuspayCoreLib.getApplicationContext();
        if (applicationContext != null) {
            KeyValueStore.write(applicationContext, IntegrationUtils.getAppName(applicationContext), CRASHED, "true", true);
            HyperFragment hyperFragment = this.fragment;
            if (hyperFragment != null) {
                JuspayServices juspayServices = hyperFragment.getJuspayServices();
                SdkTracker sdkTracker = juspayServices == null ? null : juspayServices.getSdkTracker();
                if (sdkTracker != null) {
                    exceptionLog = sdkTracker.getExceptionLog(PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.System.SDK_CRASHED, "SDK Crashed Uncaught exception handler", th);
                } else {
                    exceptionLog = SdkTracker.trackAndGetExceptionLog(PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.System.SDK_CRASHED, "SDK Crashed Uncaught exception handler", th);
                }
            } else {
                exceptionLog = SdkTracker.trackAndGetExceptionLog(PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.System.SDK_CRASHED, "SDK Crashed Uncaught exception handler", th);
            }
            LogPusher.addLogsToPersistedQueue(exceptionLog.getBytes());
        }
    }

    protected boolean checkAndStartInitiate(JSONObject jSONObject) {
        if (this.initiateCalled) {
            notifyMerchant("JP_017", "initiate() can only be called once without terminate()", "initiate_result", jSONObject);
            logSafeEvents("error", Labels.HyperSdk.INITIATE, "interrupted", "initiate() can only be called once without terminate()");
            return false;
        }
        this.initiateCalled = true;
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.INITIATE, "started", "Started initiating the SDK");
        return true;
    }

    protected void configureFragment(JSONObject jSONObject) {
        try {
            jSONObject.put("service_based", true);
            jSONObject.put("use_local_assets", this.activity.getResources().getBoolean(in.juspay.hypersdk.R.bool.use_local_assets));
            jSONObject.getJSONObject(PaymentConstants.PAYLOAD).put("currentActivityId", this.currentActivityId);
        } catch (Exception e2) {
            JuspayLogger.e(LOG_TAG, "Failed to write to JSON", e2);
        }
        this.fragment.setContainerAndActivity(this.activity, this.container);
        this.fragment.setBundleParameters(jSONObject);
        this.fragment.setAssetManagementFlag(this.activity);
    }

    @Keep
    protected HyperFragment createFragment() {
        HyperFragment hyperFragment = new HyperFragment();
        ActivityLaunchDelegate activityLaunchDelegate = this.activityLaunchDelegate;
        if (activityLaunchDelegate != null) {
            hyperFragment.setActivityLaunchDelegate(activityLaunchDelegate);
        }
        RequestPermissionDelegate requestPermissionDelegate = this.requestPermissionDelegate;
        if (requestPermissionDelegate != null) {
            hyperFragment.setRequestPermissionDelegate(requestPermissionDelegate);
        }
        JuspayWebViewConfigurationCallback juspayWebViewConfigurationCallback = this.webViewConfigurationCallback;
        if (juspayWebViewConfigurationCallback != null) {
            hyperFragment.setWebViewConfigurationCallback(juspayWebViewConfigurationCallback);
        }
        return hyperFragment;
    }

    protected HyperFragment getFragment() {
        return this.fragment;
    }

    public JuspayServices getJuspayServices() {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment == null) {
            return null;
        }
        return hyperFragment.getJuspayServices();
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0034  */
    /* JADX WARN: Code duplicated, block: B:39:0x0086 A[Catch: Exception -> 0x0098, TryCatch #0 {Exception -> 0x0098, blocks: (B:3:0x0007, B:9:0x0022, B:37:0x0076, B:39:0x0086, B:42:0x008e, B:43:0x0091, B:12:0x002a), top: B:49:0x0007 }] */
    protected boolean handleOnEvent(JSONObject jSONObject) {
        byte b2;
        String str;
        try {
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(PaymentConstants.PAYLOAD);
            String strOptString = jSONObject.optString("event");
            int iHashCode = strOptString.hashCode();
            byte b3 = -1;
            if (iHashCode != -1917311628) {
                if (iHashCode == 731104317 && strOptString.equals("jp_consuming_backpress")) {
                    b2 = 0;
                } else {
                    b2 = -1;
                }
            } else if (strOptString.equals("onJOSReady")) {
                b2 = 1;
            } else {
                b2 = -1;
            }
            if (b2 == 0) {
                if (jSONObjectOptJSONObject == null) {
                    this.jpConsumingBackPress = true;
                } else {
                    this.jpConsumingBackPress = jSONObjectOptJSONObject.getBoolean("jp_consuming_backpress");
                }
                return false;
            }
            if (b2 != 1) {
                try {
                    String strOptString2 = jSONObject.optString("event", "default");
                    int iHashCode2 = strOptString2.hashCode();
                    if (iHashCode2 != 24468461) {
                        if (iHashCode2 == 1858061443 && strOptString2.equals("initiate_result")) {
                            b3 = 1;
                        }
                    } else if (strOptString2.equals("process_result")) {
                        b3 = 0;
                    }
                    if (b3 != 0) {
                        if (b3 != 1) {
                            logSafeEvents("info", "on_event", PaymentConstants.PAYLOAD, jSONObject);
                        } else {
                            str = Labels.HyperSdk.INITIATE;
                        }
                        if (jSONObject.optString(PaymentConstants.LogCategory.ACTION, "").equals("DUI_READY")) {
                            this.isDUIReady = true;
                            processQueue();
                        }
                        return true;
                    }
                    str = Labels.HyperSdk.PROCESS;
                    logSafeEvents("info", str, "ended", jSONObject);
                } catch (Exception unused) {
                }
                if (jSONObject.optString(PaymentConstants.LogCategory.ACTION, "").equals("DUI_READY")) {
                    this.isDUIReady = true;
                    processQueue();
                }
                return true;
            }
            return false;
        } catch (Exception e2) {
            logSafeExceptions(PaymentConstants.SubCategory.LifeCycle.ANDROID, "on_event", "on_event_failed_during_evaluation", e2);
        }
    }

    @Keep
    @Deprecated
    public void initiate(Bundle bundle, JuspayPaymentsCallback juspayPaymentsCallback) {
        initiate(transformToNewPayload(null, Utils.toJSON(bundle)), HyperPaymentsCallbackAdapter.createJuspayPaymentsDelegate(juspayPaymentsCallback));
    }

    @Keep
    public synchronized void initiate(FragmentActivity fragmentActivity, ViewGroup viewGroup, JSONObject jSONObject, HyperPaymentsCallback hyperPaymentsCallback) {
        this.container = viewGroup;
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.INITIATE, "started", jSONObject);
        initiate(fragmentActivity, jSONObject, hyperPaymentsCallback);
    }

    @Keep
    public synchronized void initiate(FragmentActivity fragmentActivity, JSONObject jSONObject, HyperPaymentsCallback hyperPaymentsCallback) {
        if (this.activity != fragmentActivity) {
            SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.INITIATE, "activity_changed", "true");
        }
        this.activity = fragmentActivity;
        this.currentActivityId = getIdForActivity(fragmentActivity);
        initiate(jSONObject, hyperPaymentsCallback);
    }

    @Keep
    public synchronized void initiate(final JSONObject jSONObject, final HyperPaymentsCallback hyperPaymentsCallback) {
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.INITIATE, "started", jSONObject);
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(PaymentConstants.PAYLOAD);
            jSONObject2.put("initiateStartedTime", System.currentTimeMillis());
            jSONObject.put(PaymentConstants.PAYLOAD, jSONObject2);
        } catch (JSONException unused) {
        }
        if (checkAndStartInitiate(jSONObject)) {
            if (this.hyperExceptionHandler == null) {
                this.hyperExceptionHandler = new a(this);
            }
            this.hyperExceptionHandler.a();
            if (this.activity != null) {
                this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.services.HyperServices.3
                    @Override // java.lang.Runnable
                    public void run() {
                        HyperServices.this.createAndSetupFragment(jSONObject, hyperPaymentsCallback);
                    }
                });
            }
        }
    }

    @Keep
    public boolean isInitialised() {
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.INITIATE, "isInitialised()", String.valueOf(this.initiateCalled));
        return this.initiateCalled;
    }

    @Keep
    public void onActivityResult(int i, int i2, Intent intent) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.onActivityResult(i & 65535, i2, intent);
        }
    }

    @Keep
    public boolean onBackPressed() {
        SdkTracker.trackBootLifecycle(PaymentConstants.SubCategory.LifeCycle.ANDROID, "info", Labels.Android.BACK_PRESSED, "consuming_backpress", Boolean.valueOf(this.jpConsumingBackPress));
        if (this.fragment == null || this.isDUIReady || this.queue.isEmpty()) {
            HyperFragment hyperFragment = this.fragment;
            if (hyperFragment == null || !hyperFragment.isAdded() || !this.jpConsumingBackPress) {
                return false;
            }
            this.fragment.onBackPressed();
            return true;
        }
        this.queue.clear();
        String str = this.requestId;
        if (str == null) {
            str = "backpressed";
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(REQUEST_ID, str);
            if (this.merchantCallback != null) {
                notifyMerchant("JP_002", "User Aborted Transaction", "process_result", jSONObject);
            }
        } catch (Exception e2) {
            SdkTracker.trackAndLogBootException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.USER, Labels.HyperSdk.EXIT_SDK_ERROR, "Error while giving response to merchant on backpress", e2);
        }
        return true;
    }

    @Keep
    public void onMerchantEvent(String str, JSONObject jSONObject) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.onMerchantEvent(str, jSONObject);
        }
    }

    @Keep
    public void onMerchantEvent(JSONObject jSONObject) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.onMerchantEvent(jSONObject);
        }
    }

    @Keep
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.onRequestPermissionsResult(i & 65535, strArr, iArr);
        }
    }

    @Keep
    public synchronized void process(final FragmentActivity fragmentActivity, final ViewGroup viewGroup, final JSONObject jSONObject) {
        fragmentActivity.runOnUiThread(new Runnable() { // from class: in.juspay.services.HyperServices.4
            /* JADX WARN: Code duplicated, block: B:16:0x005f  */
            @Override // java.lang.Runnable
            public void run() {
                if (!HyperServices.this.initiateCalled) {
                    throw new IllegalStateException("initiate() must be called before calling process()");
                }
                JuspayServices juspayServices = HyperServices.this.getJuspayServices();
                FragmentActivity fragmentActivity2 = fragmentActivity;
                HyperServices hyperServices = HyperServices.this;
                if (fragmentActivity2 != hyperServices.activity) {
                    hyperServices.logSafeEvents("info", Labels.HyperSdk.PROCESS, "activity_changed", "true");
                }
                FragmentActivity fragmentActivity3 = fragmentActivity;
                HyperServices hyperServices2 = HyperServices.this;
                if (fragmentActivity3 == hyperServices2.activity) {
                    ViewGroup viewGroup2 = hyperServices2.container;
                    ViewGroup viewGroup3 = viewGroup;
                    if (viewGroup2 != viewGroup3) {
                        hyperServices2.container = viewGroup3;
                        hyperServices2.fragment.setContainerAndActivity(fragmentActivity3, viewGroup3);
                        if (juspayServices != null) {
                            juspayServices.updateActivity(HyperServices.this.activity);
                        }
                    }
                } else {
                    hyperServices2.container = viewGroup;
                    hyperServices2.removeFragment();
                    HyperServices hyperServices3 = HyperServices.this;
                    FragmentActivity fragmentActivity4 = fragmentActivity;
                    hyperServices3.activity = fragmentActivity4;
                    hyperServices3.currentActivityId = hyperServices3.getIdForActivity(fragmentActivity4);
                    HyperServices hyperServices4 = HyperServices.this;
                    hyperServices4.fragment.setContainerAndActivity(fragmentActivity, hyperServices4.container);
                    HyperServices.this.addFragment();
                    if (juspayServices != null) {
                        juspayServices.updateActivity(HyperServices.this.activity);
                    }
                }
                HyperServices.this.process(jSONObject);
            }
        });
    }

    @Keep
    public synchronized void process(FragmentActivity fragmentActivity, JSONObject jSONObject) {
        process(fragmentActivity, (ViewGroup) fragmentActivity.getWindow().getDecorView().findViewById(R.id.content), jSONObject);
    }

    @Keep
    @Deprecated
    public void process(String str, JSONObject jSONObject) {
        try {
            jSONObject = transformToNewPayload(str, jSONObject);
        } catch (Exception e2) {
            logSafeExceptions("hypersdk", Labels.HyperSdk.PROCESS, "Exception while inserting requestId in deprecated process", e2);
        }
        process(jSONObject);
    }

    @Keep
    public synchronized void process(final JSONObject jSONObject) {
        if (!this.initiateCalled) {
            throw new IllegalStateException("initiate() must be called before calling process()");
        }
        this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.services.HyperServices.6
            @Override // java.lang.Runnable
            public void run() {
                HyperServices.this.doProcess(jSONObject);
            }
        });
    }

    protected void processQueue() {
        JSONObject jSONObjectPoll = this.queue.poll();
        logSafeEvents("info", Labels.HyperSdk.PROCESS_QUEUE, Labels.Device.DATA, jSONObjectPoll);
        if (!this.isDUIReady || jSONObjectPoll == null || this.fragment == null) {
            return;
        }
        process(jSONObjectPoll);
        processQueue();
    }

    @Keep
    public void resetActivity() {
        resetActivity(this.activity);
    }

    @Keep
    public void resetActivity(FragmentActivity fragmentActivity) {
        if (fragmentActivity != this.activity) {
            return;
        }
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.TERMINATE, "resetActivity()", "called");
        if (this.fragment != null) {
            removeFragment();
            this.fragment.removeActivityAndContainer();
        }
        this.activity = null;
        this.container = null;
    }

    @Keep
    public void setActivityLaunchDelegate(ActivityLaunchDelegate activityLaunchDelegate) {
        this.activityLaunchDelegate = activityLaunchDelegate;
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.setActivityLaunchDelegate(activityLaunchDelegate);
        }
    }

    @Keep
    public void setRequestPermissionDelegate(RequestPermissionDelegate requestPermissionDelegate) {
        this.requestPermissionDelegate = requestPermissionDelegate;
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.setRequestPermissionDelegate(requestPermissionDelegate);
        }
    }

    @Keep
    public void setWebViewConfigurationCallback(JuspayWebViewConfigurationCallback juspayWebViewConfigurationCallback) {
        this.webViewConfigurationCallback = juspayWebViewConfigurationCallback;
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.setWebViewConfigurationCallback(juspayWebViewConfigurationCallback);
        }
    }

    @Keep
    public synchronized void terminate() {
        if (!this.initiateCalled) {
            SdkTracker.trackBootLifecycle("hypersdk", PaymentConstants.LogLevel.WARNING, Labels.HyperSdk.TERMINATE, "started", "Terminate called again, skipping");
            return;
        }
        this.initiateCalled = false;
        SdkTracker.trackBootLifecycle("hypersdk", "info", Labels.HyperSdk.TERMINATE, "started", "Terminating the SDK");
        if (this.hyperExceptionHandler != null) {
            this.hyperExceptionHandler.b();
            this.hyperExceptionHandler = null;
        }
        if (this.activity != null) {
            this.currentActivityId = null;
            this.activity.runOnUiThread(new Runnable() { // from class: in.juspay.services.HyperServices.7
                @Override // java.lang.Runnable
                public void run() {
                    HyperFragment hyperFragment = HyperServices.this.fragment;
                    if (hyperFragment == null || !hyperFragment.isAdded()) {
                        return;
                    }
                    try {
                        HyperServices.this.fragment.destroy();
                        HyperServices.this.removeFragment();
                    } catch (Exception e2) {
                        HyperServices.this.fragmentAttachFailed = true;
                        SdkTracker.trackAndLogBootException(HyperServices.LOG_TAG, PaymentConstants.LogCategory.LIFECYCLE, "hypersdk", Labels.HyperSdk.INITIATE, "Failed to remove the fragment", e2);
                    }
                    HyperServices hyperServices = HyperServices.this;
                    hyperServices.container = null;
                    hyperServices.activity = null;
                    hyperServices.fragment = null;
                    hyperServices.activeTag = null;
                }
            });
        }
    }

    public void terminate(JSONObject jSONObject) {
        logSafeEvents("info", Labels.HyperSdk.TERMINATE_PROCESS, "request", jSONObject);
        onMerchantEvent(Labels.HyperSdk.TERMINATE, jSONObject);
    }
}
