package in.juspay.hypersdk.data;

import android.content.Context;
import android.os.Bundle;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.R;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.SdkTracker;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class PaymentSessionInfo {
    private static String LOG_TAG = "PaymentSessionInfo";
    private String acsJsHash;
    private boolean godelDisabled;
    private JuspayServices juspayServices;
    private JSONObject paymentDetails;
    private HyperFragment paymentFragment;
    private SdkTracker sdkTracker;
    private final JSONObject sessionDetails = new JSONObject();
    private SessionInfo sessionInfo;

    public PaymentSessionInfo(HyperFragment hyperFragment, JuspayServices juspayServices) {
        this.paymentFragment = hyperFragment;
        this.juspayServices = juspayServices;
        this.sessionInfo = juspayServices.getSessionInfo();
        this.sdkTracker = juspayServices.getSdkTracker();
    }

    public static String getBuildVersion(Context context) {
        return context.getString(R.string.godel_build_version);
    }

    public static String getGodelRemotesVersion(Context context) {
        return context.getString(R.string.godel_remotes_version);
    }

    private long getGodelTrackingDelay() {
        try {
            return ((this.paymentFragment.getConfig() == null || !this.paymentFragment.getConfig().has("weblab")) ? new JSONObject() : this.paymentFragment.getConfig().getJSONObject("weblab")).getLong("godelTrackerExitDelayMills");
        } catch (NullPointerException | JSONException unused) {
            this.juspayServices.sdkDebug(LOG_TAG, "Error reading godelTrackerExitDelayMills value from config");
            return 60000L;
        }
    }

    public static String getGodelVersion(Context context) {
        return context.getString(R.string.godel_version);
    }

    private JSONObject trackExtraArguments(JSONObject jSONObject, Bundle bundle) {
        try {
            for (String str : bundle.keySet()) {
                if (str.startsWith("udf_")) {
                    jSONObject.put(str, bundle.getString(str));
                }
            }
            return jSONObject;
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PAYMENT_SESSION_INFO, "Exception trying to track merchant arguments", e2);
            return jSONObject;
        }
    }

    public void addToSessionDetails(String str, String str2) {
        try {
            this.sessionDetails.put(str, str2);
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PAYMENT_SESSION_INFO, "Exception when adding to sessionDetails", e2);
        }
    }

    public void createSessionDataMap() {
        try {
            this.sessionInfo.createSessionDataMap();
            if (this.sessionInfo != null) {
                JSONObject sessionData = this.sessionInfo.getSessionData();
                if (sessionData == null) {
                    sessionData = new JSONObject();
                }
                sessionData.put("godel_version", getGodelVersion(this.juspayServices.getContext()));
                sessionData.put("godel_build_version", getBuildVersion(this.juspayServices.getContext()));
                sessionData.put("godel_remotes_version", getGodelRemotesVersion(this.juspayServices.getContext()));
                sessionData.put("is_godel", !isGodelDisabled());
                this.sessionInfo.updateSessionData(sessionData);
            }
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PAYMENT_SESSION_INFO, "Exception while creatingSession Data Map", e2);
        }
    }

    public void extractPaymentDetails(Bundle bundle) {
        this.paymentDetails = getPaymentDetails(bundle);
    }

    public String getAcsJsHash() {
        return this.acsJsHash;
    }

    public JSONObject getPaymentDetails() {
        JSONObject jSONObject = this.paymentDetails;
        return jSONObject != null ? jSONObject : new JSONObject();
    }

    public JSONObject getPaymentDetails(Bundle bundle) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put(PaymentConstants.AMOUNT, String.valueOf(bundle.get(PaymentConstants.AMOUNT)));
            jSONObject.put(PaymentConstants.BANK, this.sessionInfo.get(PaymentConstants.BANK, "UNKNOWN"));
            jSONObject.put("card_brand", bundle.get("card_brand"));
            jSONObject.put("card_token", String.valueOf(bundle.get("cardToken")));
            jSONObject.put("card_last_four_digits", String.valueOf(bundle.get("lastSixCardDigits")).substring(2));
            jSONObject.put("customer_email", String.valueOf(bundle.get("customer_email")));
            jSONObject.put("customer_phone_number", String.valueOf(bundle.get("customer_phone_number")));
            jSONObject.put(PaymentConstants.CLIENT_ID, String.valueOf(bundle.get(PaymentConstants.CLIENT_ID)));
            jSONObject.put(PaymentConstants.MERCHANT_ID, String.valueOf(bundle.get(PaymentConstants.MERCHANT_ID)));
            jSONObject.put(PaymentConstants.ORDER_ID, String.valueOf(bundle.get(PaymentConstants.ORDER_ID)));
            jSONObject.put(PaymentConstants.TRANSACTION_ID, String.valueOf(bundle.get(PaymentConstants.TRANSACTION_ID)));
            jSONObject.put(PaymentConstants.REMARKS, String.valueOf(bundle.get(PaymentConstants.REMARKS)));
            jSONObject.put(PaymentConstants.DESCRIPTION, String.valueOf(bundle.get("displayNote")));
            return trackExtraArguments(jSONObject, bundle);
        } catch (Exception e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PAYMENT_SESSION_INFO, "Exception while creating paymentDetails", e2);
            return new JSONObject();
        }
    }

    public JSONObject getSessionDetails() {
        return this.sessionDetails;
    }

    public String getSslWhiteListedDomainsRegex() {
        try {
            JSONObject bundleParams = this.sessionInfo.getBundleParams();
            return bundleParams.has("sslWhiteListedDomainsRegex") ? bundleParams.getString("sslWhiteListedDomainsRegex") : "";
        } catch (Exception unused) {
            return "";
        }
    }

    public boolean isGodelDisabled() {
        try {
            JSONObject jSONObject = (this.paymentFragment.getConfig() == null || !this.paymentFragment.getConfig().has("weblab")) ? new JSONObject() : this.paymentFragment.getConfig().getJSONObject("weblab");
            return (jSONObject.has(PaymentConstants.GODEL) && Integer.parseInt(String.valueOf(jSONObject.get(PaymentConstants.GODEL))) == 0) || this.godelDisabled;
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PAYMENT_SESSION_INFO, "Exception while retrieving Godel value", e2);
            return true;
        }
    }

    public void setAcsJsHash(String str) {
        this.acsJsHash = str;
    }

    public void setGodelDisabled(String str) {
        this.godelDisabled = true;
        this.sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.PAYMENT_SESSION_INFO, "godel_switching_off", str);
    }

    public void setPaymentDetails(String str, String str2) {
        try {
            if (this.paymentDetails == null) {
                this.paymentDetails = new JSONObject();
            }
            this.paymentDetails.put(str, str2);
        } catch (JSONException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.PAYMENT_SESSION_INFO, "Exception while trying to set payment details", e2);
        }
    }

    public void setPaymentDetails(JSONObject jSONObject) {
        this.paymentDetails = jSONObject;
    }
}
