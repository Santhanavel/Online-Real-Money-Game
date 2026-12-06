package in.juspay.hypersdk.core;

import android.util.Base64;
import android.webkit.JavascriptInterface;
import in.juspay.hypersdk.HyperFragment;
import in.juspay.mystique.DynamicUI;
import java.lang.reflect.InvocationTargetException;

/* JADX INFO: loaded from: classes3.dex */
public class AcsInterface {
    private static final String LOG_TAG = "AcsInterface";
    private HyperFragment browserFragment;
    private DynamicUI dui;
    private SdkTracker sdkTracker;

    public AcsInterface(HyperFragment hyperFragment, JuspayServices juspayServices) {
        this.browserFragment = hyperFragment;
        this.dui = juspayServices.getDynamicUI();
        this.sdkTracker = juspayServices.getSdkTracker();
    }

    private boolean isFunctionAllowedToInvoke(String str) {
        return str.matches("^[a-zA-Z0-9]*$");
    }

    @JavascriptInterface
    public void invoke(String str, String str2) {
        if (isFunctionAllowedToInvoke(str)) {
            String str3 = String.format("window[\"onEvent'\"]('%s',atob('%s'))", str, Base64.encodeToString(str2.getBytes(), 2));
            DynamicUI dynamicUI = this.dui;
            if (dynamicUI != null) {
                dynamicUI.addJsToWebView(str3);
            }
        }
    }

    @JavascriptInterface
    public void invoke(String str, String str2, String str3) {
        if (isFunctionAllowedToInvoke(str)) {
            String str4 = String.format("window[\"onEvent'\"]('%s',atob('%s'),'%s')", str, Base64.encodeToString(str2.getBytes(), 2), str3);
            DynamicUI dynamicUI = this.dui;
            if (dynamicUI != null) {
                dynamicUI.addJsToWebView(str4);
            }
        }
    }

    @JavascriptInterface
    public String invokeInDUIGatekeeper(String str) {
        Throwable th;
        SdkTracker sdkTracker;
        StringBuilder sb;
        try {
            return this.browserFragment.getDuiInterface() != null ? String.valueOf(this.browserFragment.getDuiInterface().getClass().getMethod(str, new Class[0]).invoke(this.browserFragment.getDuiInterface(), new Object[0])) : "";
        } catch (IllegalAccessException e2) {
            this.sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.USER, Labels.User.ACS_INTERFACE, "Trying to access a method which is inaccessible", e2);
            return "";
        } catch (NoSuchMethodException e3) {
            th = e3;
            sdkTracker = this.sdkTracker;
            sb = new StringBuilder();
            sb.append("Method ");
            sb.append(str);
            str = " Not found ";
            sb.append(str);
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.USER, Labels.User.ACS_INTERFACE, sb.toString(), th);
            return "";
        } catch (InvocationTargetException e4) {
            th = e4;
            sdkTracker = this.sdkTracker;
            sb = new StringBuilder();
            sb.append("Error while Invoking ");
            sb.append(str);
            sdkTracker.trackAndLogException(LOG_TAG, PaymentConstants.LogCategory.ACTION, PaymentConstants.SubCategory.Action.USER, Labels.User.ACS_INTERFACE, sb.toString(), th);
            return "";
        }
    }

    @JavascriptInterface
    public String invokeInDUIGatekeeper(String str, String str2) {
        Throwable th;
        SdkTracker sdkTracker;
        StringBuilder sb;
        String string;
        String str3;
        String str4;
        String str5;
        String str6;
        try {
            if (this.browserFragment.getDuiInterface() != null) {
                return String.valueOf(this.browserFragment.getDuiInterface().getClass().getMethod(str, String.class, String.class).invoke(this.browserFragment.getDuiInterface(), str2, ""));
            }
        } catch (IllegalAccessException e2) {
            th = e2;
            sdkTracker = this.sdkTracker;
            str3 = LOG_TAG;
            str4 = PaymentConstants.LogCategory.ACTION;
            str5 = PaymentConstants.SubCategory.Action.USER;
            str6 = Labels.User.ACS_INTERFACE;
            string = "Trying to access a method which is inaccessible";
            sdkTracker.trackAndLogException(str3, str4, str5, str6, string, th);
        } catch (NoSuchMethodException e3) {
            th = e3;
            sdkTracker = this.sdkTracker;
            sb = new StringBuilder();
            sb.append("Method ");
            sb.append(str);
            str = " Not found ";
            sb.append(str);
            string = sb.toString();
            str3 = LOG_TAG;
            str4 = PaymentConstants.LogCategory.ACTION;
            str5 = PaymentConstants.SubCategory.Action.USER;
            str6 = Labels.User.ACS_INTERFACE;
            sdkTracker.trackAndLogException(str3, str4, str5, str6, string, th);
        } catch (InvocationTargetException e4) {
            th = e4;
            sdkTracker = this.sdkTracker;
            sb = new StringBuilder();
            sb.append("Error while Invoking ");
            sb.append(str);
            string = sb.toString();
            str3 = LOG_TAG;
            str4 = PaymentConstants.LogCategory.ACTION;
            str5 = PaymentConstants.SubCategory.Action.USER;
            str6 = Labels.User.ACS_INTERFACE;
            sdkTracker.trackAndLogException(str3, str4, str5, str6, string, th);
        }
        return "";
    }
}
