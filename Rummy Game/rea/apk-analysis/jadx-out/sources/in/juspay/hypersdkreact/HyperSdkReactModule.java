package in.juspay.hypersdkreact;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.FragmentActivity;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.xiaomi.clientreport.data.Config;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.JuspayResponseHandler;
import in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter;
import in.juspay.services.HyperServices;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HyperSdkReactModule extends ReactContextBaseJavaModule implements ActivityEventListener {
    private static final String HYPER_EVENT = "HyperEvent";
    private static final String SDK_TRACKER_LABEL = "hyper_sdk_react";
    private static final Object lock = new Object();
    private static final RequestPermissionsResultDelegate requestPermissionsResultDelegate = new RequestPermissionsResultDelegate();
    private HyperServices hyperServices;

    private static class RequestPermissionsResultDelegate {
        private WeakReference<HyperServices> hyperServicesHolder;

        private RequestPermissionsResultDelegate() {
            this.hyperServicesHolder = new WeakReference<>(null);
        }

        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
            HyperServices hyperServices = this.hyperServicesHolder.get();
            if (hyperServices == null) {
                SdkTracker.trackBootLifecycle("hypersdk", "error", HyperSdkReactModule.SDK_TRACKER_LABEL, "onRequestPermissionsResult", "hyperServices is null");
            } else {
                hyperServices.onRequestPermissionsResult(i, strArr, iArr);
            }
        }

        synchronized void set(HyperServices hyperServices) {
            this.hyperServicesHolder = new WeakReference<>(hyperServices);
        }
    }

    HyperSdkReactModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        reactApplicationContext.addActivityEventListener(this);
    }

    public static void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        synchronized (lock) {
            requestPermissionsResultDelegate.onRequestPermissionsResult(i, strArr, iArr);
        }
    }

    @ReactMethod
    public void createHyperServices() {
        synchronized (lock) {
            FragmentActivity fragmentActivity = (FragmentActivity) getCurrentActivity();
            if (fragmentActivity == null) {
                SdkTracker.trackBootLifecycle("hypersdk", "error", SDK_TRACKER_LABEL, "createHyperServices", "activity is null");
                return;
            }
            HyperServices hyperServices = new HyperServices(fragmentActivity);
            this.hyperServices = hyperServices;
            hyperServices.resetActivity();
            requestPermissionsResultDelegate.set(this.hyperServices);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return new HashMap<String, Object>() { // from class: in.juspay.hypersdkreact.HyperSdkReactModule.1
            {
                put(HyperSdkReactModule.HYPER_EVENT, HyperSdkReactModule.HYPER_EVENT);
            }
        };
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "HyperSdkReact";
    }

    @ReactMethod
    public void initiate(String str) {
        synchronized (lock) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                FragmentActivity fragmentActivity = (FragmentActivity) getCurrentActivity();
                if (fragmentActivity == null) {
                    SdkTracker.trackBootLifecycle("hypersdk", "error", SDK_TRACKER_LABEL, Labels.HyperSdk.INITIATE, "activity is null");
                } else if (this.hyperServices == null) {
                    SdkTracker.trackBootLifecycle("hypersdk", "error", SDK_TRACKER_LABEL, Labels.HyperSdk.INITIATE, "hyperServices is null");
                } else {
                    this.hyperServices.initiate(fragmentActivity, jSONObject, new HyperPaymentsCallbackAdapter() { // from class: in.juspay.hypersdkreact.HyperSdkReactModule.2
                        @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
                        public void onEvent(JSONObject jSONObject2, JuspayResponseHandler juspayResponseHandler) {
                            ((DeviceEventManagerModule.RCTDeviceEventEmitter) HyperSdkReactModule.this.getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(HyperSdkReactModule.HYPER_EVENT, jSONObject2.toString());
                        }
                    });
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    @ReactMethod
    public void isInitialised(Promise promise) {
        boolean zIsInitialised;
        synchronized (lock) {
            if (this.hyperServices != null) {
                try {
                    zIsInitialised = this.hyperServices.isInitialised();
                } catch (Exception e2) {
                    e2.printStackTrace();
                    zIsInitialised = false;
                }
            } else {
                zIsInitialised = false;
            }
            throw th;
        }
        promise.resolve(Boolean.valueOf(zIsInitialised));
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public boolean isNull() {
        return this.hyperServices == null;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        synchronized (lock) {
            if (this.hyperServices == null) {
                SdkTracker.trackBootLifecycle("hypersdk", "error", SDK_TRACKER_LABEL, "onActivityResult", "hyperServices is null");
            } else {
                this.hyperServices.onActivityResult(i, i2, intent);
            }
        }
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public boolean onBackPressed() {
        boolean z;
        synchronized (lock) {
            z = this.hyperServices != null && this.hyperServices.onBackPressed();
        }
        return z;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    @ReactMethod
    public void preFetch(String str) {
        try {
            HyperServices.preFetch(getReactApplicationContext(), new JSONObject(str));
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @ReactMethod
    public void process(String str) {
        synchronized (lock) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                FragmentActivity fragmentActivity = (FragmentActivity) getCurrentActivity();
                if (fragmentActivity == null) {
                    SdkTracker.trackBootLifecycle("hypersdk", "error", SDK_TRACKER_LABEL, Labels.HyperSdk.INITIATE, "activity is null");
                } else if (this.hyperServices == null) {
                    SdkTracker.trackBootLifecycle("hypersdk", "error", SDK_TRACKER_LABEL, Labels.HyperSdk.INITIATE, "hyperServices is null");
                } else {
                    this.hyperServices.process(fragmentActivity, jSONObject);
                }
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    @ReactMethod
    public void terminate() {
        synchronized (lock) {
            if (this.hyperServices != null) {
                this.hyperServices.terminate();
            }
            this.hyperServices = null;
        }
    }
}
