package com.gameskraft.rummyculture;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ApplicationInfo;
import android.content.pm.ResolveInfo;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Log;
import com.facebook.react.bridge.ActivityEventListener;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.Promise;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.ReactContextBaseJavaModule;
import com.facebook.react.bridge.ReactMethod;
import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes2.dex */
public class RNInstalledApps extends ReactContextBaseJavaModule implements ActivityEventListener {
    private static final int UPI_REQUEST_CODE = 59;
    private final String FAILURE;
    private final String SUCCESS;
    private Context context;
    private Callback successHandler;

    RNInstalledApps(ReactApplicationContext reactApplicationContext) {
        super(reactApplicationContext);
        this.context = null;
        this.SUCCESS = "SUCCESS";
        this.FAILURE = "FAILURE";
        reactApplicationContext.addActivityEventListener(this);
        this.context = reactApplicationContext;
    }

    private boolean isCallable(Intent intent) {
        return this.context.getPackageManager().queryIntentActivities(intent, 65536).size() > 0;
    }

    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private void processUPIResponse(Intent intent) {
        JSONObject jSONObject = new JSONObject();
        try {
            try {
                if (intent == null) {
                    jSONObject.put("status", "FAILURE");
                    jSONObject.put("message", "No action taken");
                    this.successHandler.invoke(jSONObject.toString());
                    return;
                }
                String stringExtra = intent.getStringExtra("response");
                if (stringExtra == null) {
                    jSONObject.put("message", "No response");
                    jSONObject.put("status", "FAILURE");
                    this.successHandler.invoke(jSONObject);
                } else {
                    JSONArray jSONArray = new JSONArray();
                    jSONArray.put(stringExtra);
                    jSONObject.put("status", "SUCCESS");
                    jSONObject.put(Labels.Device.DATA, jSONArray);
                    this.successHandler.invoke(jSONObject.toString());
                }
            } catch (Exception unused) {
                jSONObject.put("message", "Failure while processing");
                jSONObject.put("status", "FAILURE");
                if (this.successHandler != null) {
                    this.successHandler.invoke(jSONObject.toString());
                }
            }
        } catch (Exception unused2) {
        }
    }

    @ReactMethod
    public void fetchInstalledUPIApps(Promise promise) {
        JSONArray jSONArray = new JSONArray();
        Uri uriBuild = new Uri.Builder().scheme(PaymentConstants.WIDGET_UPI).authority("pay").build();
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uriBuild);
        List<ResolveInfo> listQueryIntentActivities = this.context.getPackageManager().queryIntentActivities(intent, 65536);
        for (int i = 0; i < listQueryIntentActivities.size(); i++) {
            jSONArray.put(listQueryIntentActivities.get(i).activityInfo.packageName);
        }
        Log.d("TAG", "GAME: resolveInfos" + jSONArray.length());
        promise.resolve(jSONArray.toString());
    }

    @ReactMethod(isBlockingSynchronousMethod = Config.DEFAULT_EVENT_ENCRYPTED)
    public String getInstalledAppsData() {
        Context context = this.context;
        if (context == null || context.getPackageManager() == null) {
            return "";
        }
        List<ApplicationInfo> installedApplications = this.context.getPackageManager().getInstalledApplications(128);
        ArrayList arrayList = new ArrayList();
        Iterator<ApplicationInfo> it = installedApplications.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next().packageName);
        }
        return TextUtils.join(Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList);
    }

    @Override // com.facebook.react.bridge.NativeModule
    public String getName() {
        return "RNInstalledApps";
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onActivityResult(Activity activity, int i, int i2, Intent intent) {
        if (i != 59) {
            return;
        }
        processUPIResponse(intent);
    }

    @Override // com.facebook.react.bridge.ActivityEventListener
    public void onNewIntent(Intent intent) {
    }

    @ReactMethod
    public void openUpiApp(String str, String str2, Callback callback) {
        Log.d("TAG", "openUpiApp:" + str + "    " + str2);
        this.successHandler = callback;
        Uri uri = Uri.parse(str2);
        Intent intent = new Intent();
        intent.setAction("android.intent.action.VIEW");
        intent.setData(uri);
        intent.setPackage(str);
        if (isCallable(intent)) {
            getCurrentActivity().startActivityForResult(intent, 59);
            return;
        }
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("message", "UPI supporting app not installed");
            jSONObject.put("status", "FAILURE");
        } catch (JSONException e2) {
            e2.printStackTrace();
        }
        this.successHandler.invoke(jSONObject.toString());
    }
}
