package io.invertase.firebase.messaging;

import android.app.Activity;
import android.content.Intent;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.messaging.FirebaseMessaging;
import com.google.firebase.messaging.v0;
import io.invertase.firebase.common.ReactNativeFirebaseEventEmitter;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseMessagingModule extends ReactNativeFirebaseModule implements ActivityEventListener {
    private static final String TAG = "Messaging";
    ReadableMap initialNotification;
    private HashMap<String, Boolean> initialNotificationMap;

    ReactNativeFirebaseMessagingModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
        this.initialNotification = null;
        this.initialNotificationMap = new HashMap<>();
        reactApplicationContext.addActivityEventListener(this);
    }

    static /* synthetic */ Object a(FirebaseMessaging firebaseMessaging) throws Exception {
        com.google.android.gms.tasks.h.a(firebaseMessaging.d());
        return null;
    }

    static /* synthetic */ void b(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(task.n());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    static /* synthetic */ String c(FirebaseMessaging firebaseMessaging) throws Exception {
        return (String) com.google.android.gms.tasks.h.a(firebaseMessaging.j());
    }

    static /* synthetic */ void d(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(task.n());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    static /* synthetic */ void f(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(Integer.valueOf(((Boolean) task.n()).booleanValue() ? 1 : 0));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    static /* synthetic */ Object g(ReadableMap readableMap) throws Exception {
        FirebaseMessaging.g().A(ReactNativeFirebaseMessagingSerializer.remoteMessageFromReadableMap(readableMap));
        return null;
    }

    static /* synthetic */ void h(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(task.n());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    static /* synthetic */ Object i(Boolean bool) throws Exception {
        FirebaseMessaging.g().B(bool.booleanValue());
        return null;
    }

    static /* synthetic */ void j(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(Boolean.valueOf(FirebaseMessaging.g().n()));
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    static /* synthetic */ void k(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(task.n());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    static /* synthetic */ void l(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(task.n());
        } else {
            ReactNativeFirebaseModule.rejectPromiseWithExceptionMap(promise, task.m());
        }
    }

    private WritableMap popRemoteMessageMapFromMessagingStore(String str) {
        ReactNativeFirebaseMessagingStore messagingStore = ReactNativeFirebaseMessagingStoreHelper.getInstance().getMessagingStore();
        WritableMap firebaseMessageMap = messagingStore.getFirebaseMessageMap(str);
        messagingStore.clearFirebaseMessage(str);
        return firebaseMessageMap;
    }

    @ReactMethod
    public void deleteToken(String str, String str2, final Promise promise) {
        final FirebaseMessaging firebaseMessaging = (FirebaseMessaging) com.google.firebase.h.m(str).h(FirebaseMessaging.class);
        com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.i
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.a(firebaseMessaging);
            }
        }).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.b(promise, task);
            }
        });
    }

    public /* synthetic */ Boolean e() throws Exception {
        return Boolean.valueOf(androidx.core.app.l.i(getReactApplicationContext()).a());
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("isAutoInitEnabled", Boolean.valueOf(FirebaseMessaging.g().n()));
        return map;
    }

    @ReactMethod
    public void getInitialNotification(Promise promise) {
        ReadableMap readableMap = this.initialNotification;
        if (readableMap != null) {
            promise.resolve(readableMap);
            this.initialNotification = null;
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            Intent intent = currentActivity.getIntent();
            if (intent != null && intent.getExtras() != null) {
                String string = intent.getExtras().getString("google.message_id");
                if (string == null) {
                    string = intent.getExtras().getString("message_id");
                }
                if (string != null && this.initialNotificationMap.get(string) == null) {
                    v0 v0Var = ReactNativeFirebaseMessagingReceiver.notifications.get(string);
                    WritableMap writableMapPopRemoteMessageMapFromMessagingStore = v0Var == null ? popRemoteMessageMapFromMessagingStore(string) : ReactNativeFirebaseMessagingSerializer.remoteMessageToWritableMap(v0Var);
                    if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                        promise.resolve(writableMapPopRemoteMessageMapFromMessagingStore);
                        this.initialNotificationMap.put(string, Boolean.TRUE);
                        return;
                    }
                }
            }
        } else {
            Log.w(TAG, "Attempt to call getInitialNotification failed. The current activity is not ready, try calling the method later in the React lifecycle.");
        }
        promise.resolve(null);
    }

    @ReactMethod
    public void getToken(String str, String str2, final Promise promise) {
        final FirebaseMessaging firebaseMessaging = (FirebaseMessaging) com.google.firebase.h.m(str).h(FirebaseMessaging.class);
        com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.c
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.c(firebaseMessaging);
            }
        }).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.d(promise, task);
            }
        });
    }

    @ReactMethod
    public void hasPermission(final Promise promise) {
        com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.e();
            }
        }).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.f
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.f(promise, task);
            }
        });
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        if (intent == null || intent.getExtras() == null) {
            return;
        }
        String string = intent.getExtras().getString("google.message_id");
        if (string == null) {
            string = intent.getExtras().getString("message_id");
        }
        if (string != null) {
            v0 v0Var = ReactNativeFirebaseMessagingReceiver.notifications.get(string);
            WritableMap writableMapPopRemoteMessageMapFromMessagingStore = v0Var == null ? popRemoteMessageMapFromMessagingStore(string) : ReactNativeFirebaseMessagingSerializer.remoteMessageToWritableMap(v0Var);
            if (writableMapPopRemoteMessageMapFromMessagingStore != null) {
                WritableNativeMap writableNativeMap = new WritableNativeMap();
                writableNativeMap.merge(writableMapPopRemoteMessageMapFromMessagingStore);
                this.initialNotification = writableNativeMap;
                ReactNativeFirebaseMessagingReceiver.notifications.remove(string);
                ReactNativeFirebaseEventEmitter.getSharedInstance().sendEvent(ReactNativeFirebaseMessagingSerializer.remoteMessageMapToEvent(writableMapPopRemoteMessageMapFromMessagingStore, Boolean.TRUE));
            }
        }
    }

    @ReactMethod
    public void sendMessage(final ReadableMap readableMap, final Promise promise) {
        com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.g(readableMap);
            }
        }).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.h
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.h(promise, task);
            }
        });
    }

    @ReactMethod
    public void setAutoInitEnabled(final Boolean bool, final Promise promise) {
        com.google.android.gms.tasks.h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.messaging.l
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return ReactNativeFirebaseMessagingModule.i(bool);
            }
        }).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.k
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.j(promise, task);
            }
        });
    }

    @ReactMethod
    public void subscribeToTopic(String str, final Promise promise) {
        FirebaseMessaging.g().F(str).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.j
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.k(promise, task);
            }
        });
    }

    @ReactMethod
    public void unsubscribeFromTopic(String str, final Promise promise) {
        FirebaseMessaging.g().I(str).b(new OnCompleteListener() { // from class: io.invertase.firebase.messaging.a
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseMessagingModule.l(promise, task);
            }
        });
    }
}
