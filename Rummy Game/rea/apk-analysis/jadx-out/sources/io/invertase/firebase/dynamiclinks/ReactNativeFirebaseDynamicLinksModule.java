package io.invertase.firebase.dynamiclinks;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.bridge.WritableNativeMap;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.h;
import in.juspay.hypersdk.core.PaymentConstants;
import io.invertase.firebase.common.ReactNativeFirebaseEvent;
import io.invertase.firebase.common.ReactNativeFirebaseEventEmitter;
import io.invertase.firebase.common.ReactNativeFirebaseModule;
import java.util.Objects;
import java.util.concurrent.Callable;

/* JADX INFO: loaded from: classes3.dex */
public class ReactNativeFirebaseDynamicLinksModule extends ReactNativeFirebaseModule implements ActivityEventListener, LifecycleEventListener {
    private static final String SHORT_LINK_TYPE_SHORT = "SHORT";
    private static final String SHORT_LINK_TYPE_UNGUESSABLE = "UNGUESSABLE";
    private static final String TAG = "DynamicLinks";
    private boolean gotInitialLink;
    private boolean hostResumed;
    private int initialLinkMinimumVersion;
    private String initialLinkUrl;
    private Promise initialPromise;
    private boolean launchedFromHistory;

    ReactNativeFirebaseDynamicLinksModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext, TAG);
        this.initialLinkUrl = null;
        this.initialLinkMinimumVersion = 0;
        this.gotInitialLink = false;
        this.hostResumed = false;
        this.launchedFromHistory = false;
        this.initialPromise = null;
        getReactApplicationContext().addActivityEventListener(this);
        getReactApplicationContext().addLifecycleEventListener(this);
    }

    static /* synthetic */ void b(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(task.n());
        } else {
            Log.e(TAG, "RNFB: Unknown error while building Dynamic Link ", task.m());
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "build-failed", task.m().getMessage());
        }
    }

    private void buildAnalyticsParameters(ReadableMap readableMap, com.google.firebase.dynamiclinks.a.c cVar) {
        if (readableMap == null) {
            return;
        }
        com.google.firebase.dynamiclinks.a.d.C0267a c0267a = new com.google.firebase.dynamiclinks.a.d.C0267a();
        if (readableMap.hasKey("campaign")) {
            c0267a.b(readableMap.getString("campaign"));
        }
        if (readableMap.hasKey("content")) {
            c0267a.c(readableMap.getString("content"));
        }
        if (readableMap.hasKey("medium")) {
            c0267a.d(readableMap.getString("medium"));
        }
        if (readableMap.hasKey("source")) {
            c0267a.e(readableMap.getString("source"));
        }
        if (readableMap.hasKey("term")) {
            c0267a.f(readableMap.getString("term"));
        }
        cVar.f(c0267a.a());
    }

    private void buildAndroidParameters(ReadableMap readableMap, com.google.firebase.dynamiclinks.a.c cVar) {
        if (readableMap == null) {
            return;
        }
        com.google.firebase.dynamiclinks.a.b.C0266a c0266a = new com.google.firebase.dynamiclinks.a.b.C0266a((String) Objects.requireNonNull(readableMap.getString("packageName")));
        if (readableMap.hasKey("fallbackUrl")) {
            c0266a.b(Uri.parse(readableMap.getString("fallbackUrl")));
        }
        if (readableMap.hasKey("minimumVersion")) {
            c0266a.c(Integer.parseInt((String) Objects.requireNonNull(readableMap.getString("minimumVersion"))));
        }
        cVar.d(c0266a.a());
    }

    private void buildIosParameters(ReadableMap readableMap, com.google.firebase.dynamiclinks.a.c cVar) {
        if (readableMap == null) {
            return;
        }
        com.google.firebase.dynamiclinks.a.e.C0268a c0268a = new com.google.firebase.dynamiclinks.a.e.C0268a((String) Objects.requireNonNull(readableMap.getString("bundleId")));
        if (readableMap.hasKey("appStoreId")) {
            c0268a.b(readableMap.getString("appStoreId"));
        }
        if (readableMap.hasKey("customScheme")) {
            c0268a.c(readableMap.getString("customScheme"));
        }
        if (readableMap.hasKey("fallbackUrl")) {
            c0268a.d(Uri.parse(readableMap.getString("fallbackUrl")));
        }
        if (readableMap.hasKey("iPadBundleId")) {
            c0268a.e(readableMap.getString("iPadBundleId"));
        }
        if (readableMap.hasKey("iPadFallbackUrl")) {
            c0268a.f(Uri.parse(readableMap.getString("iPadFallbackUrl")));
        }
        if (readableMap.hasKey("minimumVersion")) {
            c0268a.g(readableMap.getString("minimumVersion"));
        }
        cVar.g(c0268a.a());
    }

    private void buildItunesParameters(ReadableMap readableMap, com.google.firebase.dynamiclinks.a.c cVar) {
        if (readableMap == null) {
            return;
        }
        com.google.firebase.dynamiclinks.a.f.C0269a c0269a = new com.google.firebase.dynamiclinks.a.f.C0269a();
        if (readableMap.hasKey("affiliateToken")) {
            c0269a.b(readableMap.getString("affiliateToken"));
        }
        if (readableMap.hasKey("campaignToken")) {
            c0269a.c(readableMap.getString("campaignToken"));
        }
        if (readableMap.hasKey("providerToken")) {
            c0269a.d(readableMap.getString("providerToken"));
        }
        cVar.h(c0269a.a());
    }

    private void buildNavigationParameters(ReadableMap readableMap, com.google.firebase.dynamiclinks.a.c cVar) {
        if (readableMap == null) {
            return;
        }
        com.google.firebase.dynamiclinks.a.g.C0270a c0270a = new com.google.firebase.dynamiclinks.a.g.C0270a();
        if (readableMap.hasKey("forcedRedirectEnabled")) {
            c0270a.b(readableMap.getBoolean("forcedRedirectEnabled"));
        }
        cVar.j(c0270a.a());
    }

    private void buildSocialParameters(ReadableMap readableMap, com.google.firebase.dynamiclinks.a.c cVar) {
        if (readableMap == null) {
            return;
        }
        com.google.firebase.dynamiclinks.a.h.C0271a c0271a = new com.google.firebase.dynamiclinks.a.h.C0271a();
        if (readableMap.hasKey("descriptionText")) {
            c0271a.b(readableMap.getString("descriptionText"));
        }
        if (readableMap.hasKey("imageUrl")) {
            c0271a.c(Uri.parse(readableMap.getString("imageUrl")));
        }
        if (readableMap.hasKey("title")) {
            c0271a.d(readableMap.getString("title"));
        }
        cVar.k(c0271a.a());
    }

    private com.google.firebase.dynamiclinks.a.c createDynamicLinkBuilder(ReadableMap readableMap) {
        com.google.firebase.dynamiclinks.a.c cVarA = com.google.firebase.dynamiclinks.b.d().a();
        cVarA.i(Uri.parse(readableMap.getString("link")));
        cVarA.e((String) Objects.requireNonNull(readableMap.getString("domainUriPrefix")));
        if (readableMap.hasKey("ios")) {
            buildIosParameters(readableMap.getMap("ios"), cVarA);
        }
        if (readableMap.hasKey("itunes")) {
            buildItunesParameters(readableMap.getMap("itunes"), cVarA);
        }
        if (readableMap.hasKey("social")) {
            buildSocialParameters(readableMap.getMap("social"), cVarA);
        }
        if (readableMap.hasKey(PaymentConstants.SubCategory.LifeCycle.ANDROID)) {
            buildAndroidParameters(readableMap.getMap(PaymentConstants.SubCategory.LifeCycle.ANDROID), cVarA);
        }
        if (readableMap.hasKey("analytics")) {
            buildAnalyticsParameters(readableMap.getMap("analytics"), cVarA);
        }
        if (readableMap.hasKey("navigation")) {
            buildNavigationParameters(readableMap.getMap("navigation"), cVarA);
        }
        return cVarA;
    }

    static /* synthetic */ void d(Promise promise, Task task) {
        if (task.r()) {
            promise.resolve(((com.google.firebase.dynamiclinks.d) task.n()).w().toString());
            return;
        }
        Log.e(TAG, "RNFB: Unknown error while building Dynamic Link " + task.m().getMessage());
        ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "build-failed", task.m().getMessage());
    }

    private WritableMap dynamicLinkToWritableMap(String str, int i, WritableMap writableMap) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString(PaymentConstants.URL, str);
        if (i == 0) {
            writableMapCreateMap.putNull("minimumAppVersion");
        } else {
            writableMapCreateMap.putInt("minimumAppVersion", i);
        }
        writableMapCreateMap.putMap("utmParameters", writableMap);
        return writableMapCreateMap;
    }

    public /* synthetic */ String a(ReadableMap readableMap) throws Exception {
        return createDynamicLinkBuilder(readableMap).a().a().toString();
    }

    @ReactMethod
    public void buildLink(final ReadableMap readableMap, final Promise promise) {
        h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.dynamiclinks.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.a(readableMap);
            }
        }).c(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.dynamiclinks.e
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseDynamicLinksModule.b(promise, task);
            }
        });
    }

    @ReactMethod
    public void buildShortLink(final ReadableMap readableMap, final String str, final Promise promise) {
        h.d(getExecutor(), new Callable() { // from class: io.invertase.firebase.dynamiclinks.a
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.c(readableMap, str);
            }
        }).c(getExecutor(), new OnCompleteListener() { // from class: io.invertase.firebase.dynamiclinks.c
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                ReactNativeFirebaseDynamicLinksModule.d(promise, task);
            }
        });
    }

    public /* synthetic */ com.google.firebase.dynamiclinks.d c(ReadableMap readableMap, String str) throws Exception {
        com.google.firebase.dynamiclinks.a.c cVarCreateDynamicLinkBuilder = createDynamicLinkBuilder(readableMap);
        if (SHORT_LINK_TYPE_SHORT.equals(str)) {
            return (com.google.firebase.dynamiclinks.d) h.a(cVarCreateDynamicLinkBuilder.c(2));
        }
        return SHORT_LINK_TYPE_UNGUESSABLE.equals(str) ? (com.google.firebase.dynamiclinks.d) h.a(cVarCreateDynamicLinkBuilder.c(1)) : (com.google.firebase.dynamiclinks.d) h.a(cVarCreateDynamicLinkBuilder.b());
    }

    public /* synthetic */ void e(Promise promise, Task task) {
        if (!task.r()) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "initial-link-error", task.m().getMessage());
            return;
        }
        this.gotInitialLink = true;
        com.google.firebase.dynamiclinks.c cVar = (com.google.firebase.dynamiclinks.c) task.n();
        WritableNativeMap writableNativeMap = new WritableNativeMap();
        if (cVar != null) {
            this.initialLinkUrl = cVar.a().toString();
            this.initialLinkMinimumVersion = cVar.b();
            writableNativeMap = Arguments.makeNativeMap(cVar.c());
        }
        String str = this.initialLinkUrl;
        if (str == null || this.launchedFromHistory) {
            promise.resolve(null);
        } else {
            promise.resolve(dynamicLinkToWritableMap(str, this.initialLinkMinimumVersion, writableNativeMap));
        }
    }

    public /* synthetic */ void f(Task task) {
        if (!task.r()) {
            Log.e(TAG, "RNFB: An unknown exception occurred calling getDynamicLink", task.m());
            return;
        }
        com.google.firebase.dynamiclinks.c cVar = (com.google.firebase.dynamiclinks.c) task.n();
        if (cVar != null) {
            ReactNativeFirebaseEventEmitter.getSharedInstance().sendEvent(new ReactNativeFirebaseEvent("dynamic_links_link_received", dynamicLinkToWritableMap(cVar.a().toString(), cVar.b(), Arguments.makeNativeMap(cVar.c()))));
        }
    }

    public /* synthetic */ void g(Promise promise, Task task) {
        if (!task.r()) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "resolve-link-error", task.m().getMessage());
            return;
        }
        com.google.firebase.dynamiclinks.c cVar = (com.google.firebase.dynamiclinks.c) task.n();
        if (cVar == null || cVar.a() == null || cVar.a().toString() == null) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "not-found", "Dynamic link not found");
        } else {
            promise.resolve(dynamicLinkToWritableMap(cVar.a().toString(), cVar.b(), Arguments.makeNativeMap(cVar.c())));
        }
    }

    @ReactMethod
    public void getInitialLink(final Promise promise) {
        if (this.gotInitialLink) {
            promise.resolve(null);
            return;
        }
        if (!this.hostResumed) {
            this.initialPromise = promise;
            return;
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity == null) {
            promise.resolve(null);
            return;
        }
        Intent intent = currentActivity.getIntent();
        if (intent == null) {
            promise.resolve(null);
        } else {
            this.launchedFromHistory = (intent == null || (intent.getFlags() & 1048576) == 0) ? false : true;
            com.google.firebase.dynamiclinks.b.d().b(intent).b(new OnCompleteListener() { // from class: io.invertase.firebase.dynamiclinks.g
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.a.e(promise, task);
                }
            });
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
    }

    @Override // io.invertase.firebase.common.ReactNativeFirebaseModule, com.facebook.react.bridge.BaseJavaModule, com.facebook.react.bridge.NativeModule
    public void onCatalystInstanceDestroy() {
        getReactApplicationContext().removeActivityEventListener(this);
        getReactApplicationContext().addLifecycleEventListener(this);
        super.onCatalystInstanceDestroy();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        this.initialLinkUrl = null;
        this.gotInitialLink = false;
        this.initialLinkMinimumVersion = 0;
        this.launchedFromHistory = false;
        this.initialPromise = null;
        this.hostResumed = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        this.hostResumed = false;
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        this.hostResumed = true;
        Promise promise = this.initialPromise;
        if (promise != null) {
            getInitialLink(promise);
            this.initialPromise = null;
        }
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
        com.google.firebase.dynamiclinks.b.d().b(intent).b(new OnCompleteListener() { // from class: io.invertase.firebase.dynamiclinks.b
            @Override // com.google.android.gms.tasks.OnCompleteListener
            public final void onComplete(Task task) {
                this.a.f(task);
            }
        });
    }

    @ReactMethod
    public void resolveLink(String str, final Promise promise) {
        try {
            com.google.firebase.dynamiclinks.b.d().c(Uri.parse(str)).b(new OnCompleteListener() { // from class: io.invertase.firebase.dynamiclinks.f
                @Override // com.google.android.gms.tasks.OnCompleteListener
                public final void onComplete(Task task) {
                    this.a.g(promise, task);
                }
            });
        } catch (Exception unused) {
            ReactNativeFirebaseModule.rejectPromiseWithCodeAndMessage(promise, "resolve-link-error", "Unknown resolve failure");
        }
    }
}
