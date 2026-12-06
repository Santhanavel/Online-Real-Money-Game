package in.juspay.hypersdk.ui;

import android.content.Intent;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebViewClient;
import in.juspay.hypersdk.core.JuspayCallback;
import in.juspay.hypersdk.core.MerchantViewType;
import in.juspay.hypersdk.data.JuspayResponseHandler;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public abstract class HyperPaymentsCallbackAdapter implements JuspayCallback, HyperPaymentsCallback {
    public static <T extends HyperPaymentsCallback & JuspayCallback> HyperPaymentsCallbackAdapter createDelegate(final T t2) {
        return new HyperPaymentsCallbackAdapter() { // from class: in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter.4
            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public WebViewClient createJuspaySafeWebViewClient() {
                return t2.createJuspaySafeWebViewClient();
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public View getMerchantView(ViewGroup viewGroup, MerchantViewType merchantViewType) {
                return t2.getMerchantView(viewGroup, merchantViewType);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onEvent(JSONObject jSONObject, JuspayResponseHandler juspayResponseHandler) {
                t2.onEvent(jSONObject, juspayResponseHandler);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.core.JuspayCallback
            public void onResult(int i, int i2, Intent intent) {
                ((JuspayCallback) t2).onResult(i, i2, intent);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onStartWaitingDialogCreated(View view) {
                t2.onStartWaitingDialogCreated(view);
            }
        };
    }

    public static HyperPaymentsCallbackAdapter createHyperDelegate(final HyperPaymentsCallback hyperPaymentsCallback) {
        return new HyperPaymentsCallbackAdapter() { // from class: in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter.1
            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public WebViewClient createJuspaySafeWebViewClient() {
                return hyperPaymentsCallback.createJuspaySafeWebViewClient();
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public View getMerchantView(ViewGroup viewGroup, MerchantViewType merchantViewType) {
                return hyperPaymentsCallback.getMerchantView(viewGroup, merchantViewType);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onEvent(JSONObject jSONObject, JuspayResponseHandler juspayResponseHandler) {
                hyperPaymentsCallback.onEvent(jSONObject, juspayResponseHandler);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onStartWaitingDialogCreated(View view) {
                hyperPaymentsCallback.onStartWaitingDialogCreated(view);
            }
        };
    }

    public static HyperPaymentsCallbackAdapter createJuspayDelegate(final JuspayCallback juspayCallback) {
        return new HyperPaymentsCallbackAdapter() { // from class: in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter.2
            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onEvent(JSONObject jSONObject, JuspayResponseHandler juspayResponseHandler) {
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.core.JuspayCallback
            public void onResult(int i, int i2, Intent intent) {
                juspayCallback.onResult(i, i2, intent);
            }
        };
    }

    @Deprecated
    public static HyperPaymentsCallbackAdapter createJuspayPaymentsDelegate(final JuspayPaymentsCallback juspayPaymentsCallback) {
        return new HyperPaymentsCallbackAdapter() { // from class: in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter.3
            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public View getMerchantView(ViewGroup viewGroup, MerchantViewType merchantViewType) {
                return juspayPaymentsCallback.getMerchantView(viewGroup, merchantViewType);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onEvent(JSONObject jSONObject, JuspayResponseHandler juspayResponseHandler) {
                juspayPaymentsCallback.onEvent(jSONObject.toString(), juspayResponseHandler);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.core.JuspayCallback
            public void onResult(int i, int i2, Intent intent) {
                juspayPaymentsCallback.onResult(i, i2, intent);
            }

            @Override // in.juspay.hypersdk.ui.HyperPaymentsCallbackAdapter, in.juspay.hypersdk.ui.HyperPaymentsCallback
            public void onStartWaitingDialogCreated(View view) {
                juspayPaymentsCallback.onStartWaitingDialogCreated(view);
            }
        };
    }

    @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
    public WebViewClient createJuspaySafeWebViewClient() {
        return null;
    }

    @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
    public View getMerchantView(ViewGroup viewGroup, MerchantViewType merchantViewType) {
        return null;
    }

    @Override // in.juspay.hypersdk.core.JuspayCallback
    public void onResult(int i, int i2, Intent intent) {
    }

    @Override // in.juspay.hypersdk.ui.HyperPaymentsCallback
    public void onStartWaitingDialogCreated(View view) {
    }
}
