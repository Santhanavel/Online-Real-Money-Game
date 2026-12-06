package in.juspay.hypersdk.core;

import android.os.AsyncTask;
import android.util.Base64;
import android.webkit.JavascriptInterface;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.hypersdk.utils.Utils;
import in.juspay.hypersdk.utils.network.JuspayHttpResponse;
import in.juspay.hypersdk.utils.network.NetUtils;
import in.juspay.mystique.DynamicUI;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class HyperJsInterface extends JsInterface {
    private static final String LOG_TAG = "HyperJsInterface";
    private final HyperFragment fragment;
    private final JuspayServices juspayServices;

    private static class ApiCallTask extends AsyncTask<Void, Void, JuspayHttpResponse> {
        private String callback;
        private String data;
        private String headers;
        private boolean isSSLPinned;
        private JuspayServices juspayServices;
        private String method;
        private String url;

        private ApiCallTask(String str, String str2, String str3, String str4, boolean z, String str5, JuspayServices juspayServices) {
            this.method = str;
            this.url = str2;
            this.data = str3;
            this.headers = str4;
            this.isSSLPinned = z;
            this.callback = str5;
            this.juspayServices = juspayServices;
        }

        private HashMap<String, String> toMap(String str) {
            HashMap<String, String> map = new HashMap<>();
            try {
                JSONObject jSONObject = new JSONObject(str);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    map.put(next, jSONObject.getString(next));
                }
                return map;
            } catch (JSONException unused) {
                this.juspayServices.sdkDebug(HyperJsInterface.LOG_TAG, "Not a json string. Passing as such");
                return null;
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public JuspayHttpResponse doInBackground(Void... voidArr) {
            try {
                NetUtils netUtils = new NetUtils(0, 0, this.isSSLPinned);
                HashMap<String, String> map = toMap(this.headers);
                HashMap<String, String> map2 = toMap(this.data);
                if ("GET".equals(this.method)) {
                    return new JuspayHttpResponse(netUtils.doGet(this.url, map, map2));
                }
                if ("POST".equals(this.method)) {
                    return map2 == null ? new JuspayHttpResponse(netUtils.postUrl(new URL(this.url), map, this.data)) : new JuspayHttpResponse(netUtils.postUrl(new URL(this.url), map, map2));
                }
                return null;
            } catch (Exception e2) {
                return new JuspayHttpResponse(-1, e2.getLocalizedMessage().getBytes(), null);
            }
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // android.os.AsyncTask
        public void onPostExecute(JuspayHttpResponse juspayHttpResponse) {
            String str;
            super.onPostExecute(juspayHttpResponse);
            DynamicUI dynamicUI = this.juspayServices.getDynamicUI();
            if (juspayHttpResponse != null) {
                JuspayLogger.e(HyperJsInterface.LOG_TAG, "Please check if HTTP method (GET, POST, ..) is supported");
                if (juspayHttpResponse.responseCode == -1) {
                    String strEncodeToString = Base64.encodeToString("{}".getBytes(), 2);
                    JuspayLogger.d("Response inserted: ", strEncodeToString + " " + juspayHttpResponse.responseCode);
                    str = String.format("window.callUICallback('%s','%s','%s','%s','%s');", this.callback, "failure", strEncodeToString, Integer.valueOf(juspayHttpResponse.responseCode), new String(Base64.encode(this.url.getBytes(), 2)));
                    if (dynamicUI == null) {
                        return;
                    }
                } else {
                    String strEncodeToString2 = juspayHttpResponse.responsePayload == null ? "" : Base64.encodeToString(new String(juspayHttpResponse.responsePayload).getBytes(), 2);
                    JuspayServices juspayServices = this.juspayServices;
                    StringBuilder sb = new StringBuilder();
                    sb.append(strEncodeToString2);
                    sb.append(" ");
                    byte[] bArr = juspayHttpResponse.responsePayload;
                    if (bArr == null) {
                        bArr = new byte[0];
                    }
                    sb.append(new String(bArr));
                    juspayServices.sdkDebug("Response inserted: ", sb.toString());
                    str = String.format("window.callUICallback('%s','%s','%s','%s','%s');", this.callback, "success", strEncodeToString2, Integer.valueOf(juspayHttpResponse.responseCode), new String(Base64.encode(this.url.getBytes(), 2)));
                    if (dynamicUI == null) {
                        return;
                    }
                }
            } else {
                str = String.format("window.callUICallback('%s','%s','%s','%s','%s');", this.callback, "failure", Base64.encodeToString("{}".getBytes(), 2), -1, new String(Base64.encode(this.url.getBytes(), 2)));
                if (dynamicUI == null) {
                    return;
                }
            }
            dynamicUI.addJsToWebView(str);
        }
    }

    public HyperJsInterface(JuspayServices juspayServices, HyperFragment hyperFragment) {
        super(juspayServices);
        this.juspayServices = juspayServices;
        this.fragment = hyperFragment;
    }

    @JavascriptInterface
    public String checkPermission(String[] strArr) {
        JSONObject jSONObject = new JSONObject();
        SdkTracker sdkTracker = this.juspayServices.getSdkTracker();
        for (String str : strArr) {
            try {
                jSONObject.put(str, Utils.checkIfGranted(this.juspayServices, str));
            } catch (JSONException e2) {
                sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.SYSTEM, Labels.System.JBRIDGE, "Caught this exception while setting in JSON: ", e2);
            }
        }
        return jSONObject.toString();
    }

    @JavascriptInterface
    public void downloadApps(String str) {
        JuspayLogger.e(LOG_TAG, "Method downloadApps() has empty body");
    }

    @JavascriptInterface
    public void exitApp(int i, String str) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.exitApp(i, str);
        }
    }

    @JavascriptInterface
    public void hideKeyboard() {
        JuspayLogger.e(LOG_TAG, "Method hideKeyboard() has empty body");
    }

    @JavascriptInterface
    public void invokeFnInDUIWebview(String str) {
        DynamicUI dynamicUI = this.juspayServices.getDynamicUI();
        if (dynamicUI != null) {
            dynamicUI.addJsToWebView(str);
        }
    }

    @JavascriptInterface
    public void onRequestPermissionsResult(int i, String[] strArr, int[] iArr) {
        JuspayLogger.e(LOG_TAG, "Please override onRequestPermissionsResult");
    }

    @JavascriptInterface
    public void requestPermission(String[] strArr, String str) {
        HyperFragment hyperFragment = this.fragment;
        if (hyperFragment != null) {
            hyperFragment.requestPermissionsCheckingAllowed(strArr, Integer.parseInt(str));
        }
    }

    @JavascriptInterface
    public void setClickFeedback(String str) {
        JuspayLogger.e(LOG_TAG, "Method setClickFeedback(String) has empty body");
    }
}
