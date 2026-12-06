package in.juspay.hypersdk.core;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.telephony.SmsMessage;
import androidx.annotation.Keep;
import in.juspay.hypersdk.HyperFragment;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class SmsReceiver extends BroadcastReceiver implements ResultAwaitingDuiHook {
    private static final String LOG_TAG = SmsReceiver.class.getSimpleName();
    private static final int SMS_CONSENT_REQUEST = 11;
    private HyperFragment browserFragment;
    private String callbackId;
    private IntentFilter interFilter;
    private JuspayServices juspayServices;

    @Keep
    private SmsReceiver() {
    }

    public SmsReceiver(HyperFragment hyperFragment, String str) {
        this.callbackId = str;
        this.browserFragment = hyperFragment;
        this.juspayServices = hyperFragment.getJuspayServices();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void checkAndLaunchConsentDialog(SmsConsentHandler smsConsentHandler) {
        Intent consentIntent = smsConsentHandler.getConsentIntent();
        if (consentIntent != null) {
            this.browserFragment.startActivityForResult(consentIntent, 11);
            this.browserFragment.getDuiInterface().invokeFnInDUIWebview("onSMSConsentShown", "{ }");
        }
    }

    private void tryReceiveMessage(Intent intent) throws JSONException {
        Bundle extras = intent.getExtras();
        if (extras != null) {
            Object[] objArr = (Object[]) extras.get("pdus");
            int length = objArr != null ? objArr.length : 0;
            SmsMessage[] smsMessageArr = new SmsMessage[length];
            JSONArray jSONArray = new JSONArray();
            for (int i = 0; i < length; i++) {
                smsMessageArr[i] = SmsMessage.createFromPdu((byte[]) (objArr != null ? objArr[i] : null));
                String upperCase = smsMessageArr[i].getOriginatingAddress().toUpperCase();
                String upperCase2 = smsMessageArr[i].getMessageBody().toUpperCase();
                String strValueOf = String.valueOf(smsMessageArr[i].getTimestampMillis());
                this.juspayServices.sdkDebug(LOG_TAG, "Message is from " + upperCase + " and body is " + upperCase2 + " at " + strValueOf);
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("from", upperCase);
                jSONObject.put("body", upperCase2);
                jSONObject.put("time", strValueOf);
                jSONArray.put(jSONObject);
            }
            if (jSONArray.length() <= 0 || this.browserFragment.getDuiInterface() == null) {
                return;
            }
            this.browserFragment.getDuiInterface().invokeCallbackInDUIWebview(this.callbackId, jSONArray.toString());
        }
    }

    @Override // in.juspay.hypersdk.core.JuspayDuiHook
    public void attach(Activity activity) {
        IntentFilter intentFilter = this.interFilter;
        if (intentFilter == null) {
            final SmsConsentHandler smsConsentHandler = this.browserFragment.getSmsConsentHandler();
            if (smsConsentHandler == null) {
                this.juspayServices.getSdkTracker().trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.INITIALISE_JUSPAY_WEBVIEW, "missing", "SmsConsentHandler");
                return;
            } else {
                checkAndLaunchConsentDialog(smsConsentHandler);
                smsConsentHandler.setIntentReceivedCallback(new Runnable() { // from class: in.juspay.hypersdk.core.SmsReceiver.1
                    @Override // java.lang.Runnable
                    public void run() {
                        SmsReceiver.this.checkAndLaunchConsentDialog(smsConsentHandler);
                    }
                });
            }
        } else {
            activity.registerReceiver(this, intentFilter);
        }
        this.juspayServices.sdkDebug(LOG_TAG, "Attaching the " + LOG_TAG + " on callback " + this.callbackId);
    }

    @Override // in.juspay.hypersdk.core.JuspayDuiHook
    public void detach(Activity activity) {
        try {
            if (this.interFilter == null) {
                SmsConsentHandler smsConsentHandler = this.browserFragment.getSmsConsentHandler();
                if (smsConsentHandler != null) {
                    smsConsentHandler.setIntentReceivedCallback(null);
                }
            } else {
                activity.unregisterReceiver(this);
            }
            this.juspayServices.sdkDebug(LOG_TAG, "Detaching the " + LOG_TAG);
        } catch (Exception unused) {
        }
    }

    @Override // in.juspay.hypersdk.core.JuspayDuiHook
    public String execute(Activity activity, String str, JSONObject jSONObject, String str2) {
        try {
            return PaymentUtils.readSmsFromInbox(this.juspayServices, activity, jSONObject.getString("smsReadStartTime"));
        } catch (JSONException e2) {
            this.juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.BROADCAST_RECEIVER, "Exception while trying to read sms from Inbox: ", e2);
            return "[]";
        }
    }

    public IntentFilter getIntentFilter() {
        return this.interFilter;
    }

    public String getMaskedMessage(String str) {
        return str.replaceAll("[0-9]", "X");
    }

    @Override // in.juspay.hypersdk.core.ResultAwaitingDuiHook
    public boolean onActivityResult(int i, int i2, Intent intent) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        if (i != 11) {
            return false;
        }
        this.browserFragment.resetSmsConsentHandler();
        if (i2 != -1) {
            if (i2 != 0) {
                return true;
            }
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "debug", Labels.System.BROADCAST_RECEIVER, Labels.Android.ON_ACTIVITY_RESULT, "User denied SMS consent");
            JuspayLogger.d(LOG_TAG, "Calling callback " + this.callbackId + " with message DENIED");
            if (this.browserFragment.getDuiInterface() == null) {
                return true;
            }
            this.browserFragment.getDuiInterface().invokeCallbackInDUIWebview(this.callbackId, "DENIED");
            return true;
        }
        String stringExtra = intent.getStringExtra("com.google.android.gms.auth.api.phone.EXTRA_SMS_MESSAGE");
        JuspayLogger.d(LOG_TAG, "Received SMS text: " + stringExtra);
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("from", "UNKNOWN_BANK");
            jSONObject.put("body", stringExtra);
            jSONObject.put("time", String.valueOf(System.currentTimeMillis()));
            String string = jSONObject.toString();
            JuspayLogger.d(LOG_TAG, "Sending to callback " + this.callbackId);
            JuspayLogger.d(LOG_TAG, string);
            if (this.browserFragment.getDuiInterface() == null) {
                return true;
            }
            this.browserFragment.getDuiInterface().invokeCallbackInDUIWebview(this.callbackId, string);
            sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "debug", Labels.System.BROADCAST_RECEIVER, Labels.Android.ON_ACTIVITY_RESULT, "Response sent back to microapp");
            return true;
        } catch (JSONException e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.API_CALL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.AMAZON_UTILS, "JSON Exception", e2);
            return true;
        }
    }

    @Override // android.content.BroadcastReceiver
    public void onReceive(Context context, Intent intent) {
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        try {
            if ("android.provider.Telephony.SMS_RECEIVED".equals(intent.getAction())) {
                tryReceiveMessage(intent);
            }
        } catch (Exception e2) {
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.BROADCAST_RECEIVER, "Failed to receive sms", e2);
        }
    }

    public void setIntentFilter(IntentFilter intentFilter) {
        this.interFilter = intentFilter;
    }
}
