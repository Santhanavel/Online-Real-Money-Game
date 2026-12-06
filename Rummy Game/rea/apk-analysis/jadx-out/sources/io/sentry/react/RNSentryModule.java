package io.sentry.react;

import android.app.Activity;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.util.SparseIntArray;
import androidx.core.app.FrameMetricsAggregator;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.WritableMap;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import io.sentry.Breadcrumb;
import io.sentry.HubAdapter;
import io.sentry.Integration;
import io.sentry.Scope;
import io.sentry.ScopeCallback;
import io.sentry.Sentry;
import io.sentry.SentryBaseEvent;
import io.sentry.SentryEvent;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.UncaughtExceptionHandlerIntegration;
import io.sentry.android.core.AnrIntegration;
import io.sentry.android.core.AppStartState;
import io.sentry.android.core.NdkIntegration;
import io.sentry.android.core.SentryAndroid;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.SdkVersion;
import io.sentry.protocol.SentryException;
import io.sentry.protocol.SentryPackage;
import io.sentry.protocol.User;
import java.io.File;
import java.io.FileOutputStream;
import java.io.UnsupportedEncodingException;
import java.nio.charset.Charset;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import java.util.logging.Level;
import java.util.logging.Logger;

/* JADX INFO: loaded from: classes3.dex */
@com.facebook.react.x.a.a(name = RNSentryModule.NAME)
public class RNSentryModule extends ReactContextBaseJavaModule {
    private static final int FROZEN_FRAME_THRESHOLD = 700;
    public static final String NAME = "RNSentry";
    private static final int SLOW_FRAME_THRESHOLD = 16;
    private static boolean didFetchAppStart;
    private static final Logger logger = Logger.getLogger("react-native-sentry");
    private boolean androidXAvailable;
    private FrameMetricsAggregator frameMetricsAggregator;
    private PackageInfo packageInfo;

