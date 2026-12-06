package in.juspay.hypersdk.core;

import android.app.Activity;
import android.app.ActivityManager;
import android.content.Context;
import android.os.Build;
import android.security.keystore.KeyGenParameterSpec;
import android.security.keystore.KeyInfo;
import android.widget.FrameLayout;
import in.juspay.hypersdk.data.KeyValueStore;
import in.juspay.hypersdk.data.SdkInfo;
import in.juspay.hypersdk.data.SessionInfo;
import in.juspay.hypersdk.services.FileProviderService;
import in.juspay.hypersdk.services.RemoteAssetService;
import in.juspay.hypersdk.services.SdkConfigService;
import in.juspay.hypersdk.utils.IntegrationUtils;
import in.juspay.mystique.DynamicUI;
import in.juspay.mystique.ErrorCallback;
import java.lang.ref.WeakReference;
import java.security.KeyFactory;
import java.security.KeyPairGenerator;
import java.security.PrivateKey;
import java.util.Arrays;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JuspayServices {
    private final String LOG_TAG;
    private WeakReference<Activity> activity;
    private FrameLayout container;
    private Context context;
    private DynamicUI dynamicUI;
    private ErrorCallback errorCallback;
    private FileProviderService fileProviderService;
    private RemoteAssetService remoteAssetService;
    private SdkConfigService sdkConfigService;
    private final SdkInfo sdkInfo;
    private SdkTracker sdkTracker;
    private SessionInfo sessionInfo;
    private String[] whiteListedUrls;

    public JuspayServices(Activity activity, FrameLayout frameLayout, String[] strArr) {
        this(activity, null, frameLayout, strArr);
        this.activity = new WeakReference<>(activity);
    }

    public JuspayServices(Activity activity, ErrorCallback errorCallback, FrameLayout frameLayout, String[] strArr) {
        this(activity, errorCallback, true, frameLayout, strArr);
    }

    public JuspayServices(Context context, ErrorCallback errorCallback, boolean z, FrameLayout frameLayout, String[] strArr) {
        this.LOG_TAG = JuspayServices.class.getSimpleName();
        this.container = frameLayout;
        this.whiteListedUrls = strArr;
        this.sdkInfo = IntegrationUtils.getSdkInfo(context);
        this.errorCallback = errorCallback;
        this.context = context.getApplicationContext();
        if (errorCallback == null) {
            this.errorCallback = new ErrorCallback() { // from class: in.juspay.hypersdk.core.JuspayServices.1
                @Override // in.juspay.mystique.ErrorCallback
                public void onError(String str, String str2) {
                    JuspayLogger.e("DynamicUI", String.format("%s %s", str, str2));
                    JuspayServices.this.sdkTracker.trackAction("dynamic_ui", str.toLowerCase(), "mystique_log", "message", str2);
                }

                @Override // in.juspay.mystique.ErrorCallback
                public void onException(String str, String str2, Throwable th) {
                    JuspayLogger.e("DynamicUI", String.format("%s %s", str, str2));
                    JuspayServices.this.sdkTracker.trackException(PaymentConstants.LogCategory.ACTION, "dynamic_ui", "mystique_log", str2, th);
                }
            };
        }
        this.sdkConfigService = new SdkConfigService(this);
        this.sdkTracker = new SdkTracker(this);
        this.sessionInfo = new SessionInfo(this, z);
        this.fileProviderService = new FileProviderService(this);
        this.remoteAssetService = new RemoteAssetService(this);
        this.sdkConfigService.renewConfig(context);
        this.sessionInfo.createSessionDataMap();
        this.sessionInfo.logSessionInfo();
        this.sessionInfo.logDeviceIdentifiers();
        logMemoryInfo(this.sdkTracker, context);
        logEncryptionSupport(this.sdkTracker, context);
    }

    private void logMemoryInfo(SdkTracker sdkTracker, Context context) {
        ActivityManager activityManager = (ActivityManager) context.getSystemService("activity");
        ActivityManager.MemoryInfo memoryInfo = new ActivityManager.MemoryInfo();
        activityManager.getMemoryInfo(memoryInfo);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("available_memory", memoryInfo.availMem);
            jSONObject.put("threshold_memory", memoryInfo.threshold);
            if (Build.VERSION.SDK_INT >= 16) {
                jSONObject.put("total_memory", memoryInfo.totalMem);
            }
            sdkTracker.trackContext("device", "info", Labels.Device.MEMORY, "memory_info", jSONObject);
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(this.LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, "session_info", "Exception while logging memory_info", e2);
        }
    }

    public void destroy() {
        DynamicUI dynamicUI = this.dynamicUI;
        if (dynamicUI != null) {
            dynamicUI.destroy();
        }
        this.container = null;
        this.dynamicUI = null;
        this.context = null;
    }

    public FrameLayout getContainer() {
        return this.container;
    }

    public Context getContext() {
        return this.context;
    }

    public DynamicUI getDynamicUI() {
        return this.dynamicUI;
    }

    public FileProviderService getFileProviderService() {
        return this.fileProviderService;
    }

    public RemoteAssetService getRemoteAssetService() {
        return this.remoteAssetService;
    }

    public SdkConfigService getSdkConfigService() {
        return this.sdkConfigService;
    }

    public final SdkInfo getSdkInfo() {
        return this.sdkInfo;
    }

    public SdkTracker getSdkTracker() {
        return this.sdkTracker;
    }

    public SessionInfo getSessionInfo() {
        return this.sessionInfo;
    }

    public String[] getWhiteListedUrls() {
        return this.whiteListedUrls;
    }

    protected void logEncryptionSupport(final SdkTracker sdkTracker, Context context) {
        final JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("isStrongBoxBacked", context.getPackageManager().hasSystemFeature("android.hardware.strongbox_keystore"));
        } catch (Exception e2) {
            sdkDebug(this.LOG_TAG, Arrays.toString(e2.getStackTrace()));
        }
        new Thread(new Runnable() { // from class: in.juspay.hypersdk.core.JuspayServices.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    if (KeyValueStore.read(JuspayServices.this, "isHardwareBacked", null) == null) {
                        KeyPairGenerator keyPairGenerator = KeyPairGenerator.getInstance("RSA", "AndroidKeyStore");
                        if (Build.VERSION.SDK_INT >= 23) {
                            keyPairGenerator.initialize(new KeyGenParameterSpec.Builder("juspay", 3).build());
                            PrivateKey privateKey = keyPairGenerator.generateKeyPair().getPrivate();
                            KeyInfo keyInfo = (KeyInfo) KeyFactory.getInstance(privateKey.getAlgorithm(), "AndroidKeyStore").getKeySpec(privateKey, KeyInfo.class);
                            jSONObject.put("isHardwareBacked", keyInfo.isInsideSecureHardware());
                            KeyValueStore.write(JuspayServices.this, "isHardwareBacked", keyInfo.isInsideSecureHardware() + "");
                        } else {
                            jSONObject.put("isHardwareBacked", false);
                            KeyValueStore.write(JuspayServices.this, "isHardwareBacked", "false");
                        }
                        sdkTracker.trackContext("device", "info", Labels.Device.PHONE_STATE, jSONObject);
                    }
                } catch (Exception e3) {
                    JuspayServices juspayServices = JuspayServices.this;
                    juspayServices.sdkDebug(juspayServices.LOG_TAG, Arrays.toString(e3.getStackTrace()));
                }
            }
        }).start();
    }

    public void sdkDebug(String str, String str2) {
        if (this.sdkInfo.isSdkDebuggable()) {
            JuspayLogger.d(str, str2);
        }
    }

    public void setContainer(FrameLayout frameLayout) {
        this.container = frameLayout;
    }

    public void setSdkTrackerEndpointSandbox(Boolean bool) {
        SdkTracker sdkTracker = this.sdkTracker;
        if (sdkTracker != null) {
            sdkTracker.setEndPointSandbox(bool);
        }
    }

    public void setWhiteListedUrls(String[] strArr) {
        this.whiteListedUrls = strArr;
    }

    public void start(JSONObject jSONObject) throws JSONException {
        if (this.dynamicUI != null) {
            throw new IllegalStateException("SDK already running");
        }
        if (jSONObject == null) {
            jSONObject = new JSONObject();
        }
        jSONObject.put(PaymentConstants.SDK_NAME, this.sdkInfo.getSdkName());
        jSONObject.put(PaymentConstants.SDK_VERSION, this.sdkInfo.getSdkVersion());
        this.sessionInfo.setBundleParams(jSONObject);
        WeakReference<Activity> weakReference = this.activity;
        Activity activity = weakReference != null ? weakReference.get() : null;
        if (activity == null) {
            activity = this.context;
        }
        this.dynamicUI = new DynamicUI(activity, getContainer(), getWhiteListedUrls(), this.errorCallback);
    }

    public void updateActivity(Activity activity) {
        DynamicUI dynamicUI;
        FrameLayout container;
        this.activity = new WeakReference<>(activity);
        if (activity != null) {
            this.context = activity.getApplicationContext();
            this.dynamicUI.setActivity(activity);
            dynamicUI = this.dynamicUI;
            container = getContainer();
        } else {
            this.dynamicUI.resetActivity();
            dynamicUI = this.dynamicUI;
            container = null;
        }
        dynamicUI.setContainer(container);
    }
}
