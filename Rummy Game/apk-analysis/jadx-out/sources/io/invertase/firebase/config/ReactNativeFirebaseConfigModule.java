package io.invertase.firebase.config;

import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.remoteconfig.FirebaseRemoteConfigFetchThrottledException;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseConfigModule extends ReactNativeFirebaseModule {
    private static final String SERVICE_NAME = "Config";
    private final UniversalFirebaseConfigModule module;

    ReactNativeFirebaseConfigModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, SERVICE_NAME);
        this.module = new UniversalFirebaseConfigModule(reactApplicationContext, SERVICE_NAME);
    }

    private void rejectPromiseWithConfigException(Promise promise, Exception exc) {
        if (exc == null) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "unknown", "Operation cannot be completed successfully, due to an unknown error.");
        } else if (exc.getCause() instanceof FirebaseRemoteConfigFetchThrottledException) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "throttled", "fetch() operation cannot be completed successfully, due to throttling.", exc.getMessage());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "failure", "fetch() operation cannot be completed successfully.", exc.getMessage());
        }
    }

    private WritableMap resultWithConstants(Object obj) {
        HashMap map = new HashMap(2);
        map.put("result", obj);
        map.put("constants", this.module.getConstantsForApp("[DEFAULT]"));
        return Arguments.makeNativeMap(map);
    }

    public /* synthetic */ void a(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    @ReactMethod
    public void activate(String str, final Promise promise) {
        this.module.activate(str).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.d
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.a(promise, task);
            }
        });
    }

    public /* synthetic */ void b(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(null));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    public /* synthetic */ void c(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
        } else {
            rejectPromiseWithConfigException(promise, task.m());
        }
    }

    public /* synthetic */ void d(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
        } else {
            rejectPromiseWithConfigException(promise, task.m());
        }
    }

    public /* synthetic */ void e(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
        } else {
            rejectPromiseWithConfigException(promise, task.m());
        }
    }

    @ReactMethod
    public void ensureInitialized(String str, final Promise promise) {
        this.module.ensureInitialized(str).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.c
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.b(promise, task);
            }
        });
    }

    public /* synthetic */ void f(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    @ReactMethod
    public void fetch(String str, double d, final Promise promise) {
        this.module.fetch(str, (long) d).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.c(promise, task);
            }
        });
    }

    @ReactMethod
    public void fetchAndActivate(String str, final Promise promise) {
        this.module.fetchAndActivate(str).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.d(promise, task);
            }
        });
    }

    public /* synthetic */ void g(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        return this.module.getConstants();
    }

    public /* synthetic */ void h(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(resultWithConstants(task.n()));
            return;
        }
        Exception excM = task.m();
        if (excM != null && excM.getMessage().equals("resource_not_found")) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "resource_not_found", "The specified resource name was not found.");
        }
        ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
    }

    @ReactMethod
    public void reset(String str, final Promise promise) {
        this.module.reset(str).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.g
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.e(promise, task);
            }
        });
    }

    @ReactMethod
    public void setConfigSettings(String str, ReadableMap readableMap, final Promise promise) {
        this.module.setConfigSettings(str, Arguments.toBundle(readableMap)).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.a
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.f(promise, task);
            }
        });
    }

    @ReactMethod
    public void setDefaults(String str, ReadableMap readableMap, final Promise promise) {
        this.module.setDefaults(str, readableMap.toHashMap()).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.g(promise, task);
            }
        });
    }

    @ReactMethod
    public void setDefaultsFromResource(String str, String str2, final Promise promise) {
        this.module.setDefaultsFromResource(str, str2).b(new OnCompleteListener() { // from class: io.invertase.firebase.config.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.h(promise, task);
            }
        });
    }
}