    public RNSentryModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.packageInfo = null;
        this.frameMetricsAggregator = null;
        this.androidXAvailable = true;
        this.packageInfo = getPackageInfo(reactApplicationContext);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    static /* synthetic */ void a(ReadableMap readableMap, Scope scope) {
        Breadcrumb breadcrumb = new Breadcrumb();
        if (readableMap.hasKey("message")) {
            breadcrumb.setMessage(readableMap.getString("message"));
        }
        if (readableMap.hasKey("type")) {
            breadcrumb.setType(readableMap.getString("type"));
        }
        if (readableMap.hasKey("category")) {
            breadcrumb.setCategory(readableMap.getString("category"));
        }
        if (readableMap.hasKey("level")) {
            String string = readableMap.getString("level");
            byte b2 = -1;
            switch (string.hashCode()) {
                case 3237038:
                    if (string.equals("info")) {
                        b2 = 2;
                    }
                    break;
                case 95458899:
                    if (string.equals("debug")) {
                        b2 = 3;
                    }
                    break;
                case 96784904:
                    if (string.equals("error")) {
                        b2 = 4;
                    }
                    break;
                case 97203460:
                    if (string.equals("fatal")) {
                        b2 = 0;
                    }
                    break;
                case 1124446108:
                    if (string.equals(PaymentConstants.LogLevel.WARNING)) {
                        b2 = 1;
                    }
                    break;
            }
            if (b2 == 0) {
                breadcrumb.setLevel(SentryLevel.FATAL);
            } else if (b2 == 1) {
                breadcrumb.setLevel(SentryLevel.WARNING);
            } else if (b2 == 2) {
                breadcrumb.setLevel(SentryLevel.INFO);
            } else if (b2 == 3) {
                breadcrumb.setLevel(SentryLevel.DEBUG);
            } else if (b2 != 4) {
                breadcrumb.setLevel(SentryLevel.ERROR);
            } else {
                breadcrumb.setLevel(SentryLevel.ERROR);
            }
        }
        if (readableMap.hasKey(Labels.Device.DATA)) {
            ReadableMap map = readableMap.getMap(Labels.Device.DATA);
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = map.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                breadcrumb.setData(strNextKey, map.getString(strNextKey));
            }
        }
        scope.addBreadcrumb(breadcrumb);
    }

    private void addPackages(SentryEvent sentryEvent, SdkVersion sdkVersion) {
        SdkVersion sdk = sentryEvent.getSdk();
        if (sdk == null || !sdk.getName().equals("sentry.javascript.react-native") || sdkVersion == null) {
            return;
        }
        List<SentryPackage> packages = sdkVersion.getPackages();
        if (packages != null) {
            for (SentryPackage sentryPackage : packages) {
                sdk.addPackage(sentryPackage.getName(), sentryPackage.getVersion());
            }
        }
        List<String> integrations = sdkVersion.getIntegrations();
        if (integrations != null) {
            Iterator<String> it = integrations.iterator();
            while (it.hasNext()) {
                sdk.addIntegration(it.next());
            }
        }
        sentryEvent.setSdk(sdk);
    }

    private boolean checkAndroidXAvailability() {
        try {
            Class.forName("androidx.core.app.FrameMetricsAggregator");
            return true;
        } catch (ClassNotFoundException unused) {
            return false;
        }
    }

    private static PackageInfo getPackageInfo(Context context) {
        try {
            return context.getPackageManager().getPackageInfo(context.getPackageName(), 0);
        } catch (PackageManager.NameNotFoundException unused) {
            logger.warning("Error getting package info.");
            return null;
        }
    }

    static /* synthetic */ void h(ReadableMap readableMap, ReadableMap readableMap2, Scope scope) {
        if (readableMap == null && readableMap2 == null) {
            scope.setUser(null);
            return;
        }
        User user = new User();
        if (readableMap != null) {
            if (readableMap.hasKey("email")) {
                user.setEmail(readableMap.getString("email"));
            }
            if (readableMap.hasKey("id")) {
                user.setId(readableMap.getString("id"));
            }
            if (readableMap.hasKey("username")) {
                user.setUsername(readableMap.getString("username"));
            }
            if (readableMap.hasKey("ip_address")) {
                user.setIpAddress(readableMap.getString("ip_address"));
            }
        }
        if (readableMap2 != null) {
            HashMap map = new HashMap();
            ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap2.keySetIterator();
            while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                map.put(strNextKey, readableMap2.getString(strNextKey));
            }
            user.setOthers(map);
        }
        scope.setUser(user);
    }

    private boolean isFrameMetricsAggregatorAvailable() {
        return this.androidXAvailable && this.frameMetricsAggregator != null;
    }

    private void setEventEnvironmentTag(SentryEvent sentryEvent, String str, String str2) {
        sentryEvent.setTag("event.origin", str);
        sentryEvent.setTag("event.environment", str2);
    }

    private void setEventOriginTag(SentryEvent sentryEvent) {
        SdkVersion sdk = sentryEvent.getSdk();
        if (sdk != null) {
            String name = sdk.getName();
            byte b2 = -1;
            int iHashCode = name.hashCode();
            if (iHashCode != 1007080710) {
                if (iHashCode == 1247773778 && name.equals(io.sentry.android.core.BuildConfig.SENTRY_ANDROID_SDK_NAME)) {
                    b2 = 1;
                }
            } else if (name.equals("sentry.native")) {
                b2 = 0;
            }
            if (b2 == 0) {
                setEventEnvironmentTag(sentryEvent, PaymentConstants.SubCategory.LifeCycle.ANDROID, "native");
            } else {
                if (b2 != 1) {
                    return;
                }
                setEventEnvironmentTag(sentryEvent, PaymentConstants.SubCategory.LifeCycle.ANDROID, SentryBaseEvent.DEFAULT_PLATFORM);
            }
        }
    }

    @ReactMethod
    public void addBreadcrumb(final ReadableMap readableMap) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.h
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                RNSentryModule.a(readableMap, scope);
            }
        });
    }

    public /* synthetic */ void c(ReadableMap readableMap, final SentryAndroidOptions sentryAndroidOptions) {
        if (readableMap.hasKey("debug") && readableMap.getBoolean("debug")) {
            sentryAndroidOptions.setDebug(Boolean.TRUE);
            logger.setLevel(Level.INFO);
        }
        if (!readableMap.hasKey("dsn") || readableMap.getString("dsn") == null) {
            sentryAndroidOptions.setDsn("");
        } else {
            String string = readableMap.getString("dsn");
            logger.info(String.format("Starting with DSN: '%s'", string));
            sentryAndroidOptions.setDsn(string);
        }
        if (readableMap.hasKey("maxBreadcrumbs")) {
            sentryAndroidOptions.setMaxBreadcrumbs(readableMap.getInt("maxBreadcrumbs"));
        }
        if (readableMap.hasKey("maxCacheItems")) {
            sentryAndroidOptions.setMaxCacheItems(readableMap.getInt("maxCacheItems"));
        }
        if (readableMap.hasKey(PaymentConstants.ENV) && readableMap.getString(PaymentConstants.ENV) != null) {
            sentryAndroidOptions.setEnvironment(readableMap.getString(PaymentConstants.ENV));
        }
        if (readableMap.hasKey("release") && readableMap.getString("release") != null) {
            sentryAndroidOptions.setRelease(readableMap.getString("release"));
        }
        if (readableMap.hasKey("dist") && readableMap.getString("dist") != null) {
            sentryAndroidOptions.setDist(readableMap.getString("dist"));
        }
        if (readableMap.hasKey("enableAutoSessionTracking")) {
            sentryAndroidOptions.setEnableAutoSessionTracking(readableMap.getBoolean("enableAutoSessionTracking"));
        }
        if (readableMap.hasKey("sessionTrackingIntervalMillis")) {
            sentryAndroidOptions.setSessionTrackingIntervalMillis(readableMap.getInt("sessionTrackingIntervalMillis"));
        }
        if (readableMap.hasKey("shutdownTimeout")) {
            sentryAndroidOptions.setShutdownTimeout(readableMap.getInt("shutdownTimeout"));
        }
        if (readableMap.hasKey("enableNdkScopeSync")) {
            sentryAndroidOptions.setEnableScopeSync(readableMap.getBoolean("enableNdkScopeSync"));
        }
        if (readableMap.hasKey("attachStacktrace")) {
            sentryAndroidOptions.setAttachStacktrace(readableMap.getBoolean("attachStacktrace"));
        }
        if (readableMap.hasKey("attachThreads")) {
            sentryAndroidOptions.setAttachThreads(readableMap.getBoolean("attachThreads"));
        }
        if (readableMap.hasKey("sendDefaultPii")) {
            sentryAndroidOptions.setSendDefaultPii(readableMap.getBoolean("sendDefaultPii"));
        }
        if (readableMap.hasKey("enableAutoPerformanceTracking") && readableMap.getBoolean("enableAutoPerformanceTracking")) {
            boolean zCheckAndroidXAvailability = checkAndroidXAvailability();
            this.androidXAvailable = zCheckAndroidXAvailability;
            if (zCheckAndroidXAvailability) {
                this.frameMetricsAggregator = new FrameMetricsAggregator();
                Activity currentActivity = getCurrentActivity();
                FrameMetricsAggregator frameMetricsAggregator = this.frameMetricsAggregator;
                if (frameMetricsAggregator != null && currentActivity != null) {
                    try {
                        frameMetricsAggregator.a(currentActivity);
                    } catch (Throwable unused) {
                        logger.warning("Error adding Activity to frameMetricsAggregator.");
                    }
                }
            } else {
                logger.warning("androidx.core' isn't available as a dependency.");
            }
        } else {
            disableNativeFramesTracking();
        }
        sentryAndroidOptions.setBeforeSend(new SentryOptions.BeforeSendCallback() { // from class: io.sentry.react.a
            @Override // io.sentry.SentryOptions.BeforeSendCallback
            public final SentryEvent execute(SentryEvent sentryEvent, Object obj) {
                return this.a.d(sentryAndroidOptions, sentryEvent, obj);
            }
        });
        if (readableMap.hasKey("enableNativeCrashHandling") && !readableMap.getBoolean("enableNativeCrashHandling")) {
            List<Integration> integrations = sentryAndroidOptions.getIntegrations();
            for (Integration integration : integrations) {
                if ((integration instanceof UncaughtExceptionHandlerIntegration) || (integration instanceof AnrIntegration) || (integration instanceof NdkIntegration)) {
                    integrations.remove(integration);
                }
            }
        }
        logger.info(String.format("Native Integrations '%s'", sentryAndroidOptions.getIntegrations().toString()));
    }

    @ReactMethod
    public void captureEnvelope(String str, Promise promise) {
        try {
            String outboxPath = HubAdapter.getInstance().getOptions().getOutboxPath();
            if (outboxPath == null) {
                logger.severe("Error retrieving outboxPath. Envelope will not be sent. Is the Android SDK initialized?");
            } else {
                FileOutputStream fileOutputStream = new FileOutputStream(new File(outboxPath, UUID.randomUUID().toString()));
                try {
                    fileOutputStream.write(str.getBytes(Charset.forName("UTF-8")));
                    fileOutputStream.close();
                } catch (Throwable th) {
                    try {
                        throw th;
                    } catch (Throwable th2) {
                        try {
                            fileOutputStream.close();
                        } catch (Throwable th3) {
                            th.addSuppressed(th3);
                        }
                        throw th2;
                    }
                }
            }
        } catch (Throwable unused) {
            logger.severe("Error reading envelope");
        }
        promise.resolve(Boolean.TRUE);
    }

    @ReactMethod
    public void clearBreadcrumbs() {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.c
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                scope.clearBreadcrumbs();
            }
        });
    }

    @ReactMethod
    public void closeNativeSdk(Promise promise) {
        Sentry.close();
        disableNativeFramesTracking();
        promise.resolve(Boolean.TRUE);
    }

    @ReactMethod
    public void crash() {
        throw new RuntimeException("TEST - Sentry Client Crash (only works in release mode)");
    }

    public /* synthetic */ SentryEvent d(SentryAndroidOptions sentryAndroidOptions, SentryEvent sentryEvent, Object obj) {
        try {
            SentryException sentryException = sentryEvent.getExceptions().get(0);
            if (sentryException != null && sentryException.getType().contains("JavascriptException")) {
                return null;
            }
        } catch (Throwable unused) {
        }
        setEventOriginTag(sentryEvent);
        addPackages(sentryEvent, sentryAndroidOptions.getSdkVersion());
        return sentryEvent;
    }

    @ReactMethod
    public void disableNativeFramesTracking() {
        if (isFrameMetricsAggregatorAvailable()) {
            this.frameMetricsAggregator.e();
            this.frameMetricsAggregator = null;
        }
    }

    @ReactMethod
    public void fetchNativeAppStart(Promise promise) {
        AppStartState appStartState = AppStartState.getInstance();
        Date appStartTime = appStartState.getAppStartTime();
        Boolean boolIsColdStart = appStartState.isColdStart();
        if (appStartTime == null) {
            logger.warning("App start won't be sent due to missing appStartTime.");
            promise.resolve(null);
        } else if (boolIsColdStart == null) {
            logger.warning("App start won't be sent due to missing isColdStart.");
            promise.resolve(null);
        } else {
            double time = appStartTime.getTime();
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putDouble("appStartTime", time);
            writableMapCreateMap.putBoolean("isColdStart", boolIsColdStart.booleanValue());
            writableMapCreateMap.putBoolean("didFetchAppStart", didFetchAppStart);
            promise.resolve(writableMapCreateMap);
        }
        didFetchAppStart = true;
    }

    @ReactMethod
    public void fetchNativeFrames(Promise promise) {
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        if (!isFrameMetricsAggregatorAvailable()) {
            promise.resolve(null);
            return;
        }
        try {
            SparseIntArray[] sparseIntArrayArrB = this.frameMetricsAggregator.b();
            int i3 = 0;
            if (sparseIntArrayArrB == null || (sparseIntArray = sparseIntArrayArrB[0]) == null) {
                i = 0;
                i2 = 0;
            } else {
                int i4 = 0;
                i = 0;
                i2 = 0;
                while (i3 < sparseIntArray.size()) {
                    int iKeyAt = sparseIntArray.keyAt(i3);
                    int iValueAt = sparseIntArray.valueAt(i3);
                    i4 += iValueAt;
                    if (iKeyAt > 700) {
                        i2 += iValueAt;
                    } else if (iKeyAt > 16) {
                        i += iValueAt;
                    }
                    i3++;
                }
                i3 = i4;
            }
            if (i3 == 0 && i == 0 && i2 == 0) {
                promise.resolve(null);
                return;
            }
            WritableMap writableMapCreateMap = Arguments.createMap();
            writableMapCreateMap.putInt("totalFrames", i3);
            writableMapCreateMap.putInt("slowFrames", i);
            writableMapCreateMap.putInt("frozenFrames", i2);
            promise.resolve(writableMapCreateMap);
        } catch (Throwable unused) {
            logger.warning("Error fetching native frames.");
            promise.resolve(null);
        }
    }

    @ReactMethod
    public void fetchNativeRelease(Promise promise) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("id", this.packageInfo.packageName);
        writableMapCreateMap.putString(Constants.VERSION, this.packageInfo.versionName);
        writableMapCreateMap.putString("build", String.valueOf(this.packageInfo.versionCode));
        promise.resolve(writableMapCreateMap);
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("nativeClientAvailable", Boolean.TRUE);
        map.put("nativeTransport", Boolean.TRUE);
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return NAME;
    }

    @ReactMethod
    public void getStringBytesLength(String str, Promise promise) {
        try {
            promise.resolve(Integer.valueOf(str.getBytes("UTF-8").length));
        } catch (UnsupportedEncodingException e2) {
            promise.reject(e2);
        }
    }

    @ReactMethod
    public void initNativeSdk(final ReadableMap readableMap, Promise promise) {
        SentryAndroid.init(getReactApplicationContext(), (Sentry.OptionsConfiguration<SentryAndroidOptions>) new Sentry.OptionsConfiguration() { // from class: io.sentry.react.g
            @Override // io.sentry.Sentry.OptionsConfiguration
            public final void configure(SentryOptions sentryOptions) {
                this.a.c(readableMap, (SentryAndroidOptions) sentryOptions);
            }
        });
        promise.resolve(Boolean.TRUE);
    }

    @ReactMethod
    public void setContext(final String str, final ReadableMap readableMap) {
        if (str == null || readableMap == null) {
            return;
        }
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.d
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                scope.setContexts(str, readableMap.toHashMap());
            }
        });
    }

    @ReactMethod
    public void setExtra(final String str, final String str2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.b
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                scope.setExtra(str, str2);
            }
        });
    }

    @ReactMethod
    public void setTag(final String str, final String str2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.e
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                scope.setTag(str, str2);
            }
        });
    }

    @ReactMethod
    public void setUser(final ReadableMap readableMap, final ReadableMap readableMap2) {
        Sentry.configureScope(new ScopeCallback() { // from class: io.sentry.react.f
            @Override // io.sentry.ScopeCallback
            public final void run(Scope scope) {
                RNSentryModule.h(readableMap, readableMap2, scope);
            }
        });
    }
}
