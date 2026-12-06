package com.reactnativehmssdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import in.juspay.hypersdk.core.Labels;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.u.d.l;

/* JADX INFO: compiled from: HMSManager.kt */
/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = HMSManager.REACT_CLASS)
public final class HMSManager extends ReactContextBaseJavaModule implements Application.ActivityLifecycleCallbacks {
    public static final String REACT_CLASS = "HMSManager";
    public static final a Companion = new a(null);
    private static Map<String, f> hmsCollection = new LinkedHashMap();

    /* JADX INFO: compiled from: HMSManager.kt */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }

        public final Map<String, f> a() {
            return HMSManager.hmsCollection;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HMSManager(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        l.e(reactApplicationContext, "reactContext");
    }

    @ReactMethod
    public final void acceptRoleChange(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.a(promise);
    }

    @ReactMethod
    public final void build(ReadableMap readableMap, Promise promise) {
        if (!hmsCollection.containsKey("12345")) {
            ReactApplicationContext reactApplicationContext = getReactApplicationContext();
            l.d(reactApplicationContext, "reactApplicationContext");
            hmsCollection.put("12345", new f(readableMap, this, "12345", reactApplicationContext));
            if (promise == null) {
                return;
            }
            promise.resolve("12345");
            return;
        }
        String string = UUID.randomUUID().toString();
        l.d(string, "uuid.toString()");
        ReactApplicationContext reactApplicationContext2 = getReactApplicationContext();
        l.d(reactApplicationContext2, "reactApplicationContext");
        hmsCollection.put(string, new f(readableMap, this, string, reactApplicationContext2));
        if (promise == null) {
            return;
        }
        promise.resolve(string);
    }

    @ReactMethod
    public final void changeMetadata(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.f(readableMap, promise);
    }

    @ReactMethod
    public final void changeName(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.g(readableMap, promise);
    }

    @ReactMethod
    public final void changeRole(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.h(readableMap, promise);
    }

    @ReactMethod
    public final void changeTrackState(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.i(readableMap, promise);
    }

    @ReactMethod
    public final void changeTrackStateForRoles(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.j(readableMap, promise);
    }

    @ReactMethod
    public final void destroy(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        String string = readableMap.getString("id");
        hmsCollection.remove(string);
        WritableMap writableMapCreateMap = Arguments.createMap();
        l.d(writableMapCreateMap, "createMap()");
        writableMapCreateMap.putBoolean("success", true);
        writableMapCreateMap.putString("message", l.l(string, " removed"));
        if (promise == null) {
            return;
        }
        promise.resolve(writableMapCreateMap);
    }

    public final void emitEvent(String str, WritableMap writableMap) {
        l.e(str, "event");
        l.e(writableMap, Labels.Device.DATA);
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    @ReactMethod
    public final void endRoom(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.p(readableMap, promise);
    }

    public final Map<String, f> getHmsInstance() {
        return hmsCollection;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return REACT_CLASS;
    }

    @ReactMethod
    public final void getRoom(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.s(promise);
    }

    @ReactMethod
    public final void getVolume(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.u(readableMap, promise);
    }

    @ReactMethod
    public final void isMute(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.v(readableMap, promise);
    }

    @ReactMethod
    public final void isPlaybackAllowed(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.w(readableMap, promise);
    }

    @ReactMethod
    public final void isScreenShared(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.x(promise);
    }

    @ReactMethod
    public final void join(ReadableMap readableMap) {
        l.e(readableMap, "credentials");
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.y(readableMap);
    }

    @ReactMethod
    public final void leave(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.A(promise);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        l.e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        Application application;
        live.hms.video.e.h hVarR;
        f fVar;
        l.e(activity, "activity");
        try {
            if (l.a(activity.getComponentName().getShortClassName(), ".MainActivity")) {
                for (String str : hmsCollection.keySet()) {
                    f fVar2 = hmsCollection.get(str);
                    if (((fVar2 == null || (hVarR = fVar2.r()) == null) ? null : hVarR.k()) != null && (fVar = hmsCollection.get(str)) != null) {
                        fVar.A(null);
                    }
                }
                Activity currentActivity = getCurrentActivity();
                if (currentActivity != null && (application = currentActivity.getApplication()) != null) {
                    application.unregisterActivityLifecycleCallbacks(this);
                }
                hmsCollection = new LinkedHashMap();
            }
        } catch (Exception unused) {
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        l.e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        l.e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        l.e(activity, "activity");
        l.e(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        l.e(activity, "activity");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        l.e(activity, "activity");
    }

    @ReactMethod
    public final void preview(ReadableMap readableMap) {
        l.e(readableMap, "credentials");
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.B(readableMap);
    }

    @ReactMethod
    public final void remoteMuteAllAudio(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.D();
    }

    @ReactMethod
    public final void removePeer(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.E(readableMap, promise);
    }

    @ReactMethod
    public final void resetVolume(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.F();
    }

    @ReactMethod
    public final void sendBroadcastMessage(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.G(readableMap, promise);
    }

    @ReactMethod
    public final void sendDirectMessage(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.H(readableMap, promise);
    }

    @ReactMethod
    public final void sendGroupMessage(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.I(readableMap, promise);
    }

    @ReactMethod
    public final void setLocalMute(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.J(readableMap);
    }

    @ReactMethod
    public final void setLocalVideoMute(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.K(readableMap);
    }

    @ReactMethod
    public final void setPlaybackAllowed(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.L(readableMap);
    }

    @ReactMethod
    public final void setPlaybackForAllAudio(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.M(readableMap);
    }

    @ReactMethod
    public final void setVolume(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.O(readableMap);
    }

    @ReactMethod
    public final void startHLSStreaming(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.P(readableMap, promise);
    }

    @ReactMethod
    public final void startRTMPOrRecording(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.Q(readableMap, promise);
    }

    @ReactMethod
    public final void startScreenshare(ReadableMap readableMap, Promise promise) {
        Application application;
        l.e(readableMap, Labels.Device.DATA);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null && (application = currentActivity.getApplication()) != null) {
            application.registerActivityLifecycleCallbacks(this);
        }
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.R(promise);
    }

    @ReactMethod
    public final void stopHLSStreaming(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.T(promise);
    }

    @ReactMethod
    public final void stopRtmpAndRecording(ReadableMap readableMap, Promise promise) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.U(promise);
    }

    @ReactMethod
    public final void stopScreenshare(ReadableMap readableMap, Promise promise) {
        Application application;
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null && (application = currentActivity.getApplication()) != null) {
            application.unregisterActivityLifecycleCallbacks(this);
        }
        if (fVarJ == null) {
            return;
        }
        fVarJ.V(promise);
    }

    @ReactMethod
    public final void switchCamera(ReadableMap readableMap) {
        l.e(readableMap, Labels.Device.DATA);
        f fVarJ = e.a.j(readableMap, hmsCollection);
        if (fVarJ == null) {
            return;
        }
        fVarJ.W();
    }
}
