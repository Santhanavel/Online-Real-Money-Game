package com.agontuk.RNFusedLocation;

import android.app.Activity;
import android.content.Intent;
import android.location.Location;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes.dex */
public class RNFusedLocationModule extends ReactContextBaseJavaModule implements ActivityEventListener {
    public static final String TAG = "RNFusedLocation";
    private e continuousLocationProvider;
    private int singleLocationProviderKeyCounter;
    private final HashMap<String, e> singleLocationProviders;

    class a implements com.agontuk.RNFusedLocation.b {
        final /* synthetic */ Callback a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f1984b;
        final /* synthetic */ Callback c;

        a(Callback callback, String str, Callback callback2) {
            this.a = callback;
            this.f1984b = str;
            this.c = callback2;
        }

        @Override // com.agontuk.RNFusedLocation.b
        public void a(LocationError locationError, String str) {
            try {
                this.c.invoke(f.a(locationError, str));
            } catch (RuntimeException e2) {
                Log.w(RNFusedLocationModule.TAG, e2.getMessage());
            }
            RNFusedLocationModule.this.singleLocationProviders.remove(this.f1984b);
        }

        @Override // com.agontuk.RNFusedLocation.b
        public void b(Location location) {
            try {
                this.a.invoke(f.i(location));
            } catch (RuntimeException e2) {
                Log.w(RNFusedLocationModule.TAG, e2.getMessage());
            }
            RNFusedLocationModule.this.singleLocationProviders.remove(this.f1984b);
        }
    }

    class b implements com.agontuk.RNFusedLocation.b {
        b() {
        }

        @Override // com.agontuk.RNFusedLocation.b
        public void a(LocationError locationError, String str) {
            RNFusedLocationModule.this.emitEvent("geolocationError", f.a(locationError, str));
        }

        @Override // com.agontuk.RNFusedLocation.b
        public void b(Location location) {
            RNFusedLocationModule.this.emitEvent("geolocationDidChange", f.i(location));
        }
    }

    public RNFusedLocationModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.singleLocationProviderKeyCounter = 1;
        reactApplicationContext.addActivityEventListener(this);
        this.singleLocationProviders = new HashMap<>();
        Log.i(TAG, "RNFusedLocation initialized");
    }

    private e createLocationProvider(boolean z) {
        ReactApplicationContext context = getContext();
        return (z || !f.e(context)) ? new c(context) : new com.agontuk.RNFusedLocation.a(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void emitEvent(String str, WritableMap writableMap) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) getContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, writableMap);
    }

    private ReactApplicationContext getContext() {
        return getReactApplicationContext();
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void getCurrentPosition(ReadableMap readableMap, Callback callback, Callback callback2) {
        if (!f.d(getContext())) {
            try {
                callback2.invoke(f.a(LocationError.PERMISSION_DENIED, null));
                return;
            } catch (RuntimeException e2) {
                Log.w(TAG, e2.getMessage());
                return;
            }
        }
        d dVarA = d.a(readableMap);
        e eVarCreateLocationProvider = createLocationProvider(dVarA.i());
        String str = "provider-" + this.singleLocationProviderKeyCounter;
        this.singleLocationProviders.put(str, eVarCreateLocationProvider);
        this.singleLocationProviderKeyCounter++;
        eVarCreateLocationProvider.d(dVarA, new a(callback, str, callback2));
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return TAG;
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        e eVar = this.continuousLocationProvider;
        if (eVar == null || !eVar.c(i, i2)) {
            Iterator<e> it = this.singleLocationProviders.values().iterator();
            while (it.hasNext() && !it.next().c(i, i2)) {
            }
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }

    @ReactMethod
    public void startObserving(ReadableMap readableMap) {
        if (!f.d(getContext())) {
            emitEvent("geolocationError", f.a(LocationError.PERMISSION_DENIED, null));
            return;
        }
        d dVarA = d.a(readableMap);
        if (this.continuousLocationProvider == null) {
            this.continuousLocationProvider = createLocationProvider(dVarA.i());
        }
        this.continuousLocationProvider.b(dVarA, new b());
    }

    @ReactMethod
    public void stopObserving() {
        e eVar = this.continuousLocationProvider;
        if (eVar != null) {
            eVar.a();
            this.continuousLocationProvider = null;
        }
    }
}
