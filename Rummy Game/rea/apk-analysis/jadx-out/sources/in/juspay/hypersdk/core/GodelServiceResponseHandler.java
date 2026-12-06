package in.juspay.hypersdk.core;

import android.os.Handler;
import android.os.Message;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.utils.Utils;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
class GodelServiceResponseHandler extends Handler {
    private static final String TAG = "GodelServiceResponseHandler";
    private HyperFragment browserFragment;
    private String callBackFnName;

    GodelServiceResponseHandler(String str, HyperFragment hyperFragment) {
        this.callBackFnName = str;
        this.browserFragment = hyperFragment;
    }

    @Override // android.os.Handler
    public void handleMessage(Message message) {
        JuspayServices juspayServices;
        HyperFragment hyperFragment = this.browserFragment;
        if (hyperFragment != null && this.callBackFnName != null && (juspayServices = hyperFragment.getJuspayServices()) != null) {
            SdkTracker sdkTracker = juspayServices.getSdkTracker();
            try {
                JSONObject json = Utils.toJSON(message.getData());
                json.put("code", message.what);
                sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.GODEL_SERVICE_RESPONSE_HANDLER, "gsrh_handle_message", "Got response from the MPIN SDK: " + json.toString(2));
                if (this.browserFragment.getDuiInterface() != null) {
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.GODEL_SERVICE_RESPONSE_HANDLER, "gsrh_handle_message", "Sending response back to micro-app");
                    this.browserFragment.getDuiInterface().invokeCallbackInDUIWebview(this.callBackFnName, json.toString());
                } else {
                    sdkTracker.trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "error", Labels.System.MPIN_UTIL, "missing", "duiInterface");
                }
            } catch (Exception e2) {
                sdkTracker.trackAndLogException(TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.MPIN_UTIL, "Exception while trying to handle message", e2);
            }
        }
        this.browserFragment = null;
        this.callBackFnName = null;
    }
}
