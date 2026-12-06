package codes.simen.IMEI;

import android.annotation.SuppressLint;
import android.os.Build;
import android.telephony.TelephonyManager;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;

/* JADX INFO: loaded from: classes.dex */
public class RNImeiModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext reactContext;
    private TelephonyManager tm;

    public RNImeiModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        this.tm = (TelephonyManager) reactApplicationContext.getSystemService("phone");
    }

    private boolean hasPermission() {
        return Build.VERSION.SDK_INT < 23 || this.reactContext.checkSelfPermission("android.permission.READ_PHONE_STATE") == 0;
    }

    @ReactMethod
    @SuppressLint({"MissingPermission", "HardwareIds"})
    public void getImei(Promise promise) {
        if (!hasPermission()) {
            promise.reject(new RuntimeException("Missing permission android.permission.READ_PHONE_STATE"));
            return;
        }
        if (Build.VERSION.SDK_INT < 23) {
            promise.resolve(Arguments.fromJavaArgs(new String[]{this.tm.getDeviceId()}));
            return;
        }
        int phoneCount = this.tm.getPhoneCount();
        String[] strArr = new String[phoneCount];
        for (int i = 0; i < phoneCount; i++) {
            if (Build.VERSION.SDK_INT >= 26) {
                strArr[i] = this.tm.getImei(i);
            } else {
                strArr[i] = this.tm.getDeviceId(i);
            }
        }
        promise.resolve(Arguments.fromJavaArgs(strArr));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "IMEI";
    }
}
