package com.microsoft.codepush.react;

import android.app.Activity;
import android.os.AsyncTask;
import android.os.Handler;
import android.os.Looper;
import android.provider.Settings;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.JSBundleLoader;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.react.s;
import com.reactnativecommunity.webview.RNCWebViewManager;
import java.io.IOException;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class CodePushNativeModule extends ReactContextBaseJavaModule {
    private boolean _allowed;
    private boolean _restartInProgress;
    private ArrayList<Boolean> _restartQueue;
    private String mBinaryContentsHash;
    private String mClientUniqueId;
    private com.microsoft.codepush.react.a mCodePush;
    private LifecycleEventListener mLifecycleEventListener;
    private int mMinimumBackgroundDuration;
    private k mSettingsManager;
    private com.microsoft.codepush.react.b mTelemetryManager;
    private com.microsoft.codepush.react.d mUpdateManager;

    class a implements Runnable {
        final /* synthetic */ Activity a;

        a(CodePushNativeModule codePushNativeModule, Activity activity) {
            this.a = activity;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.recreate();
        }
    }

    class b implements Runnable {
        final /* synthetic */ com.facebook.react.k a;

        b(com.facebook.react.k kVar) {
            this.a = kVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.a.X();
                CodePushNativeModule.this.mCodePush.p();
            } catch (Exception unused) {
                CodePushNativeModule.this.loadBundleLegacy();
            }
        }
    }

    class c extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ ReadableMap a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f5026b;
        final /* synthetic */ Promise c;

        class a implements h {
            private boolean a = false;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private g f5027b = null;

            /* JADX INFO: renamed from: com.microsoft.codepush.react.CodePushNativeModule$c$a$a, reason: collision with other inner class name */
            class RunnableC0291a implements Runnable {

                /* JADX INFO: renamed from: com.microsoft.codepush.react.CodePushNativeModule$c$a$a$a, reason: collision with other inner class name */
                class C0292a extends com.facebook.react.modules.core.a.AbstractC0189a {
                    C0292a() {
                    }

                    @Override // com.facebook.react.modules.core.a.AbstractC0189a
                    public void a(long j) {
                        if (!a.this.f5027b.b()) {
                            a.this.d();
                        }
                        a.this.a = false;
                    }
                }

                RunnableC0291a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    ReactChoreographer.i().m(ReactChoreographer.CallbackType.TIMERS_EVENTS, new C0292a());
                }
            }

            a() {
            }

            @Override // com.microsoft.codepush.react.h
            public void a(g gVar) {
                if (c.this.f5026b) {
                    this.f5027b = gVar;
                    if (gVar.b()) {
                        d();
                    } else {
                        if (this.a) {
                            return;
                        }
                        this.a = true;
                        CodePushNativeModule.this.getReactApplicationContext().runOnUiQueueThread(new RunnableC0291a());
                    }
                }
            }

            public void d() {
                ((DeviceEventManagerModule.RCTDeviceEventEmitter) CodePushNativeModule.this.getReactApplicationContext().getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit("CodePushDownloadProgress", this.f5027b.a());
            }
        }

        c(ReadableMap readableMap, boolean z, Promise promise) {
            this.a = readableMap;
            this.f5026b = z;
            this.c = promise;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            try {
                JSONObject jSONObjectE = com.microsoft.codepush.react.f.e(this.a);
                com.microsoft.codepush.react.f.k(jSONObjectE, "binaryModifiedTime", "" + CodePushNativeModule.this.mCodePush.f());
                CodePushNativeModule.this.mUpdateManager.c(jSONObjectE, CodePushNativeModule.this.mCodePush.e(), new a(), CodePushNativeModule.this.mCodePush.l());
                this.c.resolve(com.microsoft.codepush.react.f.c(CodePushNativeModule.this.mUpdateManager.k(com.microsoft.codepush.react.f.l(this.a, "packageHash"))));
                return null;
            } catch (CodePushInvalidUpdateException e2) {
                com.microsoft.codepush.react.f.i(e2);
                CodePushNativeModule.this.mSettingsManager.h(com.microsoft.codepush.react.f.e(this.a));
                this.c.reject(e2);
                return null;
            } catch (com.microsoft.codepush.react.c e3) {
                e = e3;
                com.microsoft.codepush.react.f.i(e);
                this.c.reject(e);
                return null;
            } catch (IOException e4) {
                e = e4;
                com.microsoft.codepush.react.f.i(e);
                this.c.reject(e);
                return null;
            }
        }
    }

    class d extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ Promise a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5029b;

        d(Promise promise, int i) {
            this.a = promise;
            this.f5029b = i;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            try {
                JSONObject jSONObjectE = CodePushNativeModule.this.mUpdateManager.e();
                if (jSONObjectE == null) {
                    this.a.resolve(null);
                    return null;
                }
                Boolean boolValueOf = Boolean.FALSE;
                if (jSONObjectE.has("packageHash")) {
                    boolValueOf = Boolean.valueOf(CodePushNativeModule.this.mSettingsManager.e(jSONObjectE.optString("packageHash", null)));
                }
                if (this.f5029b == CodePushUpdateState.PENDING.getValue() && !boolValueOf.booleanValue()) {
                    this.a.resolve(null);
                } else if (this.f5029b == CodePushUpdateState.RUNNING.getValue() && boolValueOf.booleanValue()) {
                    JSONObject jSONObjectM = CodePushNativeModule.this.mUpdateManager.m();
                    if (jSONObjectM == null) {
                        this.a.resolve(null);
                        return null;
                    }
                    this.a.resolve(com.microsoft.codepush.react.f.c(jSONObjectM));
                } else {
                    if (CodePushNativeModule.this.mCodePush.u()) {
                        com.microsoft.codepush.react.f.k(jSONObjectE, "_isDebugOnly", Boolean.TRUE);
                    }
                    com.microsoft.codepush.react.f.k(jSONObjectE, "isPending", boolValueOf);
                    this.a.resolve(com.microsoft.codepush.react.f.c(jSONObjectE));
                }
                return null;
            } catch (CodePushMalformedDataException e2) {
                com.microsoft.codepush.react.f.h(e2.getMessage());
                CodePushNativeModule.this.clearUpdates();
                this.a.resolve(null);
            } catch (com.microsoft.codepush.react.c e3) {
                com.microsoft.codepush.react.f.i(e3);
                this.a.reject(e3);
            }
        }
    }

    class e extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ Promise a;

        e(Promise promise) {
            this.a = promise;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            WritableMap writableMapH;
            try {
                if (CodePushNativeModule.this.mCodePush.w()) {
                    CodePushNativeModule.this.mCodePush.y(false);
                    JSONArray jSONArrayA = CodePushNativeModule.this.mSettingsManager.a();
                    if (jSONArrayA != null && jSONArrayA.length() > 0) {
                        try {
                            WritableMap writableMapG = CodePushNativeModule.this.mTelemetryManager.g(com.microsoft.codepush.react.f.c(jSONArrayA.getJSONObject(jSONArrayA.length() - 1)));
                            if (writableMapG != null) {
                                this.a.resolve(writableMapG);
                                return null;
                            }
                        } catch (JSONException e2) {
                            throw new com.microsoft.codepush.react.c("Unable to read failed updates information stored in SharedPreferences.", e2);
                        }
                    }
                } else if (CodePushNativeModule.this.mCodePush.c()) {
                    JSONObject jSONObjectE = CodePushNativeModule.this.mUpdateManager.e();
                    if (jSONObjectE != null && (writableMapH = CodePushNativeModule.this.mTelemetryManager.h(com.microsoft.codepush.react.f.c(jSONObjectE))) != null) {
                        this.a.resolve(writableMapH);
                        return null;
                    }
                } else if (CodePushNativeModule.this.mCodePush.u()) {
                    WritableMap writableMapB = CodePushNativeModule.this.mTelemetryManager.b(CodePushNativeModule.this.mCodePush.d());
                    if (writableMapB != null) {
                        this.a.resolve(writableMapB);
                        return null;
                    }
                } else {
                    WritableMap writableMapF = CodePushNativeModule.this.mTelemetryManager.f();
                    if (writableMapF != null) {
                        this.a.resolve(writableMapF);
                        return null;
                    }
                }
                this.a.resolve("");
            } catch (com.microsoft.codepush.react.c e3) {
                com.microsoft.codepush.react.f.i(e3);
                this.a.reject(e3);
            }
            return null;
        }
    }

    class f extends AsyncTask<Void, Void, Void> {
        final /* synthetic */ ReadableMap a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ int f5031b;
        final /* synthetic */ int c;
        final /* synthetic */ Promise d;

        class a implements LifecycleEventListener {
            private Date a = null;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private Handler f5033b = new Handler(Looper.getMainLooper());
            private Runnable c = new RunnableC0293a();

            /* JADX INFO: renamed from: com.microsoft.codepush.react.CodePushNativeModule$f$a$a, reason: collision with other inner class name */
            class RunnableC0293a implements Runnable {
                RunnableC0293a() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    com.microsoft.codepush.react.f.h("Loading bundle on suspend");
                    CodePushNativeModule.this.restartAppInternal(false);
                }
            }

            a() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostDestroy() {
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostPause() {
                this.a = new Date();
                if (f.this.f5031b == CodePushInstallMode.ON_NEXT_SUSPEND.getValue() && CodePushNativeModule.this.mSettingsManager.e(null)) {
                    this.f5033b.postDelayed(this.c, f.this.c * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA);
                }
            }

            @Override // com.facebook.react.bridge.LifecycleEventListener
            public void onHostResume() {
                this.f5033b.removeCallbacks(this.c);
                if (this.a != null) {
                    long time = (new Date().getTime() - this.a.getTime()) / 1000;
                    if (f.this.f5031b == CodePushInstallMode.IMMEDIATE.getValue() || time >= CodePushNativeModule.this.mMinimumBackgroundDuration) {
                        com.microsoft.codepush.react.f.h("Loading bundle on resume");
                        CodePushNativeModule.this.restartAppInternal(false);
                    }
                }
            }
        }

        f(ReadableMap readableMap, int i, int i2, Promise promise) {
            this.a = readableMap;
            this.f5031b = i;
            this.c = i2;
            this.d = promise;
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void doInBackground(Void... voidArr) {
            try {
                CodePushNativeModule.this.mUpdateManager.q(com.microsoft.codepush.react.f.e(this.a), CodePushNativeModule.this.mSettingsManager.e(null));
                String strL = com.microsoft.codepush.react.f.l(this.a, "packageHash");
                if (strL == null) {
                    throw new com.microsoft.codepush.react.c("Update package to be installed has no hash.");
                }
                CodePushNativeModule.this.mSettingsManager.i(strL, false);
                if (this.f5031b == CodePushInstallMode.ON_NEXT_RESUME.getValue() || this.f5031b == CodePushInstallMode.IMMEDIATE.getValue() || this.f5031b == CodePushInstallMode.ON_NEXT_SUSPEND.getValue()) {
                    CodePushNativeModule.this.mMinimumBackgroundDuration = this.c;
                    if (CodePushNativeModule.this.mLifecycleEventListener == null) {
                        CodePushNativeModule.this.mLifecycleEventListener = new a();
                        CodePushNativeModule.this.getReactApplicationContext().addLifecycleEventListener(CodePushNativeModule.this.mLifecycleEventListener);
                    }
                }
                this.d.resolve("");
                return null;
            } catch (com.microsoft.codepush.react.c e2) {
                com.microsoft.codepush.react.f.i(e2);
                this.d.reject(e2);
            }
        }
    }

    public CodePushNativeModule(ReactApplicationContext reactApplicationContext, com.microsoft.codepush.react.a aVar, com.microsoft.codepush.react.d dVar, com.microsoft.codepush.react.b bVar, k kVar) {
        super(reactApplicationContext);
        this.mBinaryContentsHash = null;
        this.mClientUniqueId = null;
        this.mLifecycleEventListener = null;
        this.mMinimumBackgroundDuration = 0;
        this._allowed = true;
        this._restartInProgress = false;
        this._restartQueue = new ArrayList<>();
        this.mCodePush = aVar;
        this.mSettingsManager = kVar;
        this.mTelemetryManager = bVar;
        this.mUpdateManager = dVar;
        this.mBinaryContentsHash = com.microsoft.codepush.react.e.e(reactApplicationContext, aVar.r());
        this.mClientUniqueId = Settings.Secure.getString(reactApplicationContext.getContentResolver(), "android_id");
    }

    private void clearLifecycleEventListener() {
        if (this.mLifecycleEventListener != null) {
            getReactApplicationContext().removeLifecycleEventListener(this.mLifecycleEventListener);
            this.mLifecycleEventListener = null;
        }
    }

    private void loadBundle() {
        clearLifecycleEventListener();
        try {
            this.mCodePush.a(resolveInstanceManager());
        } catch (Exception unused) {
            this.mCodePush.a(null);
        }
        try {
            com.facebook.react.k kVarResolveInstanceManager = resolveInstanceManager();
            if (kVarResolveInstanceManager == null) {
                return;
            }
            setJSBundle(kVarResolveInstanceManager, this.mCodePush.k(this.mCodePush.e()));
            new Handler(Looper.getMainLooper()).post(new b(kVarResolveInstanceManager));
        } catch (Exception e2) {
            com.microsoft.codepush.react.f.h("Failed to load the bundle, falling back to restarting the Activity (if it exists). " + e2.getMessage());
            loadBundleLegacy();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void loadBundleLegacy() {
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return;
        }
        this.mCodePush.q();
        currentActivity.runOnUiThread(new a(this, currentActivity));
    }

    private void resetReactRootViews(com.facebook.react.k kVar) throws IllegalAccessException, NoSuchFieldException {
        Field declaredField = kVar.getClass().getDeclaredField("mAttachedRootViews");
        declaredField.setAccessible(true);
        List<s> list = (List) declaredField.get(kVar);
        for (s sVar : list) {
            sVar.removeAllViews();
            sVar.setId(-1);
        }
        declaredField.set(kVar, list);
    }

    private com.facebook.react.k resolveInstanceManager() throws IllegalAccessException, NoSuchFieldException {
        com.facebook.react.k kVarM = com.microsoft.codepush.react.a.m();
        if (kVarM != null) {
            return kVarM;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            return null;
        }
        return ((com.facebook.react.i) currentActivity.getApplication()).getReactNativeHost().getReactInstanceManager();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void restartAppInternal(boolean z) {
        if (this._restartInProgress) {
            com.microsoft.codepush.react.f.h("Restart request queued until the current restart is completed");
            this._restartQueue.add(Boolean.valueOf(z));
            return;
        }
        if (!this._allowed) {
            com.microsoft.codepush.react.f.h("Restart request queued until restarts are re-allowed");
            this._restartQueue.add(Boolean.valueOf(z));
            return;
        }
        this._restartInProgress = true;
        if (!z || this.mSettingsManager.e(null)) {
            loadBundle();
            com.microsoft.codepush.react.f.h("Restarting app");
            return;
        }
        this._restartInProgress = false;
        if (this._restartQueue.size() > 0) {
            boolean zBooleanValue = this._restartQueue.get(0).booleanValue();
            this._restartQueue.remove(0);
            restartAppInternal(zBooleanValue);
        }
    }

    private void setJSBundle(com.facebook.react.k kVar, String str) throws IllegalAccessException {
        try {
            JSBundleLoader jSBundleLoaderCreateAssetLoader = str.toLowerCase().startsWith("assets://") ? JSBundleLoader.createAssetLoader(getReactApplicationContext(), str, false) : JSBundleLoader.createFileLoader(str);
            Field declaredField = kVar.getClass().getDeclaredField("mBundleLoader");
            declaredField.setAccessible(true);
            declaredField.set(kVar, jSBundleLoaderCreateAssetLoader);
        } catch (Exception unused) {
            com.microsoft.codepush.react.f.h("Unable to set JSBundle - CodePush may not support this version of React Native");
            throw new IllegalAccessException("Could not setJSBundle");
        }
    }

    @ReactMethod
    public void allow(Promise promise) {
        com.microsoft.codepush.react.f.h("Re-allowing restarts");
        this._allowed = true;
        if (this._restartQueue.size() > 0) {
            com.microsoft.codepush.react.f.h("Executing pending restart");
            boolean zBooleanValue = this._restartQueue.get(0).booleanValue();
            this._restartQueue.remove(0);
            restartAppInternal(zBooleanValue);
        }
        promise.resolve(null);
    }

    @ReactMethod
    public void clearPendingRestart(Promise promise) {
        this._restartQueue.clear();
        promise.resolve(null);
    }

    @ReactMethod
    public void clearUpdates() {
        com.microsoft.codepush.react.f.h("Clearing updates.");
        this.mCodePush.b();
    }

    @ReactMethod
    public void disallow(Promise promise) {
        com.microsoft.codepush.react.f.h("Disallowing restarts");
        this._allowed = false;
        promise.resolve(null);
    }

    @ReactMethod
    public void downloadAndReplaceCurrentBundle(String str) {
        try {
            if (com.microsoft.codepush.react.a.v()) {
                try {
                    this.mUpdateManager.b(str, this.mCodePush.e());
                } catch (IOException e2) {
                    throw new com.microsoft.codepush.react.c("Unable to replace current bundle", e2);
                }
            }
        } catch (CodePushMalformedDataException | com.microsoft.codepush.react.c e3) {
            com.microsoft.codepush.react.f.i(e3);
        }
    }

    @ReactMethod
    public void downloadUpdate(ReadableMap readableMap, boolean z, Promise promise) {
        new c(readableMap, z, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @ReactMethod
    public void getConfiguration(Promise promise) {
        try {
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putString("appVersion", this.mCodePush.d());
            writableMapCreateMap.putString("clientUniqueId", this.mClientUniqueId);
            writableMapCreateMap.putString("deploymentKey", this.mCodePush.h());
            writableMapCreateMap.putString("serverUrl", this.mCodePush.n());
            if (this.mBinaryContentsHash != null) {
                writableMapCreateMap.putString("packageHash", this.mBinaryContentsHash);
            }
            promise.resolve(writableMapCreateMap);
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("codePushInstallModeImmediate", Integer.valueOf(CodePushInstallMode.IMMEDIATE.getValue()));
        map.put("codePushInstallModeOnNextRestart", Integer.valueOf(CodePushInstallMode.ON_NEXT_RESTART.getValue()));
        map.put("codePushInstallModeOnNextResume", Integer.valueOf(CodePushInstallMode.ON_NEXT_RESUME.getValue()));
        map.put("codePushInstallModeOnNextSuspend", Integer.valueOf(CodePushInstallMode.ON_NEXT_SUSPEND.getValue()));
        map.put("codePushUpdateStateRunning", Integer.valueOf(CodePushUpdateState.RUNNING.getValue()));
        map.put("codePushUpdateStatePending", Integer.valueOf(CodePushUpdateState.PENDING.getValue()));
        map.put("codePushUpdateStateLatest", Integer.valueOf(CodePushUpdateState.LATEST.getValue()));
        return map;
    }

    @ReactMethod
    public void getLatestRollbackInfo(Promise promise) {
        try {
            JSONObject jSONObjectB = this.mSettingsManager.b();
            if (jSONObjectB != null) {
                promise.resolve(com.microsoft.codepush.react.f.c(jSONObjectB));
            } else {
                promise.resolve(null);
            }
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "CodePush";
    }

    @ReactMethod
    public void getNewStatusReport(Promise promise) {
        new e(promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @ReactMethod
    public void getUpdateMetadata(int i, Promise promise) {
        new d(promise, i).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @ReactMethod
    public void installUpdate(ReadableMap readableMap, int i, int i2, Promise promise) {
        new f(readableMap, i, i2, promise).executeOnExecutor(AsyncTask.THREAD_POOL_EXECUTOR, new Void[0]);
    }

    @ReactMethod
    public void isFailedUpdate(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(this.mSettingsManager.d(str)));
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }

    @ReactMethod
    public void isFirstRun(String str, Promise promise) {
        try {
            promise.resolve(Boolean.valueOf(this.mCodePush.c() && str != null && str.length() > 0 && str.equals(this.mUpdateManager.h())));
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }

    @ReactMethod
    public void notifyApplicationReady(Promise promise) {
        try {
            this.mSettingsManager.g();
            promise.resolve("");
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }

    @ReactMethod
    public void recordStatusReported(ReadableMap readableMap) {
        try {
            this.mTelemetryManager.k(readableMap);
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
        }
    }

    @ReactMethod
    public void restartApp(boolean z, Promise promise) {
        try {
            restartAppInternal(z);
            promise.resolve(null);
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }

    @ReactMethod
    public void saveStatusReportForRetry(ReadableMap readableMap) {
        try {
            this.mTelemetryManager.l(readableMap);
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
        }
    }

    @ReactMethod
    public void setLatestRollbackInfo(String str, Promise promise) {
        try {
            this.mSettingsManager.j(str);
            promise.resolve(null);
        } catch (com.microsoft.codepush.react.c e2) {
            com.microsoft.codepush.react.f.i(e2);
            promise.reject(e2);
        }
    }
}
