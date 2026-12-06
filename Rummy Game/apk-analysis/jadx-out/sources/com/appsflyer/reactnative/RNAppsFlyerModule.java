package com.appsflyer.reactnative;

import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import com.appsflyer.AFInAppEventType;
import com.appsflyer.AppsFlyerConversionListener;
import com.appsflyer.AppsFlyerInAppPurchaseValidatorListener;
import com.appsflyer.AppsFlyerLib;
import com.appsflyer.AppsFlyerProperties;
import com.appsflyer.CreateOneLinkHttpTask;
import com.appsflyer.attribution.AppsFlyerRequestListener;
import com.appsflyer.deeplink.DeepLinkListener;
import com.appsflyer.deeplink.DeepLinkResult;
import com.appsflyer.share.CrossPromotionHelper;
import com.appsflyer.share.LinkGenerator;
import com.appsflyer.share.ShareInviteHelper;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.facebook.react.bridge.ReadableArray;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.modules.core.DeviceEventManagerModule;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.net.URI;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public class RNAppsFlyerModule extends ReactContextBaseJavaModule {
    private Application application;
    private ReactApplicationContext reactContext;

    public RNAppsFlyerModule(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.reactContext = reactApplicationContext;
        this.application = (Application) reactApplicationContext.getApplicationContext();
    }

    private String callSdkInternal(ReadableMap readableMap) {
        AppsFlyerLib appsFlyerLib = AppsFlyerLib.getInstance();
        JSONObject jSONObject = RNUtil.readableMapToJson(readableMap);
        String strOptString = jSONObject.optString("devKey", "");
        if (strOptString.trim().equals("")) {
            return "No 'devKey' found or its empty";
        }
        boolean zOptBoolean = jSONObject.optBoolean("isDebug", false);
        appsFlyerLib.setDebugLog(zOptBoolean);
        boolean zOptBoolean2 = jSONObject.optBoolean("onInstallConversionDataListener", true);
        if (zOptBoolean) {
            Log.d("AppsFlyer", "Starting SDK");
        }
        boolean zOptBoolean3 = jSONObject.optBoolean("onDeepLinkListener", false);
        appsFlyerLib.init(strOptString, zOptBoolean2 ? registerConversionListener() : null, this.application.getApplicationContext());
        if (zOptBoolean3) {
            appsFlyerLib.subscribeForDeepLink(registerDeepLinkListener());
        }
        Activity currentActivity = getCurrentActivity();
        if (currentActivity != null) {
            appsFlyerLib.start(currentActivity, strOptString);
        } else {
            appsFlyerLib.logEvent(this.application, null, null);
            appsFlyerLib.start(this.application, strOptString);
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleError(String str, String str2) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("status", "failure");
            jSONObject.put("type", str);
            jSONObject.put(Labels.Device.DATA, str2);
            sendEvent(this.reactContext, "onInstallConversionDataLoaded", jSONObject.toString());
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private void handleErrorMessage(String str, Callback callback) {
        Log.d("AppsFlyer", str);
        if (callback != null) {
            callback.invoke(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void handleSuccess(String str, Map<String, Object> map, Map<String, String> map2) {
        JSONObject jSONObject = new JSONObject();
        try {
            if (map == null) {
                map = map2;
            }
            JSONObject jSONObject2 = new JSONObject(map);
            jSONObject.put("status", "success");
            jSONObject.put("type", str);
            jSONObject.put(Labels.Device.DATA, jSONObject2);
            if (str.equals("onInstallConversionDataLoaded")) {
                sendEvent(this.reactContext, "onInstallConversionDataLoaded", jSONObject.toString());
            } else if (str.equals("onAppOpenAttribution")) {
                sendEvent(this.reactContext, "onAppOpenAttribution", jSONObject.toString());
            }
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
    }

    private AppsFlyerConversionListener registerConversionListener() {
        return new AppsFlyerConversionListener() { // from class: com.appsflyer.reactnative.RNAppsFlyerModule.2
            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onAppOpenAttribution(Map<String, String> map) {
                RNAppsFlyerModule.this.handleSuccess("onAppOpenAttribution", null, map);
            }

            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onAttributionFailure(String str) {
                RNAppsFlyerModule.this.handleError("onAttributionFailure", str);
            }

            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onConversionDataFail(String str) {
                RNAppsFlyerModule.this.handleError("onInstallConversionFailure", str);
            }

            @Override // com.appsflyer.AppsFlyerConversionListener
            public void onConversionDataSuccess(Map<String, Object> map) {
                RNAppsFlyerModule.this.handleSuccess("onInstallConversionDataLoaded", map, null);
            }
        };
    }

    private DeepLinkListener registerDeepLinkListener() {
        return new DeepLinkListener() { // from class: com.appsflyer.reactnative.RNAppsFlyerModule.1
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r2v0, types: [org.json.JSONObject] */
            /* JADX WARN: Type inference failed for: r2v1 */
            /* JADX WARN: Type inference failed for: r2v2, types: [org.json.JSONObject] */
            /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Object, java.lang.String] */
            /* JADX WARN: Type inference failed for: r2v4 */
            /* JADX WARN: Type inference failed for: r2v5 */
            /* JADX WARN: Type inference failed for: r2v6 */
            /* JADX WARN: Type inference failed for: r2v7 */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:15:0x0068 -> B:21:0x006b). Please report as a decompilation issue!!! */
            @Override // com.appsflyer.deeplink.DeepLinkListener
            public void onDeepLinking(DeepLinkResult deepLinkResult) {
                ?? r2;
                ?? jSONObject = new JSONObject();
                DeepLinkResult.Error error = deepLinkResult.getError();
                try {
                    jSONObject.put("deepLinkStatus", deepLinkResult.getStatus());
                    jSONObject.put("status", "success");
                    jSONObject.put("type", "onDeepLinking");
                    if (error != null && deepLinkResult.getStatus() == DeepLinkResult.Status.ERROR) {
                        jSONObject.put("status", "failure");
                        jSONObject.put(Labels.Device.DATA, error.toString());
                        jSONObject.put("isDeferred", false);
                        r2 = jSONObject;
                    } else if (deepLinkResult.getStatus() == DeepLinkResult.Status.FOUND) {
                        jSONObject.put(Labels.Device.DATA, deepLinkResult.getDeepLink().getClickEvent());
                        jSONObject.put("isDeferred", deepLinkResult.getDeepLink().isDeferred());
                        r2 = jSONObject;
                    } else {
                        jSONObject.put(Labels.Device.DATA, "deep link not found");
                        jSONObject.put("isDeferred", false);
                        r2 = jSONObject;
                    }
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    r2 = jSONObject;
                }
                try {
                    RNAppsFlyerModule rNAppsFlyerModule = RNAppsFlyerModule.this;
                    ReactApplicationContext reactApplicationContext = RNAppsFlyerModule.this.reactContext;
                    jSONObject = r2.toString();
                    rNAppsFlyerModule.sendEvent(reactApplicationContext, "onDeepLinking", jSONObject);
                } catch (Exception e3) {
                    e3.printStackTrace();
                }
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sendEvent(ReactContext reactContext, String str, Object obj) {
        ((DeviceEventManagerModule.RCTDeviceEventEmitter) reactContext.getJSModule(DeviceEventManagerModule.RCTDeviceEventEmitter.class)).emit(str, obj);
    }

    @ReactMethod
    public void addListener(String str) {
    }

    @ReactMethod
    public void addPushNotificationDeepLinkPath(ReadableArray readableArray, Callback callback, Callback callback2) {
        if (readableArray.size() <= 0) {
            callback2.invoke("No arguments found or list is corrupted");
            return;
        }
        List<Object> list = RNUtil.toList(readableArray);
        try {
            AppsFlyerLib.getInstance().addPushNotificationDeepLinkPath((String[]) list.toArray(new String[list.size()]));
            callback.invoke("Success");
        } catch (Exception e2) {
            e2.printStackTrace();
            callback2.invoke(e2);
        }
    }

    @ReactMethod
    public void anonymizeUser(boolean z, Callback callback) {
        AppsFlyerLib.getInstance().anonymizeUser(z);
        callback.invoke("Success");
    }

    /* JADX WARN: Multi-variable type inference failed */
    @ReactMethod
    public void appendParametersToDeepLinkingURL(String str, ReadableMap readableMap) {
        AppsFlyerLib.getInstance().appendParametersToDeepLinkingURL(str, RNUtil.toMap(readableMap));
    }

    @ReactMethod
    public void disableAdvertisingIdentifier(Boolean bool) {
        AppsFlyerLib.getInstance().setDisableAdvertisingIdentifiers(bool.booleanValue());
    }

    @ReactMethod
    public void generateInviteLink(ReadableMap readableMap, final Callback callback, final Callback callback2) {
        LinkGenerator linkGeneratorGenerateInviteUrl = ShareInviteHelper.generateInviteUrl(getReactApplicationContext());
        try {
            JSONObject jSONObject = RNUtil.readableMapToJson(readableMap);
            String strOptString = jSONObject.optString(AppsFlyerProperties.CHANNEL, "");
            String strOptString2 = jSONObject.optString("campaign", "");
            String strOptString3 = jSONObject.optString("referrerName", "");
            String strOptString4 = jSONObject.optString("referreImageURL", "");
            String strOptString5 = jSONObject.optString("customerID", "");
            String strOptString6 = jSONObject.optString("baseDeepLink", "");
            String strOptString7 = jSONObject.optString("brandDomain", "");
            if (strOptString != null && strOptString != "") {
                linkGeneratorGenerateInviteUrl.setChannel(strOptString);
            }
            if (strOptString2 != null && strOptString2 != "") {
                linkGeneratorGenerateInviteUrl.setCampaign(strOptString2);
            }
            if (strOptString3 != null && strOptString3 != "") {
                linkGeneratorGenerateInviteUrl.setReferrerName(strOptString3);
            }
            if (strOptString4 != null && strOptString4 != "") {
                linkGeneratorGenerateInviteUrl.setReferrerImageURL(strOptString4);
            }
            if (strOptString5 != null && strOptString5 != "") {
                linkGeneratorGenerateInviteUrl.setReferrerCustomerId(strOptString5);
            }
            if (strOptString6 != null && strOptString6 != "") {
                linkGeneratorGenerateInviteUrl.setBaseDeeplink(strOptString6);
            }
            if (strOptString7 != null && strOptString7 != "") {
                linkGeneratorGenerateInviteUrl.setBrandDomain(strOptString7);
            }
            if (jSONObject.length() > 1 && !jSONObject.get("userParams").equals("")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("userParams");
                Iterator<String> itKeys = jSONObject2.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    linkGeneratorGenerateInviteUrl.addParameter(next, jSONObject2.get(next).toString());
                }
            }
        } catch (JSONException unused) {
        }
        linkGeneratorGenerateInviteUrl.generateLink(getReactApplicationContext(), new CreateOneLinkHttpTask.ResponseListener() { // from class: com.appsflyer.reactnative.RNAppsFlyerModule.5
            @Override // com.appsflyer.CreateOneLinkHttpTask.ResponseListener
            public void onResponse(String str) {
                callback.invoke(str);
            }

            @Override // com.appsflyer.CreateOneLinkHttpTask.ResponseListener
            public void onResponseError(String str) {
                callback2.invoke(str);
            }
        });
    }

    @ReactMethod
    public void getAppsFlyerUID(Callback callback) {
        callback.invoke(null, AppsFlyerLib.getInstance().getAppsFlyerUID(getReactApplicationContext()));
    }

    @Override // com.facebook.react.bridge.BaseJavaModule
    public Map<String, Object> getConstants() {
        HashMap map = new HashMap();
        map.put("ACHIEVEMENT_UNLOCKED", AFInAppEventType.ACHIEVEMENT_UNLOCKED);
        map.put("ADD_PAYMENT_INFO", AFInAppEventType.ADD_PAYMENT_INFO);
        map.put("ADD_TO_CART", AFInAppEventType.ADD_TO_CART);
        map.put("ADD_TO_WISH_LIST", AFInAppEventType.ADD_TO_WISH_LIST);
        map.put("COMPLETE_REGISTRATION", AFInAppEventType.COMPLETE_REGISTRATION);
        map.put("CONTENT_VIEW", AFInAppEventType.CONTENT_VIEW);
        map.put("INITIATED_CHECKOUT", AFInAppEventType.INITIATED_CHECKOUT);
        map.put("INVITE", AFInAppEventType.INVITE);
        map.put("LEVEL_ACHIEVED", AFInAppEventType.LEVEL_ACHIEVED);
        map.put("LOCATION_CHANGED", AFInAppEventType.LOCATION_CHANGED);
        map.put("LOCATION_COORDINATES", AFInAppEventType.LOCATION_COORDINATES);
        map.put("LOGIN", AFInAppEventType.LOGIN);
        map.put("OPENED_FROM_PUSH_NOTIFICATION", AFInAppEventType.OPENED_FROM_PUSH_NOTIFICATION);
        map.put("ORDER_ID", "af_order_id");
        map.put("PURCHASE", AFInAppEventType.PURCHASE);
        map.put("RATE", AFInAppEventType.RATE);
        map.put("RE_ENGAGE", AFInAppEventType.RE_ENGAGE);
        map.put("SEARCH", AFInAppEventType.SEARCH);
        map.put("SHARE", AFInAppEventType.SHARE);
        map.put("SPENT_CREDIT", AFInAppEventType.SPENT_CREDIT);
        map.put("TRAVEL_BOOKING", AFInAppEventType.TRAVEL_BOOKING);
        map.put("TUTORIAL_COMPLETION", AFInAppEventType.TUTORIAL_COMPLETION);
        map.put("UPDATE", AFInAppEventType.UPDATE);
        return map;
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNAppsFlyer";
    }

    @ReactMethod
    public void initInAppPurchaseValidatorListener(final Callback callback, final Callback callback2) {
        AppsFlyerLib.getInstance().registerValidatorListener(this.reactContext, new AppsFlyerInAppPurchaseValidatorListener() { // from class: com.appsflyer.reactnative.RNAppsFlyerModule.6
            @Override // com.appsflyer.AppsFlyerInAppPurchaseValidatorListener
            public void onValidateInApp() {
                callback.invoke("In-App Purchase Validation success");
            }

            @Override // com.appsflyer.AppsFlyerInAppPurchaseValidatorListener
            public void onValidateInAppFailure(String str) {
                callback2.invoke("In-App Purchase Validation failed with error: " + str);
            }
        });
    }

    @ReactMethod
    public void initSdkWithCallBack(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            String strCallSdkInternal = callSdkInternal(readableMap);
            if (strCallSdkInternal == null) {
                callback.invoke("Success");
            } else {
                callback2.invoke(new Exception(strCallSdkInternal).getMessage());
            }
        } catch (Exception e2) {
            callback2.invoke(e2.getMessage());
        }
    }

    @ReactMethod
    public void initSdkWithPromise(ReadableMap readableMap, Promise promise) {
        try {
            String strCallSdkInternal = callSdkInternal(readableMap);
            if (strCallSdkInternal == null) {
                promise.resolve("Success");
            } else {
                promise.reject(strCallSdkInternal, new Exception(strCallSdkInternal).getMessage());
            }
        } catch (Exception e2) {
            promise.reject("AF Unknown Error", e2);
        }
    }

    @ReactMethod
    public void logCrossPromotionAndOpenStore(String str, String str2, ReadableMap readableMap) {
        Map<String, Object> map;
        try {
            map = RNUtil.toMap(readableMap);
        } catch (Exception unused) {
            map = null;
        }
        CrossPromotionHelper.logAndOpenStore(getReactApplicationContext(), str, str2, map);
    }

    @ReactMethod
    public void logCrossPromotionImpression(String str, String str2, ReadableMap readableMap) {
        try {
            CrossPromotionHelper.logCrossPromoteImpression(getReactApplicationContext(), str, str2, RNUtil.toMap(readableMap));
        } catch (Exception unused) {
            CrossPromotionHelper.logCrossPromoteImpression(getReactApplicationContext(), str, str2);
        }
    }

    @ReactMethod
    public void logEvent(String str, ReadableMap readableMap, final Callback callback, final Callback callback2) {
        try {
            if (str.trim().equals("")) {
                callback2.invoke("No 'eventName' found or its empty");
                return;
            }
            Map<String, Object> map = RNUtil.toMap(readableMap);
            if (map == null) {
                map = new HashMap<>();
            }
            if (getCurrentActivity() != null) {
                AppsFlyerLib.getInstance().logEvent(getCurrentActivity(), str, map, new AppsFlyerRequestListener() { // from class: com.appsflyer.reactnative.RNAppsFlyerModule.3
                    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                    public void onError(int i, String str2) {
                        callback2.invoke(str2);
                    }

                    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                    public void onSuccess() {
                        callback.invoke("Success");
                    }
                });
            }
        } catch (Exception e2) {
            callback2.invoke(e2.getMessage());
        }
    }

    @ReactMethod
    public void logEventWithPromise(String str, ReadableMap readableMap, final Promise promise) {
        try {
            if (str.trim().equals("")) {
                promise.reject("No 'eventName' found or its empty", new Exception("No 'eventName' found or its empty").getMessage());
                return;
            }
            Map<String, Object> map = RNUtil.toMap(readableMap);
            if (map == null) {
                map = new HashMap<>();
            }
            if (getCurrentActivity() != null) {
                AppsFlyerLib.getInstance().logEvent(getCurrentActivity(), str, map, new AppsFlyerRequestListener() { // from class: com.appsflyer.reactnative.RNAppsFlyerModule.4
                    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                    public void onError(int i, String str2) {
                        promise.reject(str2);
                    }

                    @Override // com.appsflyer.attribution.AppsFlyerRequestListener
                    public void onSuccess() {
                        promise.resolve("Success");
                    }
                });
            }
        } catch (Exception e2) {
            promise.reject("AF Unknown Error", e2);
        }
    }

    @ReactMethod
    public void logLocation(double d, double d3, Callback callback) {
        AppsFlyerLib.getInstance().logLocation(getReactApplicationContext(), d3, d);
        callback.invoke("Success");
    }

    @ReactMethod
    public void performOnAppAttribution(String str, Callback callback, Callback callback2) {
        try {
            AppsFlyerLib.getInstance().performOnAppAttribution(this.application.getApplicationContext(), URI.create(str));
            callback.invoke("Success");
        } catch (Exception e2) {
            e2.printStackTrace();
            callback2.invoke("Passed string is not a valid URI");
        }
    }

    @ReactMethod
    public void removeListeners(Integer num) {
    }

    @ReactMethod
    public void sendPushNotificationData(ReadableMap readableMap, Callback callback) {
        JSONObject jSONObject = RNUtil.readableMapToJson(readableMap);
        if (jSONObject == null) {
            handleErrorMessage("PushNotification payload is null", callback);
            return;
        }
        try {
            Bundle bundleJsonToBundle = RNUtil.jsonToBundle(jSONObject);
            Activity currentActivity = getCurrentActivity();
            if (currentActivity == null) {
                handleErrorMessage("The activity is null. Push payload has not been sent!", callback);
                return;
            }
            Intent intent = currentActivity.getIntent();
            if (intent == null) {
                handleErrorMessage("The intent is null. Push payload has not been sent!", callback);
                return;
            }
            intent.putExtras(bundleJsonToBundle);
            currentActivity.setIntent(intent);
            AppsFlyerLib.getInstance().sendPushNotificationData(currentActivity);
        } catch (JSONException e2) {
            e2.printStackTrace();
            handleErrorMessage("Can't parse pushPayload to bundle", callback);
        }
    }

    @ReactMethod
    public void setAdditionalData(ReadableMap readableMap, Callback callback) {
        try {
            Map map = RNUtil.toMap(readableMap);
            if (map == null) {
                map = new HashMap();
            }
            AppsFlyerLib.getInstance().setAdditionalData(new HashMap(map));
            callback.invoke("Success");
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @ReactMethod
    public void setAppInviteOneLinkID(String str, Callback callback) {
        AppsFlyerLib.getInstance().setAppInviteOneLink(str);
        callback.invoke("Success");
    }

    @ReactMethod
    public void setCollectAndroidID(boolean z, Callback callback) {
        AppsFlyerLib.getInstance().setCollectAndroidID(z);
        if (callback != null) {
            callback.invoke("Success");
        }
    }

    @ReactMethod
    public void setCollectIMEI(boolean z, Callback callback) {
        AppsFlyerLib.getInstance().setCollectIMEI(z);
        if (callback != null) {
            callback.invoke("Success");
        }
    }

    @ReactMethod
    public void setCurrencyCode(String str, Callback callback) {
        AppsFlyerLib.getInstance().setCurrencyCode(str);
        callback.invoke("Success");
    }

    @ReactMethod
    public void setCustomerUserId(String str, Callback callback) {
        AppsFlyerLib.getInstance().setCustomerUserId(str);
        callback.invoke("Success");
    }

    @ReactMethod
    public void setHost(String str, String str2, Callback callback) {
        AppsFlyerLib.getInstance().setHost(str, str2);
        callback.invoke("Success");
    }

    @ReactMethod
    public void setOneLinkCustomDomains(ReadableArray readableArray, Callback callback, Callback callback2) {
        if (readableArray.size() <= 0) {
            callback2.invoke("No arguments found or list is corrupted");
            return;
        }
        List<Object> list = RNUtil.toList(readableArray);
        try {
            AppsFlyerLib.getInstance().setOneLinkCustomDomain((String[]) list.toArray(new String[list.size()]));
            callback.invoke("Success");
        } catch (Exception e2) {
            e2.printStackTrace();
            callback2.invoke("No arguments found or list is corrupted");
        }
    }

    @ReactMethod
    public void setPartnerData(String str, ReadableMap readableMap) {
        AppsFlyerLib.getInstance().setPartnerData(str, RNUtil.toMap(readableMap));
    }

    @ReactMethod
    public void setResolveDeepLinkURLs(ReadableArray readableArray, Callback callback, Callback callback2) {
        if (readableArray.size() <= 0) {
            callback2.invoke("No arguments found or list is corrupted");
            return;
        }
        List<Object> list = RNUtil.toList(readableArray);
        try {
            AppsFlyerLib.getInstance().setResolveDeepLinkURLs((String[]) list.toArray(new String[list.size()]));
            callback.invoke("Success");
        } catch (Exception e2) {
            e2.printStackTrace();
            callback2.invoke("No arguments found or list is corrupted");
        }
    }

    @ReactMethod
    public void setSharingFilterForPartners(ReadableArray readableArray) {
        List<Object> list = RNUtil.toList(readableArray);
        if (list == null) {
            AppsFlyerLib.getInstance().setSharingFilterForPartners(null);
            return;
        }
        try {
            AppsFlyerLib.getInstance().setSharingFilterForPartners((String[]) list.toArray(new String[list.size()]));
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @ReactMethod
    public void setUserEmails(ReadableMap readableMap, Callback callback, Callback callback2) {
        JSONObject jSONObject = RNUtil.readableMapToJson(readableMap);
        int iOptInt = jSONObject.optInt("emailsCryptType", 0);
        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("emails");
        if (jSONArrayOptJSONArray.length() == 0) {
            callback2.invoke(new Exception("No arguments found or list is corrupted").getMessage());
            return;
        }
        AppsFlyerProperties.EmailsCryptType emailsCryptType = AppsFlyerProperties.EmailsCryptType.NONE;
        for (AppsFlyerProperties.EmailsCryptType emailsCryptType2 : AppsFlyerProperties.EmailsCryptType.values()) {
            if (emailsCryptType2.getValue() == iOptInt) {
                emailsCryptType = emailsCryptType2;
                break;
            }
        }
        String[] strArr = new String[jSONArrayOptJSONArray.length()];
        for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
            try {
                strArr[i] = jSONArrayOptJSONArray.getString(i);
            } catch (JSONException e2) {
                e2.printStackTrace();
                callback2.invoke(new Exception("No arguments found or list is corrupted").getMessage());
                return;
            }
        }
        AppsFlyerLib.getInstance().setUserEmails(emailsCryptType, strArr);
        callback.invoke("Success");
    }

    @ReactMethod
    public void stop(boolean z, Callback callback) {
        AppsFlyerLib.getInstance().stop(z, getReactApplicationContext());
        callback.invoke("Success");
    }

    @ReactMethod
    public void updateServerUninstallToken(String str, Callback callback) {
        AppsFlyerLib.getInstance().updateServerUninstallToken(getReactApplicationContext(), str);
        if (callback != null) {
            callback.invoke("Success");
        }
    }

    @ReactMethod
    public void validateAndLogInAppPurchase(ReadableMap readableMap, Callback callback, Callback callback2) {
        try {
            readableMap.hasKey("additionalParameters");
            JSONObject jSONObject = RNUtil.readableMapToJson(readableMap);
            String strOptString = jSONObject.optString("publicKey", "");
            String strOptString2 = jSONObject.optString(PaymentConstants.SIGNATURE, "");
            String strOptString3 = jSONObject.optString("purchaseData", "");
            String strOptString4 = jSONObject.optString("price", "");
            String strOptString5 = jSONObject.optString("currency", "");
            Map<String, String> mapJsonObjectToMap = readableMap.hasKey("additionalParameters") ? RNUtil.jsonObjectToMap(jSONObject.optJSONObject("additionalParameters")) : null;
            if (strOptString == "" || strOptString2 == "" || strOptString3 == "" || strOptString4 == "" || strOptString5 == "") {
                callback2.invoke("Please provide purchase parameters");
            } else {
                initInAppPurchaseValidatorListener(callback, callback2);
                AppsFlyerLib.getInstance().validateAndLogInAppPurchase(this.reactContext, strOptString, strOptString2, strOptString3, strOptString4, strOptString5, mapJsonObjectToMap);
            }
        } catch (Exception e2) {
            e2.printStackTrace();
            callback2.invoke(e2);
        }
    }
}
