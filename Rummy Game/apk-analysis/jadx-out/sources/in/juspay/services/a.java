package in.juspay.services;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Build;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.JuspayResponseHandlerDummyImpl;
import in.juspay.hypersdk.services.SdkConfigService;
import in.juspay.hypersdk.ui.HyperPaymentsCallback;
import in.juspay.hypersdk.utils.IntegrationUtils;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.juspayppsafemode.GlobalConstants;
import java.util.Locale;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class a {
    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:20:0x003c  */
    private static String a(String str) {
        byte b2;
        switch (str) {
            case "USER_ABORTED":
                b2 = 0;
                break;
            case "INVALID_REQUEST":
                b2 = 1;
                break;
            case "SOMETHING_WENT_WRONG":
                b2 = 4;
                break;
            case "API_FAILURE":
                b2 = 3;
                break;
            case "PENDING_ORDER_STATUS":
                b2 = 2;
                break;
            default:
                b2 = -1;
                break;
        }
        if (b2 == 0) {
            return "JP_002";
        }
        if (b2 != 1) {
            return b2 != 2 ? "JP_011" : "JP_006";
        }
        return "JP_003";
    }

    private static void a(final HyperPaymentsCallback hyperPaymentsCallback, FragmentActivity fragmentActivity, final JSONObject jSONObject) {
        final u.f.a.a aVarB = u.f.a.a.b(fragmentActivity);
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction(GlobalConstants.INTENT_RESULT_ACTION);
        intentFilter.addAction(GlobalConstants.INTENT_LOG_ACTION);
        aVarB.c(new BroadcastReceiver() { // from class: in.juspay.services.a.1
            @Override // android.content.BroadcastReceiver
            public void onReceive(Context context, Intent intent) {
                if (intent == null) {
                    return;
                }
                try {
                    if (intent.getAction() == null) {
                        return;
                    }
                    try {
                        String action = intent.getAction();
                        byte b2 = -1;
                        int iHashCode = action.hashCode();
                        if (iHashCode != -1058718587) {
                            if (iHashCode == 930524812 && action.equals(GlobalConstants.INTENT_RESULT_ACTION)) {
                                b2 = 0;
                            }
                        } else if (action.equals(GlobalConstants.INTENT_LOG_ACTION)) {
                            b2 = 1;
                        }
                        if (b2 == 0) {
                            String stringExtra = intent.getStringExtra("response");
                            aVarB.e(this);
                            a.b(hyperPaymentsCallback, jSONObject, stringExtra);
                        } else if (b2 == 1) {
                            a.b(intent);
                        }
                    } catch (Exception e2) {
                        SdkTracker.trackAndLogBootException("SafeModeSDK", PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.SafeModeSDK.BROADCAST_RECEIVING_ERROR, "Error on receiving a local broadcast", e2);
                    }
                } finally {
                    if (intent.getAction() != null && intent.getAction().equals(GlobalConstants.INTENT_RESULT_ACTION)) {
                        aVarB.e(this);
                    }
                }
            }
        }, intentFilter);
    }

    static void a(HyperPaymentsCallback hyperPaymentsCallback, FragmentActivity fragmentActivity, JSONObject jSONObject, String str, String str2) {
        if (!a(fragmentActivity.getApplicationContext(), jSONObject)) {
            HyperServices.exitSDK(hyperPaymentsCallback, true, str, str2, jSONObject, null);
            return;
        }
        a(hyperPaymentsCallback, "hide_loader");
        a(hyperPaymentsCallback, fragmentActivity, jSONObject);
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject(PaymentConstants.PAYLOAD);
            Bundle bundle = new Bundle();
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("merchantKeyId", jSONObject2.getString("merchantKeyId"));
            jSONObject3.put("orderDetails", jSONObject2.getString("orderDetails"));
            jSONObject3.put(PaymentConstants.SIGNATURE, jSONObject2.getString(PaymentConstants.SIGNATURE));
            jSONObject3.put(PaymentConstants.ENV, jSONObject2.optString(PaymentConstants.ENV, PaymentConstants.ENVIRONMENT.PRODUCTION));
            bundle.putString(PaymentConstants.PAYLOAD, jSONObject3.toString());
            Intent intent = new Intent(fragmentActivity, Class.forName("in.juspay.juspayppsafemode.JuspaySafeModeActivity"));
            intent.putExtras(bundle);
            fragmentActivity.startActivity(intent);
        } catch (Exception e2) {
            SdkTracker.trackAndLogBootException("SafeModeSDK", PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.SafeModeSDK.START_ERROR, "Error while starting the safe mode SDK", e2);
            HyperServices.exitSDK(hyperPaymentsCallback, true, str, str2, jSONObject, null);
        }
    }

    private static void a(HyperPaymentsCallback hyperPaymentsCallback, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("event", str);
            hyperPaymentsCallback.onEvent(jSONObject, new JuspayResponseHandlerDummyImpl());
        } catch (JSONException unused) {
        }
    }

    private static boolean a() {
        try {
            Class.forName("in.juspay.juspayppsafemode.JuspaySafeModeActivity");
            return true;
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean a(Context context, JSONObject jSONObject) {
        JSONObject jSONObjectDefaultNonNull = Utils.defaultNonNull(Utils.defaultNonNull(SdkConfigService.getCachedSdkConfig()).optJSONObject("safemode"));
        String strOptString = jSONObject.optString(PaymentConstants.SERVICE, "");
        if (!a() || !jSONObjectDefaultNonNull.optBoolean("enabled", true) || !strOptString.trim().equalsIgnoreCase("in.juspay.hyperpay")) {
            return false;
        }
        JSONObject jSONObjectOptJSONObject = jSONObjectDefaultNonNull.optJSONObject("blacklist");
        if (jSONObjectOptJSONObject == null) {
            return true;
        }
        JSONObject jSONObjectDefaultNonNull2 = Utils.defaultNonNull(jSONObject.optJSONObject(PaymentConstants.PAYLOAD));
        return (Utils.contains(Utils.defaultNonNull(jSONObjectOptJSONObject.optJSONArray("clientIds")), jSONObjectDefaultNonNull2.optString(PaymentConstants.CLIENT_ID_CAMEL)) || Utils.contains(Utils.defaultNonNull(jSONObjectOptJSONObject.optJSONArray("sdkVersions")), IntegrationUtils.getSdkInfo(context).getSdkVersion()) || Utils.contains(Utils.defaultNonNull(jSONObjectOptJSONObject.optJSONArray("osVersions")), String.format(Locale.ROOT, "androidos_%d", Integer.valueOf(Build.VERSION.SDK_INT)))) ? false : true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void b(Intent intent) {
        try {
            SdkTracker.trackBootAction(PaymentConstants.SubCategory.Action.USER, "info", intent.getStringExtra("label"), intent.getStringExtra("key"), new JSONObject((String) Objects.requireNonNull(intent.getStringExtra("value"))));
        } catch (Exception e2) {
            SdkTracker.trackAndLogBootException("SafeModeSDK", PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.SafeModeSDK.LOG_EVENT_RECEIVING_ERROR, "Error on receiving a local broadcast for log", e2);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:13:0x004c  */
    public static void b(HyperPaymentsCallback hyperPaymentsCallback, JSONObject jSONObject, String str) {
        String str2;
        if (str != null) {
            try {
                JSONObject jSONObject2 = new JSONObject(str);
                boolean zOptBoolean = jSONObject2.optBoolean("error", false);
                if (zOptBoolean) {
                    HyperServices.exitSDK(hyperPaymentsCallback, true, a(jSONObject2.optString("errorCode", "SOMETHING_WENT_WRONG")), jSONObject2.getString("errorMessage"), jSONObject, jSONObject2.optJSONObject(PaymentConstants.PAYLOAD));
                    return;
                }
                JSONObject jSONObjectOptJSONObject = jSONObject2.optJSONObject(PaymentConstants.PAYLOAD);
                String str3 = "";
                if (jSONObjectOptJSONObject != null) {
                    String strOptString = jSONObjectOptJSONObject.optString("status", "");
                    if (strOptString.equalsIgnoreCase("CHARGED")) {
                        str2 = "";
                    } else {
                        zOptBoolean = true;
                        str3 = strOptString;
                        str2 = "JP_012";
                    }
                } else {
                    str2 = "";
                }
                HyperServices.exitSDK(hyperPaymentsCallback, zOptBoolean, str2, str3, jSONObject, jSONObject2.getJSONObject(PaymentConstants.PAYLOAD));
            } catch (Exception e2) {
                SdkTracker.trackAndLogBootException("SafeModeSDK", PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.SafeModeSDK.RESULT_RECEIVING_ERROR, "Error on receiving a local broadcast for safe mode sdk result", e2);
            }
        }
    }
}
