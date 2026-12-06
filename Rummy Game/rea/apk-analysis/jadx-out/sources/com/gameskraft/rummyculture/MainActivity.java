package com.gameskraft.rummyculture;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.clevertap.react.CleverTapModule;
import com.facebook.react.ReactActivity;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.g;
import com.facebook.react.k;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.gameskraft.rummyculture.utils.AppUtil;
import com.gameskraft.rummyculture.utils.SharedPreferenceUtil;
import in.juspay.hypersdkreact.HyperSdkReactModule;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MainActivity extends ReactActivity {
    public static Activity mainActivityRef;
    public static ReactContext reactContext;

    public class IntentReciever extends g {
        private final String SAVED_INSTANCE_STATE_CONSUMED_INTENT;
        private boolean consumedIntent;
        private final Activity mActivity;
        private Bundle mInitialProps;

        public IntentReciever(Activity activity, String str) {
            super(activity, str);
            this.SAVED_INSTANCE_STATE_CONSUMED_INTENT = "SAVED_INSTANCE_STATE_CONSUMED_INTENT";
            this.mInitialProps = null;
            this.mActivity = activity;
        }

        @Override // com.facebook.react.g
        protected Bundle getLaunchOptions() {
            return this.mInitialProps;
        }

        @Override // com.facebook.react.g
        protected void onCreate(Bundle bundle) {
            try {
                Bundle extras = this.mActivity.getIntent().getExtras();
                this.mInitialProps = new Bundle();
                if (extras != null) {
                    if (extras.containsKey("notificationId")) {
                        ((android.app.NotificationManager) MainActivity.this.getSystemService("notification")).cancel(Integer.valueOf(extras.get("notificationId").toString()).intValue());
                    }
                    for (String str : extras.keySet()) {
                        String string = extras.get(str).toString();
                        if (string != null) {
                            this.mInitialProps.putString(str, string);
                        }
                    }
                }
            } catch (Exception e2) {
                AppUtil.sendCrashlyticsException(e2);
                Log.d("ERROR", "Error in here oncreate" + e2.getMessage());
            }
            try {
                SharedPreferenceUtil.addNewKey(MainActivity.this.getApplicationContext(), "openSettingsReqFromWidget", "false");
            } catch (Exception e3) {
                AppUtil.sendCrashlyticsException(e3);
                Log.d("ERROR", "Error in here oncreate permissionFlowWidget" + e3.getMessage());
            }
            super.onCreate(bundle);
        }

        @Override // com.facebook.react.g
        public boolean onNewIntent(Intent intent) {
            try {
                if (intent.getExtras() != null && intent.getExtras().containsKey("notificationId")) {
                    ((android.app.NotificationManager) MainActivity.this.getSystemService("notification")).cancel(Integer.valueOf(intent.getExtras().get("notificationId").toString()).intValue());
                }
                this.mActivity.setIntent(intent);
                this.consumedIntent = false;
            } catch (Exception e2) {
                AppUtil.sendCrashlyticsException(e2);
                Log.d("ERROR", "Error in here onNewintent" + e2.getMessage());
            }
            return super.onNewIntent(intent);
        }

        @Override // com.facebook.react.g
        protected void onResume() {
            try {
                if (GetDimensionsModule.getUserLoggedIn()) {
                    MainActivity.this.getWindow().getDecorView().setSystemUiVisibility(4610);
                }
                Intent intent = this.mActivity.getIntent();
                Bundle extras = intent.getExtras();
                boolean z = false;
                if (intent != null && (intent.getFlags() & 1048576) != 0) {
                    z = true;
                }
                if (extras != null && !this.consumedIntent && !z) {
                    JSONObject jSONObject = new JSONObject();
                    for (String str : extras.keySet()) {
                        jSONObject.put(str, JSONObject.wrap(extras.get(str)));
                    }
                    String string = jSONObject.toString();
                    if (MainActivity.reactContext != null) {
                        ((DeviceEventManagerModule.RCTDeviceEventEmitter) MainActivity.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onResumeWithIntent", "" + string);
                        this.consumedIntent = true;
                    }
                }
            } catch (Exception e2) {
                AppUtil.sendCrashlyticsException(e2);
                Log.d("ERROR", "Error in  onResume" + e2.getMessage());
            }
            super.onResume();
            try {
                if (SharedPreferenceUtil.getValueForKey(MainActivity.this.getApplicationContext(), "openSettingsReqFromWidget").equals("true") && MainActivity.reactContext != null) {
                    ((DeviceEventManagerModule.RCTDeviceEventEmitter) MainActivity.reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("onResumeForPermissionFromWidget", "");
                }
                SharedPreferenceUtil.addNewKey(MainActivity.this.getApplicationContext(), "openSettingsReqFromWidget", "false");
            } catch (Exception e3) {
                AppUtil.sendCrashlyticsException(e3);
                Log.d("ERROR", "Error in onResume permissionFlow " + e3.getMessage());
                try {
                    SharedPreferenceUtil.addNewKey(MainActivity.this.getApplicationContext(), "openSettingsReqFromWidget", "false");
                } catch (Exception e4) {
                    AppUtil.sendCrashlyticsException(e4);
                    Log.d("ERROR", "Error in onResume permissionFlow SharedPreferenceUtil.addNewKey " + e3.getMessage());
                }
            }
        }
    }

    private void hideNavigationBar() {
        getWindow().getDecorView().setSystemUiVisibility(4098);
    }

    @Override // com.facebook.react.ReactActivity
    protected g createReactActivityDelegate() {
        return new IntentReciever(this, getMainComponentName());
    }

    @Override // com.facebook.react.ReactActivity
    protected String getMainComponentName() {
        return "RummyCultureApp";
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(null);
        getWindow().getDecorView().setSystemUiVisibility(16);
        setRequestedOrientation(1);
        CleverTapModule.setInitialUri(getIntent().getData());
        Log.d("NOTCH => ", "onCreate");
        getReactNativeHost().getReactInstanceManager().m(new k.l() { // from class: com.gameskraft.rummyculture.MainActivity.1
            @Override // com.facebook.react.k.l
            public void onReactContextInitialized(ReactContext reactContext2) {
                MainActivity.reactContext = reactContext2;
                Log.d("NOTCH => ", "here-" + MainActivity.reactContext);
            }
        });
        mainActivityRef = this;
    }

    @Override // com.facebook.react.ReactActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        super.onRequestPermissionsResult(i, strArr, iArr);
        HyperSdkReactModule.onRequestPermissionsResult(i, strArr, iArr);
    }
}
