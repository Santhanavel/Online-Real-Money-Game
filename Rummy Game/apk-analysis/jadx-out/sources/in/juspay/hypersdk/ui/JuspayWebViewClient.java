package in.juspay.hypersdk.ui;

import android.annotation.TargetApi;
import android.content.Intent;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.CookieSyncManager;
import android.webkit.HttpAuthHandler;
import android.webkit.RenderProcessGoneDetail;
import android.webkit.SafeBrowsingResponse;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.annotation.Keep;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.core.JuspayLogger;
import in.juspay.hypersdk.core.JuspayServices;
import in.juspay.hypersdk.core.Labels;
import in.juspay.hypersdk.core.PaymentConstants;
import in.juspay.hypersdk.core.PaymentUtils;
import in.juspay.hypersdk.core.SdkTracker;
import in.juspay.hypersdk.data.PaymentSessionInfo;
import in.juspay.hypersdk.security.EncryptionHelper;
import in.juspay.hypersdk.services.FileProviderService;
import java.util.List;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class JuspayWebViewClient extends WebViewClient {
    private static final String LOG_TAG = JuspayWebViewClient.class.getName();
    private HyperFragment browserFragment;
    private WebViewClient delegate;
    private JuspayWebView juspayWebView;
    public String latestStartUrl;

    @Keep
    private JuspayWebViewClient() {
    }

    public JuspayWebViewClient(HyperFragment hyperFragment, JuspayWebView juspayWebView) {
        this.browserFragment = hyperFragment;
        this.juspayWebView = juspayWebView;
        if (hyperFragment.getJuspayCallback() instanceof HyperPaymentsCallback) {
            this.delegate = ((HyperPaymentsCallback) hyperFragment.getJuspayCallback()).createJuspaySafeWebViewClient();
        }
    }

    private void insertACS() {
        JuspayServices juspayServices = this.browserFragment.getJuspayServices();
        FileProviderService fileProviderService = juspayServices.getFileProviderService();
        PaymentSessionInfo paymentSessionInfo = this.browserFragment.getPaymentSessionInfo();
        if (!paymentSessionInfo.isGodelDisabled() && this.browserFragment.getConfig() != null) {
            if (this.browserFragment.getDuiInterface() != null) {
                this.browserFragment.getDuiInterface().setSessionAttribute(PaymentConstants.Category.CONFIG, this.browserFragment.getConfig().toString());
            }
            String str = "window.juspayContext = {}; juspayContext['web_lab_rules'] = " + this.browserFragment.getConfig().getJSONObject("weblab").toString();
            JuspayWebView juspayWebView = this.juspayWebView;
            if (juspayWebView != null) {
                juspayWebView.addJsToWebView(str);
            }
        }
        if (paymentSessionInfo.isGodelDisabled() || this.juspayWebView == null) {
            juspayServices.sdkDebug(LOG_TAG, "disabling_insertion_of_java_script_since_jb_is_disabled");
            return;
        }
        String fromFile = fileProviderService.readFromFile(juspayServices.getContext(), PaymentConstants.ACS);
        this.juspayWebView.addJsToWebView(fromFile);
        juspayServices.sdkDebug(LOG_TAG, "Tracking weblab rules in acs");
        this.juspayWebView.addJsToWebView("__juspay.trackWebLabRules();");
        if (paymentSessionInfo.getAcsJsHash() == null) {
            paymentSessionInfo.setAcsJsHash(EncryptionHelper.md5(fromFile));
            juspayServices.getSdkTracker().trackAction(PaymentConstants.SubCategory.Action.SYSTEM, "info", Labels.System.JUSPAY_WEBVIEW_CLIENT, "hash_of_inserted_acs_min_script", paymentSessionInfo.getAcsJsHash());
        }
    }

    @Override // android.webkit.WebViewClient
    public void doUpdateVisitedHistory(WebView webView, String str, boolean z) {
        super.doUpdateVisitedHistory(webView, str, z);
    }

    @Override // android.webkit.WebViewClient
    public void onFormResubmission(WebView webView, Message message, Message message2) {
        super.onFormResubmission(webView, message, message2);
    }

    @Override // android.webkit.WebViewClient
    public void onLoadResource(WebView webView, String str) {
        super.onLoadResource(webView, str);
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onLoadResource(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageCommitVisible(WebView webView, String str) {
        super.onPageCommitVisible(webView, str);
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onPageCommitVisible(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageFinished(WebView webView, String str) {
        super.onPageFinished(webView, str);
        JuspayServices juspayServices = this.browserFragment.getJuspayServices();
        try {
            if (this.browserFragment.isDuiLoaded()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PaymentConstants.URL, str);
                jSONObject.put("title", webView.getTitle());
                if (this.browserFragment.getAcsInterface() != null) {
                    this.browserFragment.getAcsInterface().invoke("onPageFinished", jSONObject.toString());
                }
            }
            CookieSyncManager.getInstance().sync();
            insertACS();
        } catch (JSONException e2) {
            juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JUSPAY_WEBVIEW_CLIENT, "Exception while creating ACS onPageFinished event", e2);
        }
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onPageFinished(webView, str);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onPageStarted(WebView webView, String str, Bitmap bitmap) {
        super.onPageStarted(webView, str, bitmap);
        JuspayServices juspayServices = this.browserFragment.getJuspayServices();
        SdkTracker sdkTracker = juspayServices.getSdkTracker();
        PaymentUtils.isRupaySupportedAdded = false;
        if (this.browserFragment.isDuiLoaded()) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put(PaymentConstants.URL, str);
            } catch (JSONException e2) {
                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JUSPAY_WEBVIEW_CLIENT, "Exception while creating ACS onPageStarted event", e2);
            }
            if (this.browserFragment.getAcsInterface() != null) {
                this.browserFragment.getAcsInterface().invoke("onPageStarted", jSONObject.toString());
            }
        }
        this.latestStartUrl = str;
        juspayServices.getSessionInfo().set("currentUrl", str);
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onPageStarted(webView, str, bitmap);
        }
        try {
            List<String> allowedDeeplinkPackages = this.browserFragment.getAllowedDeeplinkPackages();
            if (allowedDeeplinkPackages.size() == 0) {
                return;
            }
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            List<ResolveInfo> listQueryIntentActivities = this.browserFragment.requireActivity().getPackageManager().queryIntentActivities(intent, 65536);
            if (listQueryIntentActivities == null) {
                return;
            }
            String str2 = null;
            for (ResolveInfo resolveInfo : listQueryIntentActivities) {
                JuspayLogger.d(LOG_TAG, resolveInfo.activityInfo.packageName);
                if (str2 == null && allowedDeeplinkPackages.contains(resolveInfo.activityInfo.packageName)) {
                    str2 = resolveInfo.activityInfo.packageName;
                }
            }
            if (str2 == null && listQueryIntentActivities.size() > 1) {
                JuspayLogger.e(LOG_TAG, "Too many activities");
                return;
            }
            if (listQueryIntentActivities.size() != 0 && allowedDeeplinkPackages.contains(listQueryIntentActivities.get(0).activityInfo.packageName)) {
                intent.setPackage(str2);
                this.browserFragment.startActivity(intent);
                this.browserFragment.getJuspayServices().getDynamicUI().addJsToWebView("if (window.onDeepLinkUrlAppOpen != null) { window.onDeepLinkUrlAppOpen('{}'); }");
            }
        } catch (Exception e3) {
            sdkTracker.trackException(PaymentConstants.Category.GODEL, PaymentConstants.SubCategory.ApiCall.SDK, Labels.SDK.WEBVIEW_CLIENT, "Exception when trying to launch deeplink activity for " + str, e3);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedClientCertRequest(WebView webView, ClientCertRequest clientCertRequest) {
        super.onReceivedClientCertRequest(webView, clientCertRequest);
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedError(WebView webView, int i, String str, String str2) {
        super.onReceivedError(webView, i, str, str2);
        JuspayServices juspayServices = this.browserFragment.getJuspayServices();
        try {
            if (this.browserFragment.isDuiLoaded()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PaymentConstants.URL, webView.getUrl());
                jSONObject.put("title", webView.getTitle());
                jSONObject.put("statusCode", i);
                if (this.browserFragment.getAcsInterface() != null) {
                    this.browserFragment.getAcsInterface().invoke("onReceivedError", jSONObject.toString());
                }
                insertACS();
            }
        } catch (JSONException e2) {
            juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JUSPAY_WEBVIEW_CLIENT, "Exception while creating ACS onReceivedError event", e2);
        }
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, i, str, str2);
        }
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedError(WebView webView, WebResourceRequest webResourceRequest, WebResourceError webResourceError) {
        super.onReceivedError(webView, webResourceRequest, webResourceError);
        JuspayServices juspayServices = this.browserFragment.getJuspayServices();
        try {
            if (this.browserFragment.isDuiLoaded()) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(PaymentConstants.URL, webView.getUrl());
                jSONObject.put("title", webView.getTitle());
                jSONObject.put("statusCode", webResourceError.getErrorCode());
                if (this.browserFragment.getAcsInterface() != null) {
                    this.browserFragment.getAcsInterface().invoke("onReceivedError", jSONObject.toString());
                }
                insertACS();
                CookieSyncManager.getInstance().sync();
            }
        } catch (JSONException e2) {
            juspayServices.getSdkTracker().trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JUSPAY_WEBVIEW_CLIENT, "Exception while creating ACS onReceivedError event", e2);
        }
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onReceivedError(webView, webResourceRequest, webResourceError);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedHttpAuthRequest(WebView webView, HttpAuthHandler httpAuthHandler, String str, String str2) {
        super.onReceivedHttpAuthRequest(webView, httpAuthHandler, str, str2);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(23)
    public void onReceivedHttpError(WebView webView, WebResourceRequest webResourceRequest, WebResourceResponse webResourceResponse) {
        super.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onReceivedHttpError(webView, webResourceRequest, webResourceResponse);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onReceivedLoginRequest(WebView webView, String str, String str2, String str3) {
        super.onReceivedLoginRequest(webView, str, str2, str3);
    }

    @Override // android.webkit.WebViewClient
    public boolean onRenderProcessGone(WebView webView, RenderProcessGoneDetail renderProcessGoneDetail) {
        return this.delegate != null ? onRenderProcessGone(webView, renderProcessGoneDetail) : super.onRenderProcessGone(webView, renderProcessGoneDetail);
    }

    @Override // android.webkit.WebViewClient
    public void onSafeBrowsingHit(WebView webView, WebResourceRequest webResourceRequest, int i, SafeBrowsingResponse safeBrowsingResponse) {
        super.onSafeBrowsingHit(webView, webResourceRequest, i, safeBrowsingResponse);
    }

    @Override // android.webkit.WebViewClient
    public void onScaleChanged(WebView webView, float f, float f3) {
        super.onScaleChanged(webView, f, f3);
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onScaleChanged(webView, f, f3);
        }
    }

    @Override // android.webkit.WebViewClient
    @Deprecated
    public void onTooManyRedirects(WebView webView, Message message, Message message2) {
        super.onTooManyRedirects(webView, message, message2);
        WebViewClient webViewClient = this.delegate;
        if (webViewClient != null) {
            webViewClient.onTooManyRedirects(webView, message, message2);
        }
    }

    @Override // android.webkit.WebViewClient
    public void onUnhandledKeyEvent(WebView webView, KeyEvent keyEvent) {
        super.onUnhandledKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    @TargetApi(21)
    public WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
        WebResourceResponse webResourceResponseShouldInterceptRequest = PaymentUtils.shouldInterceptRequest(webView, webResourceRequest, this.browserFragment);
        WebViewClient webViewClient = this.delegate;
        return (webViewClient == null || webResourceResponseShouldInterceptRequest != null) ? webResourceResponseShouldInterceptRequest : webViewClient.shouldInterceptRequest(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public WebResourceResponse shouldInterceptRequest(WebView webView, String str) {
        WebResourceResponse webResourceResponseShouldInterceptRequest = PaymentUtils.shouldInterceptRequest(webView, str, this.browserFragment);
        WebViewClient webViewClient = this.delegate;
        return (webViewClient == null || webResourceResponseShouldInterceptRequest != null) ? webResourceResponseShouldInterceptRequest : webViewClient.shouldInterceptRequest(webView, str);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideKeyEvent(WebView webView, KeyEvent keyEvent) {
        return super.shouldOverrideKeyEvent(webView, keyEvent);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
        WebViewClient webViewClient = this.delegate;
        return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, webResourceRequest) : super.shouldOverrideUrlLoading(webView, webResourceRequest);
    }

    @Override // android.webkit.WebViewClient
    public boolean shouldOverrideUrlLoading(WebView webView, String str) {
        WebViewClient webViewClient = this.delegate;
        return webViewClient != null ? webViewClient.shouldOverrideUrlLoading(webView, str) : super.shouldOverrideUrlLoading(webView, str);
    }
}
