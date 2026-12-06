package com.mixpanel.reactnative;

import com.facebook.react.bridge.Dynamic;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.mixpanel.android.mpmetrics.g;
import java.util.Arrays;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class MixpanelReactNativeModule extends ReactContextBaseJavaModule {
    private final ReactApplicationContext mReactContext;

    public MixpanelReactNativeModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.mReactContext = reactApplicationContext;
    }

    @ReactMethod
    public void addGroup(String str, String str2, Dynamic dynamic, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.l(str2, c.c(dynamic));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void alias(String str, String str2, String str3, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.m(str2, str3);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void append(String str, String str2, Dynamic dynamic, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().h(str2, c.c(dynamic));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void clearCharges(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().f();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void clearSuperProperties(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.p();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void deleteGroup(String str, String str2, Dynamic dynamic, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.y(str2, c.c(dynamic)).f();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void deleteUser(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().l();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void eventElapsedTime(String str, String str2, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            promise.resolve(Double.valueOf(gVarZ.r(str2)));
        }
    }

    @ReactMethod
    public void flush(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.s();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void getDeviceId(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            promise.resolve(gVarZ.v());
        }
    }

    @ReactMethod
    public void getDistinctId(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            promise.resolve(gVarZ.x());
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "MixpanelReactNative";
    }

    @ReactMethod
    public void getSuperProperties(String str, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            promise.resolve(c.b(gVarZ.D()));
        }
    }

    @ReactMethod
    public void groupRemovePropertyValue(String str, String str2, Dynamic dynamic, String str3, Dynamic dynamic2, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.y(str2, c.c(dynamic)).e(str3, c.c(dynamic2));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void groupSetProperties(String str, String str2, Dynamic dynamic, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.y(str2, c.c(dynamic)).c(c.e(readableMap));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void groupSetPropertyOnce(String str, String str2, Dynamic dynamic, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.y(str2, c.c(dynamic)).d(c.e(readableMap));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void groupUnionProperty(String str, String str2, Dynamic dynamic, String str3, ReadableArray readableArray, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.y(str2, c.c(dynamic)).b(str3, c.d(readableArray));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void groupUnsetProperty(String str, String str2, Dynamic dynamic, String str3, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.y(str2, c.c(dynamic)).a(str3);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void hasOptedOutTracking(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            promise.resolve(Boolean.valueOf(gVarZ.F()));
        }
    }

    @ReactMethod
    public void identify(String str, String str2, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.G(str2);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void increment(String str, ReadableMap readableMap, Promise promise) {
        Map<String, ? extends Number> mapG = c.g(readableMap);
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().i(mapG);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void initialize(String str, boolean z, ReadableMap readableMap, Promise promise) throws JSONException {
        JSONObject jSONObjectE = c.e(readableMap);
        a.b(jSONObjectE);
        g.A(this.mReactContext, str, z, jSONObjectE);
        promise.resolve(null);
    }

    @ReactMethod
    public void optInTracking(String str, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.N();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void optOutTracking(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.P();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void registerSuperProperties(String str, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.V(c.e(readableMap));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void registerSuperPropertiesOnce(String str, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.W(c.e(readableMap));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void remove(String str, String str2, Dynamic dynamic, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().e(str2, c.c(dynamic));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void removeGroup(String str, String str2, Dynamic dynamic, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.X(str2, c.c(dynamic));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void reset(String str, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.Y();
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void set(String str, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            JSONObject jSONObjectE = c.e(readableMap);
            a.a(jSONObjectE);
            gVarZ.B().c(jSONObjectE);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void setGroup(String str, String str2, Dynamic dynamic, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.c0(str2, c.c(dynamic));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void setGroups(String str, String str2, ReadableArray readableArray, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.d0(str2, Arrays.asList(c.f(readableArray)));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void setLoggingEnabled(String str, boolean z, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.b0(z);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void setOnce(String str, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            JSONObject jSONObjectE = c.e(readableMap);
            a.a(jSONObjectE);
            gVarZ.B().d(jSONObjectE);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void setServerURL(String str, String str2, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.e0(str2);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void setUseIpAddressForGeolocation(String str, boolean z, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.f0(z);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void timeEvent(String str, String str2, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.g0(str2);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void track(String str, String str2, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            JSONObject jSONObjectE = c.e(readableMap);
            a.a(jSONObjectE);
            gVarZ.h0(str2, jSONObjectE);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void trackCharge(String str, double d, ReadableMap readableMap, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().g(d, c.e(readableMap));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void trackWithGroups(String str, String str2, ReadableMap readableMap, ReadableMap readableMap2, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.n0(str2, c.g(readableMap), c.g(readableMap2));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void union(String str, String str2, ReadableArray readableArray, Promise promise) throws JSONException {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().b(str2, c.d(readableArray));
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void unregisterSuperProperty(String str, String str2, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.o0(str2);
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void unset(String str, String str2, Promise promise) {
        g gVarZ = g.z(this.mReactContext, str);
        synchronized (gVarZ) {
            gVarZ.B().a(str2);
            promise.resolve(null);
        }
    }
}
