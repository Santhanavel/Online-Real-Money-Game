package com.clevertap.react;

import android.location.Location;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.util.Log;
import com.clevertap.android.sdk.CleverTapAPI;
import com.clevertap.android.sdk.a0;
import com.clevertap.android.sdk.g;
import com.clevertap.android.sdk.h;
import com.clevertap.android.sdk.h0;
import com.clevertap.android.sdk.i0;
import com.clevertap.android.sdk.inbox.i;
import com.clevertap.android.sdk.l0.d;
import com.clevertap.android.sdk.product_config.CTProductConfigController;
import com.clevertap.android.sdk.product_config.c;
import com.clevertap.android.sdk.y;
import com.clevertap.android.sdk.z;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.ReadableMapKeySetIterator;
import com.facebook.react.bridge.ReadableType;
import com.facebook.react.bridge.WritableArray;
import com.facebook.react.bridge.WritableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class CleverTapModule extends ReactContextBaseJavaModule implements h0, z, h, a0, y, com.clevertap.android.sdk.displayunits.b, c, g, com.clevertap.android.sdk.pushnotification.a {
    private static final String BPS = "BPS";
    private static final String CLEVERTAP_FEATURE_FLAGS_DID_UPDATE = "CleverTapFeatureFlagsDidUpdate";
    private static final String CLEVERTAP_INBOX_DID_INITIALIZE = "CleverTapInboxDidInitialize";
    private static final String CLEVERTAP_INBOX_MESSAGES_DID_UPDATE = "CleverTapInboxMessagesDidUpdate";
    private static final String CLEVERTAP_IN_APP_NOTIFICATION_DISMISSED = "CleverTapInAppNotificationDismissed";
    private static final String CLEVERTAP_ON_DISPLAY_UNITS_LOADED = "CleverTapDisplayUnitsLoaded";
    private static final String CLEVERTAP_ON_INAPP_BUTTON_CLICK = "CleverTapInAppNotificationButtonTapped";
    private static final String CLEVERTAP_ON_INBOX_BUTTON_CLICK = "CleverTapInboxMessageButtonTapped";
    private static final String CLEVERTAP_PRODUCT_CONFIG_DID_ACTIVATE = "CleverTapProductConfigDidActivate";
    private static final String CLEVERTAP_PRODUCT_CONFIG_DID_FETCH = "CleverTapProductConfigDidFetch";
    private static final String CLEVERTAP_PRODUCT_CONFIG_DID_INITIALIZE = "CleverTapProductConfigDidInitialize";
    private static final String CLEVERTAP_PROFILE_DID_INITIALIZE = "CleverTapProfileDidInitialize";
    private static final String CLEVERTAP_PROFILE_SYNC = "CleverTapProfileSync";
    private static final String CLEVERTAP_PUSH_NOTIFICATION_CLICKED = "CleverTapPushNotificationClicked";
    private static final String FCM = "FCM";
    private static final String HPS = "HPS";
    private static final String REACT_MODULE_NAME = "CleverTapReact";
    private static final String TAG = "CleverTapReact";
    private static final String XPS = "XPS";
    private static Uri mlaunchURI;
    private final ReactApplicationContext context;
    private CleverTapAPI mCleverTap;

    private enum ErrorMessages {
        CLEVERTAP_NOT_INITIALIZED("CleverTap not initialized"),
        PRODUCTCONFIG_NOT_INITIALIZED("Product Config not initialized"),
        FF_NOT_INITIALIZED("Feature Flags not initialized");

        private final String errorMessage;

        ErrorMessages(String str) {
            this.errorMessage = str;
        }

        public String getErrorMessage() {
            return this.errorMessage;
        }
    }

    private enum InBoxMessages {
        ALL(0),
        UNREAD(1);

        private final int value;

        InBoxMessages(int i) {
            this.value = i;
        }
    }

    class a implements d {
        final /* synthetic */ Callback a;

        a(Callback callback) {
            this.a = callback;
        }

        @Override // com.clevertap.android.sdk.l0.d
        public void a(String str) {
            CleverTapModule.this.callbackWithErrorAndResult(this.a, null, str);
        }
    }

    static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ReadableType.values().length];
            a = iArr;
            try {
                iArr[ReadableType.Null.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ReadableType.Boolean.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ReadableType.Number.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ReadableType.String.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ReadableType.Map.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[ReadableType.Array.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public CleverTapModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = reactApplicationContext;
        getCleverTapAPI();
    }

    private static ArrayList<String> arrayListStringFromReadableArray(ReadableArray readableArray) {
        ArrayList<String> arrayList = new ArrayList<>();
        for (int i = 0; i < readableArray.size(); i++) {
            int i2 = b.a[readableArray.getType(i).ordinal()];
            if (i2 == 2) {
                arrayList.add(String.valueOf(readableArray.getBoolean(i)));
            } else if (i2 == 3) {
                arrayList.add(String.valueOf(readableArray.getDouble(i)));
            } else if (i2 == 4) {
                arrayList.add(readableArray.getString(i));
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void callbackWithErrorAndResult(Callback callback, String str, Object obj) {
        if (callback == null) {
            Log.i("CleverTapReact", "CleverTap callback is null");
            return;
        }
        try {
            callback.invoke(str, obj);
        } catch (Throwable th) {
            Log.e("CleverTapReact", th.getLocalizedMessage());
        }
    }

    private boolean checkKitkatVersion(String str) {
        if (Build.VERSION.SDK_INT >= 19) {
            return true;
        }
        Log.e("CleverTapReact", "Call requires API level 19 (current min is " + Build.VERSION.SDK_INT + "):" + str);
        return false;
    }

    private static WritableMap eventDetailToWritableMap(com.clevertap.android.sdk.events.b bVar) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (bVar != null) {
            writableMapCreateMap.putString("name", bVar.d());
            writableMapCreateMap.putInt("firstTime", bVar.b());
            writableMapCreateMap.putInt("lastTime", bVar.c());
            writableMapCreateMap.putInt("count", bVar.a());
        }
        return writableMapCreateMap;
    }

    private static WritableMap eventHistoryToWritableMap(Map<String, com.clevertap.android.sdk.events.b> map) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (map != null) {
            for (String str : map.keySet()) {
                writableMapCreateMap.putMap(str, eventDetailToWritableMap(map.get(str)));
            }
        }
        return writableMapCreateMap;
    }

    private <T> HashMap<String, T> eventPropsFromReadableMap(ReadableMap readableMap, Class<T> cls) {
        if (readableMap == null) {
            return null;
        }
        HashMap<String, T> map = new HashMap<>();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            try {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                ReadableType type = readableMap.getType(strNextKey);
                if (type == ReadableType.String) {
                    map.put(strNextKey, cls.cast(readableMap.getString(strNextKey)));
                } else if (type == ReadableType.Boolean) {
                    map.put(strNextKey, cls.cast(Boolean.valueOf(readableMap.getBoolean(strNextKey))));
                } else if (type == ReadableType.Number) {
                    try {
                        try {
                            map.put(strNextKey, cls.cast(Double.valueOf(readableMap.getDouble(strNextKey))));
                        } catch (Throwable unused) {
                            Log.e("CleverTapReact", "Unhandled ReadableType.Number from ReadableMap");
                        }
                    } catch (Throwable unused2) {
                        map.put(strNextKey, cls.cast(Integer.valueOf(readableMap.getInt(strNextKey))));
                    }
                } else {
                    Log.e("CleverTapReact", "Unhandled event property ReadableType");
                }
            } catch (Throwable th) {
                Log.e("CleverTapReact", th.getLocalizedMessage());
            }
        }
        return map;
    }

    private CleverTapAPI getCleverTapAPI() {
        if (this.mCleverTap == null) {
            CleverTapAPI cleverTapAPIT = CleverTapAPI.T(this.context);
            if (cleverTapAPIT != null) {
                cleverTapAPIT.i1(this);
                cleverTapAPIT.n1(this);
                cleverTapAPIT.u1(this);
                cleverTapAPIT.g1(this);
                cleverTapAPIT.o1(this);
                cleverTapAPIT.m1(this);
                cleverTapAPIT.l1(this);
                cleverTapAPIT.h1(this);
                cleverTapAPIT.f1(this);
                cleverTapAPIT.p1("React-Native");
            }
            this.mCleverTap = cleverTapAPIT;
        }
        return this.mCleverTap;
    }

    private CTProductConfigController getCtProductConfigController() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return null;
        }
        return cleverTapAPI.H0();
    }

    private void getInboxMessages(Callback callback, InBoxMessages inBoxMessages) {
        String str;
        ArrayList<i> arrayList = new ArrayList<>();
        WritableArray writableArrayCreateArray = Arguments.createArray();
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            if (inBoxMessages == InBoxMessages.ALL) {
                arrayList = cleverTapAPI.I();
            } else if (inBoxMessages == InBoxMessages.UNREAD) {
                arrayList = cleverTapAPI.o0();
            }
            for (i iVar : arrayList) {
                if (iVar != null && iVar.c() != null) {
                    writableArrayCreateArray.pushString(iVar.c().toString());
                }
            }
            str = null;
        } else {
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, writableArrayCreateArray);
    }

    private WritableArray getWritableArrayFromList(List<com.clevertap.android.sdk.displayunits.c.a> list) {
        WritableArray writableArrayCreateArray = Arguments.createArray();
        if (list != null) {
            for (com.clevertap.android.sdk.displayunits.c.a aVar : list) {
                if (aVar != null && aVar.b() != null) {
                    writableArrayCreateArray.pushString(aVar.b().toString());
                }
            }
        }
        return writableArrayCreateArray;
    }

    private static JSONArray jsonArrayFromReadableArray(ReadableArray readableArray) throws JSONException {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < readableArray.size(); i++) {
            int i2 = b.a[readableArray.getType(i).ordinal()];
            if (i2 == 2) {
                jSONArray.put(readableArray.getBoolean(i));
            } else if (i2 == 3) {
                jSONArray.put(readableArray.getDouble(i));
            } else if (i2 == 4) {
                jSONArray.put(readableArray.getString(i));
            } else if (i2 == 5) {
                jSONArray.put(jsonObjectFromReadableMap(readableArray.getMap(i)));
            } else if (i2 == 6) {
                jSONArray.put(jsonArrayFromReadableArray(readableArray.getArray(i)));
            }
        }
        return jSONArray;
    }

    private static JSONObject jsonObjectFromReadableMap(ReadableMap readableMap) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
            switch (b.a[readableMap.getType(strNextKey).ordinal()]) {
                case 1:
                    jSONObject.put(strNextKey, JSONObject.NULL);
                    break;
                case 2:
                    jSONObject.put(strNextKey, readableMap.getBoolean(strNextKey));
                    break;
                case 3:
                    jSONObject.put(strNextKey, readableMap.getDouble(strNextKey));
                    break;
                case 4:
                    jSONObject.put(strNextKey, readableMap.getString(strNextKey));
                    break;
                case 5:
                    jSONObject.put(strNextKey, jsonObjectFromReadableMap(readableMap.getMap(strNextKey)));
                    break;
                case 6:
                    jSONObject.put(strNextKey, jsonArrayFromReadableArray(readableMap.getArray(strNextKey)));
                    break;
            }
        }
        return jSONObject;
    }

    private HashMap<String, Object> profileFromReadableMap(ReadableMap readableMap) {
        if (readableMap == null) {
            return null;
        }
        HashMap<String, Object> map = new HashMap<>();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            try {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                ReadableType type = readableMap.getType(strNextKey);
                if ("DOB".equals(strNextKey) && type == ReadableType.String) {
                    try {
                        map.put(strNextKey, new SimpleDateFormat("yyyy-MM-dd", Locale.ENGLISH).parse(readableMap.getString(strNextKey)));
                    } catch (Throwable th) {
                        Log.e("CleverTapReact", th.getLocalizedMessage());
                    }
                } else if (type == ReadableType.String) {
                    map.put(strNextKey, readableMap.getString(strNextKey));
                } else if (type == ReadableType.Boolean) {
                    map.put(strNextKey, Boolean.valueOf(readableMap.getBoolean(strNextKey)));
                } else if (type == ReadableType.Number) {
                    try {
                        try {
                            map.put(strNextKey, Double.valueOf(readableMap.getDouble(strNextKey)));
                        } catch (Throwable unused) {
                            map.put(strNextKey, Integer.valueOf(readableMap.getInt(strNextKey)));
                        }
                    } catch (Throwable unused2) {
                        Log.e("CleverTapReact", "Unhandled ReadableType.Number from ReadableMap");
                    }
                } else if (type == ReadableType.Array) {
                    try {
                        map.put(strNextKey, arrayListStringFromReadableArray(readableMap.getArray(strNextKey)));
                    } catch (Throwable unused3) {
                        Log.e("CleverTapReact", "Unhandled ReadableType.Array from ReadableMap");
                    }
                } else {
                    Log.e("CleverTapReact", "Unhandled profile property ReadableType");
                }
            } catch (Throwable th2) {
                Log.e("CleverTapReact", th2.getLocalizedMessage());
            }
        }
        return map;
    }

    private void sendEvent(String str, Object obj) {
        try {
            ((DeviceEventManagerModule.RCTDeviceEventEmitter) this.context.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, obj);
        } catch (Throwable th) {
            Log.e("CleverTapReact", th.getLocalizedMessage());
        }
    }

    public static void setInitialUri(Uri uri) {
        mlaunchURI = uri;
    }

    private com.clevertap.android.sdk.i styleConfigFromReadableMap(ReadableMap readableMap) {
        if (readableMap == null) {
            return new com.clevertap.android.sdk.i();
        }
        com.clevertap.android.sdk.i iVar = new com.clevertap.android.sdk.i();
        ReadableMapKeySetIterator readableMapKeySetIteratorKeySetIterator = readableMap.keySetIterator();
        while (readableMapKeySetIteratorKeySetIterator.hasNextKey()) {
            try {
                String strNextKey = readableMapKeySetIteratorKeySetIterator.nextKey();
                ReadableType type = readableMap.getType(strNextKey);
                if ("navBarTitle".equals(strNextKey) && type == ReadableType.String) {
                    iVar.r(readableMap.getString(strNextKey));
                }
                if ("navBarTitleColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.s(readableMap.getString(strNextKey));
                }
                if ("navBarColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.q(readableMap.getString(strNextKey));
                }
                if ("inboxBackgroundColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.p(readableMap.getString(strNextKey));
                }
                if ("backButtonColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.o(readableMap.getString(strNextKey));
                }
                if ("unselectedTabColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.A(readableMap.getString(strNextKey));
                }
                if ("selectedTabColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.v(readableMap.getString(strNextKey));
                }
                if ("selectedTabIndicatorColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.w(readableMap.getString(strNextKey));
                }
                if ("tabBackgroundColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.y(readableMap.getString(strNextKey));
                }
                if ("tabs".equals(strNextKey) && type == ReadableType.Array) {
                    try {
                        iVar.z(arrayListStringFromReadableArray(readableMap.getArray(strNextKey)));
                    } catch (Throwable unused) {
                        Log.e("CleverTapReact", "Unhandled ReadableType.Array from ReadableMap");
                    }
                }
                if ("noMessageText".equals(strNextKey) && type == ReadableType.String) {
                    iVar.t(readableMap.getString(strNextKey));
                }
                if ("noMessageTextColor".equals(strNextKey) && type == ReadableType.String) {
                    iVar.u(readableMap.getString(strNextKey));
                }
            } catch (Throwable th) {
                Log.e("CleverTapReact", th.getLocalizedMessage());
                return new com.clevertap.android.sdk.i();
            }
        }
        return iVar;
    }

    private static WritableMap utmDetailsToWritableMap(i0 i0Var) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        if (i0Var != null) {
            writableMapCreateMap.putString("campaign", i0Var.a());
            writableMapCreateMap.putString("source", i0Var.c());
            writableMapCreateMap.putString("medium", i0Var.b());
        }
        return writableMapCreateMap;
    }

    @ReactMethod
    public void activate() {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.f();
    }

    @Override // com.clevertap.android.sdk.z
    public boolean beforeShow(Map<String, Object> map) {
        return true;
    }

    @ReactMethod
    public void createNotification(ReadableMap readableMap) {
        if (getCleverTapAPI() == null) {
            return;
        }
        try {
            JSONObject jSONObjectJsonObjectFromReadableMap = jsonObjectFromReadableMap(readableMap);
            Bundle bundle = new Bundle();
            Iterator<String> itKeys = jSONObjectJsonObjectFromReadableMap.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                bundle.putString(next, jSONObjectJsonObjectFromReadableMap.optString(next));
            }
            CleverTapAPI.l(this.context, bundle);
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    @ReactMethod
    public void createNotificationChannel(String str, String str2, String str3, int i, boolean z) {
        if (getCleverTapAPI() == null || str == null || str2 == null || str3 == null) {
            return;
        }
        CleverTapAPI.p(this.context, str, str2, str3, i, z);
        Log.i("CleverTapReact", "Notification Channel " + str2 + " created");
    }

    @ReactMethod
    public void createNotificationChannelGroup(String str, String str2) {
        if (getCleverTapAPI() == null || str == null || str2 == null) {
            return;
        }
        CleverTapAPI.r(this.context, str, str2);
        Log.i("CleverTapReact", "Notification Channel Group " + str2 + " created");
    }

    @ReactMethod
    public void createNotificationChannelWithGroupId(String str, String str2, String str3, int i, String str4, boolean z) {
        if (getCleverTapAPI() == null || str == null || str2 == null || str3 == null || str4 == null) {
            return;
        }
        CleverTapAPI.n(this.context, str, str2, str3, i, str4, z);
        Log.i("CleverTapReact", "Notification Channel " + str2 + " with Group Id " + str4 + " created");
    }

    @ReactMethod
    public void createNotificationChannelWithGroupIdAndSound(String str, String str2, String str3, int i, String str4, boolean z, String str5) {
        if (getCleverTapAPI() == null || str == null || str2 == null || str3 == null || str4 == null || str5 == null) {
            return;
        }
        CleverTapAPI.o(this.context, str, str2, str3, i, str4, z, str5);
        Log.i("CleverTapReact", "Notification Channel " + str2 + " with Group Id " + str4 + " and sound file " + str5 + " created");
    }

    @ReactMethod
    public void createNotificationChannelWithSound(String str, String str2, String str3, int i, boolean z, String str4) {
        if (getCleverTapAPI() == null || str == null || str2 == null || str3 == null || str4 == null) {
            return;
        }
        CleverTapAPI.q(this.context, str, str2, str3, i, z, str4);
        Log.i("CleverTapReact", "Notification Channel " + str2 + " with sound file " + str4 + " created");
    }

    @ReactMethod
    public void deleteInboxMessageForId(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.u(str);
        } else {
            Log.e("CleverTapReact", ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage());
        }
    }

    @ReactMethod
    public void deleteNotificationChannel(String str) {
        if (getCleverTapAPI() == null || str == null) {
            return;
        }
        CleverTapAPI.v(this.context, str);
        Log.i("CleverTapReact", "Notification Channel Id " + str + " deleted");
    }

    @ReactMethod
    public void deleteNotificationChannelGroup(String str) {
        if (getCleverTapAPI() == null || str == null) {
            return;
        }
        CleverTapAPI.w(this.context, str);
        Log.i("CleverTapReact", "Notification Channel Group Id " + str + " deleted");
    }

    @ReactMethod
    public void disablePersonalization() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.y();
    }

    @ReactMethod
    public void discardInAppNotifications() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.z();
        }
    }

    @ReactMethod
    public void enableDeviceNetworkInfoReporting(boolean z) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.A(z);
    }

    @ReactMethod
    public void enablePersonalization() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.B();
    }

    @ReactMethod
    public void eventGetDetail(String str, Callback callback) {
        WritableMap writableMapEventDetailToWritableMap;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str2 = null;
        if (cleverTapAPI != null) {
            writableMapEventDetailToWritableMap = eventDetailToWritableMap(cleverTapAPI.W(str));
        } else {
            str2 = "CleverTap not initialized";
            writableMapEventDetailToWritableMap = null;
        }
        callbackWithErrorAndResult(callback, str2, writableMapEventDetailToWritableMap);
    }

    @ReactMethod
    public void eventGetFirstTime(String str, Callback callback) {
        int iY;
        String str2;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iY = cleverTapAPI.Y(str);
            str2 = null;
        } else {
            iY = -1;
            str2 = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str2, Integer.valueOf(iY));
    }

    @ReactMethod
    public void eventGetLastTime(String str, Callback callback) {
        int iE0;
        String str2;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iE0 = cleverTapAPI.e0(str);
            str2 = null;
        } else {
            iE0 = -1;
            str2 = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str2, Integer.valueOf(iE0));
    }

    @ReactMethod
    public void eventGetOccurrences(String str, Callback callback) {
        int iQ;
        String str2;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iQ = cleverTapAPI.Q(str);
            str2 = null;
        } else {
            iQ = -1;
            str2 = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str2, Integer.valueOf(iQ));
    }

    @Override // com.clevertap.android.sdk.g
    public void featureFlagsUpdated() {
        sendEvent(CLEVERTAP_FEATURE_FLAGS_DID_UPDATE, Arguments.createMap());
    }

    @ReactMethod
    public void fetch() {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.j();
    }

    @ReactMethod
    public void fetchAndActivate() {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.l();
    }

    @ReactMethod
    public void fetchWithMinimumFetchIntervalInSeconds(int i) {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.k(i);
    }

    @ReactMethod
    public void getAllDisplayUnits(Callback callback) {
        String errorMessage;
        WritableArray writableArrayCreateArray = Arguments.createArray();
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            writableArrayCreateArray = getWritableArrayFromList(cleverTapAPI.H());
            errorMessage = null;
        } else {
            errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
        }
        callbackWithErrorAndResult(callback, errorMessage, writableArrayCreateArray);
    }

    @ReactMethod
    public void getAllInboxMessages(Callback callback) {
        getInboxMessages(callback, InBoxMessages.ALL);
    }

    @ReactMethod
    public void getBoolean(String str, Callback callback) {
        String errorMessage;
        Boolean boolO;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str2 = null;
        if (cleverTapAPI != null) {
            CTProductConfigController cTProductConfigControllerH0 = cleverTapAPI.H0();
            if (cTProductConfigControllerH0 != null) {
                boolO = cTProductConfigControllerH0.o(str);
            } else {
                errorMessage = ErrorMessages.PRODUCTCONFIG_NOT_INITIALIZED.getErrorMessage();
            }
            callbackWithErrorAndResult(callback, str2, boolO);
        }
        errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
        str2 = errorMessage;
        boolO = null;
        callbackWithErrorAndResult(callback, str2, boolO);
    }

    @ReactMethod
    public void getCleverTapID(Callback callback) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.M(new a(callback));
        } else {
            callbackWithErrorAndResult(callback, ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage(), null);
        }
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put(CLEVERTAP_PROFILE_DID_INITIALIZE, CLEVERTAP_PROFILE_DID_INITIALIZE);
        map.put(CLEVERTAP_PROFILE_SYNC, CLEVERTAP_PROFILE_SYNC);
        map.put(CLEVERTAP_IN_APP_NOTIFICATION_DISMISSED, CLEVERTAP_IN_APP_NOTIFICATION_DISMISSED);
        map.put(FCM, FCM);
        map.put(XPS, XPS);
        map.put(BPS, BPS);
        map.put(HPS, HPS);
        map.put(CLEVERTAP_INBOX_DID_INITIALIZE, CLEVERTAP_INBOX_DID_INITIALIZE);
        map.put(CLEVERTAP_INBOX_MESSAGES_DID_UPDATE, CLEVERTAP_INBOX_MESSAGES_DID_UPDATE);
        map.put(CLEVERTAP_ON_INBOX_BUTTON_CLICK, CLEVERTAP_ON_INBOX_BUTTON_CLICK);
        map.put(CLEVERTAP_ON_DISPLAY_UNITS_LOADED, CLEVERTAP_ON_DISPLAY_UNITS_LOADED);
        map.put(CLEVERTAP_ON_INAPP_BUTTON_CLICK, CLEVERTAP_ON_INAPP_BUTTON_CLICK);
        map.put(CLEVERTAP_FEATURE_FLAGS_DID_UPDATE, CLEVERTAP_FEATURE_FLAGS_DID_UPDATE);
        map.put(CLEVERTAP_PRODUCT_CONFIG_DID_INITIALIZE, CLEVERTAP_PRODUCT_CONFIG_DID_INITIALIZE);
        map.put(CLEVERTAP_PRODUCT_CONFIG_DID_FETCH, CLEVERTAP_PRODUCT_CONFIG_DID_FETCH);
        map.put(CLEVERTAP_PRODUCT_CONFIG_DID_ACTIVATE, CLEVERTAP_PRODUCT_CONFIG_DID_ACTIVATE);
        map.put(CLEVERTAP_PUSH_NOTIFICATION_CLICKED, CLEVERTAP_PUSH_NOTIFICATION_CLICKED);
        return map;
    }

    @ReactMethod
    public void getDisplayUnitForId(String str, Callback callback) {
        String string;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String errorMessage = null;
        if (cleverTapAPI != null) {
            com.clevertap.android.sdk.displayunits.c.a aVarX = cleverTapAPI.X(str);
            string = (aVarX == null || aVarX.b() == null) ? null : aVarX.b().toString();
        } else {
            errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
            string = null;
        }
        callbackWithErrorAndResult(callback, errorMessage, string);
    }

    @ReactMethod
    public void getDouble(String str, Callback callback) {
        String errorMessage;
        Double dP;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str2 = null;
        if (cleverTapAPI != null) {
            CTProductConfigController cTProductConfigControllerH0 = cleverTapAPI.H0();
            if (cTProductConfigControllerH0 != null) {
                dP = cTProductConfigControllerH0.p(str);
            } else {
                errorMessage = ErrorMessages.PRODUCTCONFIG_NOT_INITIALIZED.getErrorMessage();
            }
            callbackWithErrorAndResult(callback, str2, dP);
        }
        errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
        str2 = errorMessage;
        dP = null;
        callbackWithErrorAndResult(callback, str2, dP);
    }

    @ReactMethod
    public void getEventHistory(Callback callback) {
        WritableMap writableMapEventHistoryToWritableMap;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str = null;
        if (cleverTapAPI != null) {
            writableMapEventHistoryToWritableMap = eventHistoryToWritableMap(cleverTapAPI.a0());
        } else {
            str = "CleverTap not initialized";
            writableMapEventHistoryToWritableMap = null;
        }
        callbackWithErrorAndResult(callback, str, writableMapEventHistoryToWritableMap);
    }

    @ReactMethod
    public void getFeatureFlag(String str, Boolean bool, Callback callback) {
        String errorMessage;
        Boolean boolF;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str2 = null;
        if (cleverTapAPI != null) {
            com.clevertap.android.sdk.k0.a aVarC = cleverTapAPI.C();
            if (aVarC != null) {
                boolF = aVarC.f(str, bool.booleanValue());
            } else {
                errorMessage = ErrorMessages.FF_NOT_INITIALIZED.getErrorMessage();
            }
            callbackWithErrorAndResult(callback, str2, boolF);
        }
        errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
        str2 = errorMessage;
        boolF = null;
        callbackWithErrorAndResult(callback, str2, boolF);
    }

    @ReactMethod
    public void getInboxMessageCount(Callback callback) {
        int iB0;
        String str;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iB0 = cleverTapAPI.b0();
            str = null;
        } else {
            iB0 = -1;
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, Integer.valueOf(iB0));
    }

    @ReactMethod
    public void getInboxMessageForId(String str, Callback callback) {
        String string;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String errorMessage = null;
        if (cleverTapAPI != null) {
            i iVarC0 = cleverTapAPI.c0(str);
            string = (iVarC0 == null || iVarC0.c() == null) ? null : iVarC0.c().toString();
        } else {
            errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
            string = null;
        }
        callbackWithErrorAndResult(callback, errorMessage, string);
    }

    @ReactMethod
    public void getInboxMessageUnreadCount(Callback callback) {
        int iD0;
        String str;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iD0 = cleverTapAPI.d0();
            str = null;
        } else {
            iD0 = -1;
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, Integer.valueOf(iD0));
    }

    @ReactMethod
    public void getInitialUrl(Callback callback) {
        String string;
        Uri uri = mlaunchURI;
        String str = null;
        if (uri == null) {
            str = "CleverTap InitialUrl is null";
            string = null;
        } else {
            string = uri.toString();
        }
        callbackWithErrorAndResult(callback, str, string);
    }

    @ReactMethod
    public void getLastFetchTimeStampInMillis(Callback callback) {
        String errorMessage;
        String strValueOf;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str = null;
        if (cleverTapAPI != null) {
            CTProductConfigController cTProductConfigControllerH0 = cleverTapAPI.H0();
            if (cTProductConfigControllerH0 != null) {
                strValueOf = String.valueOf(cTProductConfigControllerH0.q());
            } else {
                errorMessage = ErrorMessages.PRODUCTCONFIG_NOT_INITIALIZED.getErrorMessage();
            }
            callbackWithErrorAndResult(callback, str, strValueOf);
        }
        errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
        str = errorMessage;
        strValueOf = null;
        callbackWithErrorAndResult(callback, str, strValueOf);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "CleverTapReact";
    }

    @ReactMethod
    public void getString(String str, Callback callback) {
        String errorMessage;
        String strU;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str2 = null;
        if (cleverTapAPI != null) {
            CTProductConfigController cTProductConfigControllerH0 = cleverTapAPI.H0();
            if (cTProductConfigControllerH0 != null) {
                strU = cTProductConfigControllerH0.u(str);
            } else {
                errorMessage = ErrorMessages.PRODUCTCONFIG_NOT_INITIALIZED.getErrorMessage();
            }
            callbackWithErrorAndResult(callback, str2, strU);
        }
        errorMessage = ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage();
        str2 = errorMessage;
        strU = null;
        callbackWithErrorAndResult(callback, str2, strU);
    }

    @ReactMethod
    public void getUnreadInboxMessages(Callback callback) {
        getInboxMessages(callback, InBoxMessages.UNREAD);
    }

    @Override // com.clevertap.android.sdk.h
    public void inboxDidInitialize() {
        sendEvent(CLEVERTAP_INBOX_DID_INITIALIZE, Arguments.createMap());
    }

    @Override // com.clevertap.android.sdk.h
    public void inboxMessagesDidUpdate() {
        sendEvent(CLEVERTAP_INBOX_MESSAGES_DID_UPDATE, Arguments.createMap());
    }

    @ReactMethod
    public void initializeInbox() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.r0();
            Log.e("CleverTapReact", "initializeInbox Called");
        }
    }

    @ReactMethod
    public void markReadInboxMessageForId(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.y0(str);
        } else {
            Log.e("CleverTapReact", ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage());
        }
    }

    @Override // com.clevertap.android.sdk.product_config.c
    public void onActivated() {
        sendEvent(CLEVERTAP_PRODUCT_CONFIG_DID_ACTIVATE, Arguments.createMap());
    }

    @Override // com.clevertap.android.sdk.z
    public void onDismissed(Map<String, Object> map, Map<String, Object> map2) {
        WritableMap writableMapA = com.clevertap.react.b.a(map);
        WritableMap writableMapA2 = com.clevertap.react.b.a(map2);
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putMap("extras", writableMapA);
        writableMapCreateMap.putMap("actionExtras", writableMapA2);
        sendEvent(CLEVERTAP_IN_APP_NOTIFICATION_DISMISSED, writableMapCreateMap);
    }

    @Override // com.clevertap.android.sdk.displayunits.b
    public void onDisplayUnitsLoaded(ArrayList<com.clevertap.android.sdk.displayunits.c.a> arrayList) {
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putArray("displayUnits", getWritableArrayFromList(arrayList));
        sendEvent(CLEVERTAP_ON_DISPLAY_UNITS_LOADED, writableMapCreateMap);
    }

    @Override // com.clevertap.android.sdk.product_config.c
    public void onFetched() {
        sendEvent(CLEVERTAP_PRODUCT_CONFIG_DID_FETCH, Arguments.createMap());
    }

    @Override // com.clevertap.android.sdk.y
    public void onInAppButtonClick(HashMap<String, String> map) {
        sendEvent(CLEVERTAP_ON_INAPP_BUTTON_CLICK, com.clevertap.react.b.a(map));
    }

    @Override // com.clevertap.android.sdk.a0
    public void onInboxButtonClick(HashMap<String, String> map) {
        sendEvent(CLEVERTAP_ON_INBOX_BUTTON_CLICK, com.clevertap.react.b.a(map));
    }

    @Override // com.clevertap.android.sdk.product_config.c
    public void onInit() {
        sendEvent(CLEVERTAP_PRODUCT_CONFIG_DID_INITIALIZE, Arguments.createMap());
    }

    @Override // com.clevertap.android.sdk.pushnotification.a
    public void onNotificationClickedPayloadReceived(HashMap<String, Object> map) {
        sendEvent(CLEVERTAP_PUSH_NOTIFICATION_CLICKED, com.clevertap.react.b.a(map));
    }

    @ReactMethod
    public void onUserLogin(ReadableMap readableMap) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.E0(profileFromReadableMap(readableMap));
    }

    @ReactMethod
    public void profileAddMultiValue(String str, String str2) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.h(str2, str);
    }

    @ReactMethod
    public void profileAddMultiValues(ReadableArray readableArray, String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.i(str, arrayListStringFromReadableArray(readableArray));
    }

    @Override // com.clevertap.android.sdk.h0
    public void profileDataUpdated(JSONObject jSONObject) {
        if (jSONObject == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String string = itKeys.next().toString();
            try {
                try {
                    JSONArray jSONArray = jSONObject.getJSONArray(string);
                    WritableArray writableArrayCreateArray = Arguments.createArray();
                    for (int i = 0; i < jSONArray.length(); i++) {
                        writableArrayCreateArray.pushString(jSONArray.getJSONObject(i).toString());
                    }
                    writableMapCreateMap.putArray(string, writableArrayCreateArray);
                } catch (Throwable th) {
                    Log.e("CleverTapReact", th.getLocalizedMessage());
                }
            } catch (Throwable unused) {
                writableMapCreateMap.putString(string, jSONObject.get(string).toString());
            }
        }
        WritableMap writableMapCreateMap2 = Arguments.createMap();
        writableMapCreateMap2.putMap("updates", writableMapCreateMap);
        sendEvent(CLEVERTAP_PROFILE_SYNC, writableMapCreateMap2);
    }

    @ReactMethod
    public void profileDecrementValueForKey(Double d, String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.s(str, d);
        }
    }

    @Override // com.clevertap.android.sdk.h0
    public void profileDidInitialize(String str) {
        if (str == null) {
            return;
        }
        WritableMap writableMapCreateMap = Arguments.createMap();
        writableMapCreateMap.putString("CleverTapID", str);
        sendEvent(CLEVERTAP_PROFILE_DID_INITIALIZE, writableMapCreateMap);
    }

    @ReactMethod
    public void profileGetCleverTapAttributionIdentifier(Callback callback) {
        String strK;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str = null;
        if (cleverTapAPI != null) {
            strK = cleverTapAPI.K();
        } else {
            str = "CleverTap not initialized";
            strK = null;
        }
        callbackWithErrorAndResult(callback, str, strK);
    }

    @ReactMethod
    public void profileGetCleverTapID(Callback callback) {
        String strL;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str = null;
        if (cleverTapAPI != null) {
            strL = cleverTapAPI.L();
        } else {
            str = "CleverTap not initialized";
            strL = null;
        }
        callbackWithErrorAndResult(callback, str, strL);
    }

    @ReactMethod
    public void profileGetProperty(String str, Callback callback) {
        Object objI0;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str2 = null;
        if (cleverTapAPI != null) {
            objI0 = cleverTapAPI.i0(str);
            if (objI0 instanceof JSONArray) {
                JSONArray jSONArray = (JSONArray) objI0;
                WritableArray writableArrayCreateArray = Arguments.createArray();
                for (int i = 0; i < jSONArray.length(); i++) {
                    try {
                        writableArrayCreateArray.pushString(jSONArray.get(i).toString());
                    } catch (JSONException unused) {
                    }
                }
                objI0 = writableArrayCreateArray;
            }
        } else {
            str2 = "CleverTap not initialized";
            objI0 = null;
        }
        callbackWithErrorAndResult(callback, str2, objI0);
    }

    @ReactMethod
    public void profileIncrementValueForKey(Double d, String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.q0(str, d);
        }
    }

    @ReactMethod
    public void profileRemoveMultiValue(String str, String str2) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.Y0(str2, str);
    }

    @ReactMethod
    public void profileRemoveMultiValues(ReadableArray readableArray, String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.Z0(str, arrayListStringFromReadableArray(readableArray));
    }

    @ReactMethod
    public void profileRemoveValueForKey(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.a1(str);
    }

    @ReactMethod
    public void profileSet(ReadableMap readableMap) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.V0(profileFromReadableMap(readableMap));
    }

    @ReactMethod
    public void profileSetMultiValues(ReadableArray readableArray, String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.r1(str, arrayListStringFromReadableArray(readableArray));
    }

    @ReactMethod
    public void pushDisplayUnitClickedEventForID(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.K0(str);
        } else {
            Log.e("CleverTapReact", ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage());
        }
    }

    @ReactMethod
    public void pushDisplayUnitViewedEventForID(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.L0(str);
        } else {
            Log.e("CleverTapReact", ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage());
        }
    }

    @ReactMethod
    public void pushInboxNotificationClickedEventForId(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.Q0(str);
        } else {
            Log.e("CleverTapReact", ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage());
        }
    }

    @ReactMethod
    public void pushInboxNotificationViewedEventForId(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.R0(str);
        } else {
            Log.e("CleverTapReact", ErrorMessages.CLEVERTAP_NOT_INITIALIZED.getErrorMessage());
        }
    }

    @ReactMethod
    public void pushInstallReferrer(String str, String str2, String str3) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.S0(str, str2, str3);
    }

    @ReactMethod
    public void recordChargedEvent(ReadableMap readableMap, ReadableArray readableArray) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null || readableMap == null) {
            return;
        }
        HashMap<String, Object> mapEventPropsFromReadableMap = eventPropsFromReadableMap(readableMap, Object.class);
        ArrayList<HashMap<String, Object>> arrayList = new ArrayList<>();
        if (readableArray != null) {
            for (int i = 0; i < readableArray.size(); i++) {
                try {
                    arrayList.add(eventPropsFromReadableMap(readableArray.getMap(i), Object.class));
                } catch (Throwable th) {
                    Log.e("CleverTapReact", th.getLocalizedMessage());
                }
            }
        }
        try {
            cleverTapAPI.J0(mapEventPropsFromReadableMap, arrayList);
        } catch (Throwable th2) {
            Log.e("CleverTapReact", th2.getLocalizedMessage());
        }
    }

    @ReactMethod
    public void recordEvent(String str, ReadableMap readableMap) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        HashMap mapEventPropsFromReadableMap = eventPropsFromReadableMap(readableMap, Object.class);
        if (mapEventPropsFromReadableMap == null) {
            cleverTapAPI.M0(str);
        } else {
            cleverTapAPI.N0(str, mapEventPropsFromReadableMap);
        }
    }

    @ReactMethod
    public void recordScreenView(String str) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        try {
            cleverTapAPI.X0(str);
        } catch (NullPointerException e2) {
            Log.e("CleverTapReact", "Something went wrong in native SDK!");
            e2.printStackTrace();
        }
    }

    @ReactMethod
    public void registerForPush() {
        Log.i("CleverTapReact", "CleverTap.registerForPush is a no-op in Android");
    }

    @ReactMethod
    public void reset() {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.D();
    }

    @ReactMethod
    public void resumeInAppNotifications() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.c1();
        }
    }

    @ReactMethod
    public void sessionGetPreviousVisitTime(Callback callback) {
        int iH0;
        String str;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iH0 = cleverTapAPI.h0();
            str = null;
        } else {
            iH0 = -1;
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, Integer.valueOf(iH0));
    }

    @ReactMethod
    public void sessionGetScreenCount(Callback callback) {
        int iJ0;
        String str;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iJ0 = cleverTapAPI.j0();
            str = null;
        } else {
            iJ0 = -1;
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, Integer.valueOf(iJ0));
    }

    @ReactMethod
    public void sessionGetTimeElapsed(Callback callback) {
        int iL0;
        String str;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iL0 = cleverTapAPI.l0();
            str = null;
        } else {
            iL0 = -1;
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, Integer.valueOf(iL0));
    }

    @ReactMethod
    public void sessionGetTotalVisits(Callback callback) {
        int iM0;
        String str;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            iM0 = cleverTapAPI.m0();
            str = null;
        } else {
            iM0 = -1;
            str = "CleverTap not initialized";
        }
        callbackWithErrorAndResult(callback, str, Integer.valueOf(iM0));
    }

    @ReactMethod
    public void sessionGetUTMDetails(Callback callback) {
        WritableMap writableMapUtmDetailsToWritableMap;
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        String str = null;
        if (cleverTapAPI != null) {
            writableMapUtmDetailsToWritableMap = utmDetailsToWritableMap(cleverTapAPI.n0());
        } else {
            str = "CleverTap not initialized";
            writableMapUtmDetailsToWritableMap = null;
        }
        callbackWithErrorAndResult(callback, str, writableMapUtmDetailsToWritableMap);
    }

    @ReactMethod
    public void setDebugLevel(int i) {
        CleverTapAPI.k1(i);
    }

    @ReactMethod
    public void setDefaultsMap(ReadableMap readableMap) {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.H(eventPropsFromReadableMap(readableMap, Object.class));
    }

    @ReactMethod
    public void setLocation(double d, double d3) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        Location location = new Location("CleverTapReact");
        location.setLatitude(d);
        location.setLongitude(d3);
        cleverTapAPI.q1(location);
    }

    @ReactMethod
    public void setMinimumFetchIntervalInSeconds(int i) {
        CTProductConfigController ctProductConfigController = getCtProductConfigController();
        if (ctProductConfigController == null) {
            return;
        }
        ctProductConfigController.J(i);
    }

    @ReactMethod
    public void setOffline(boolean z) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.s1(z);
    }

    @ReactMethod
    public void setOptOut(boolean z) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null) {
            return;
        }
        cleverTapAPI.t1(z);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @ReactMethod
    public void setPushTokenAsString(String str, String str2) {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI == null || str == null || str2 == null) {
            return;
        }
        byte b2 = -1;
        switch (str2.hashCode()) {
            case 65989:
                if (str2.equals(BPS)) {
                    b2 = 2;
                }
                break;
            case 69424:
                if (str2.equals(FCM)) {
                    b2 = 0;
                }
                break;
            case 71755:
                if (str2.equals(HPS)) {
                    b2 = 3;
                }
                break;
            case 87131:
                if (str2.equals(XPS)) {
                    b2 = 1;
                }
                break;
        }
        if (b2 == 0) {
            cleverTapAPI.O0(str, true);
            return;
        }
        if (b2 == 1) {
            cleverTapAPI.W0(str, true);
            return;
        }
        if (b2 == 2) {
            cleverTapAPI.I0(str, true);
            return;
        }
        if (b2 == 3) {
            cleverTapAPI.P0(str, true);
            return;
        }
        Log.e("CleverTapReact", "Unknown push token type " + str2);
    }

    @ReactMethod
    public void showInbox(ReadableMap readableMap) {
        com.clevertap.android.sdk.i iVarStyleConfigFromReadableMap = styleConfigFromReadableMap(readableMap);
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.v1(iVarStyleConfigFromReadableMap);
        }
    }

    @ReactMethod
    public void suspendInAppNotifications() {
        CleverTapAPI cleverTapAPI = getCleverTapAPI();
        if (cleverTapAPI != null) {
            cleverTapAPI.w1();
        }
    }
}
