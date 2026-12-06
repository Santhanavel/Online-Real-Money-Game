package com.appsflyer.internal;

import android.net.TrafficStats;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.ExpandableListView;
import com.appsflyer.AFLogger;
import com.appsflyer.deeplink.DeepLink;
import com.appsflyer.deeplink.DeepLinkResult;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import org.json.JSONException;

/* JADX INFO: loaded from: classes.dex */
@Deprecated
public class ao implements Runnable {
    private final co AFKeystoreWrapper;

    public ao() {
    }

    private static void AFInAppEventType(Map<String, String> map) {
        if (ab.AFInAppEventParameterName != null) {
            try {
                StringBuilder sb = new StringBuilder("Calling onAppOpenAttribution with:\n");
                sb.append(map.toString());
                AFLogger.afDebugLog(sb.toString());
                ab.AFInAppEventParameterName.onAppOpenAttribution(map);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }

    public static void valueOf(String str, DeepLinkResult.Error error) {
        if (i.AFInAppEventParameterName().AFInAppEventParameterName == null) {
            values(str);
        } else {
            AFLogger.afDebugLog("[DDL] Error occurred: ".concat(String.valueOf(str)));
            valueOf(new DeepLinkResult(null, error));
        }
    }

    public static void values(Map<String, String> map) {
        DeepLinkResult deepLinkResult;
        if (i.AFInAppEventParameterName().AFInAppEventParameterName == null) {
            AFInAppEventType(map);
            return;
        }
        try {
            try {
                DeepLink deepLinkValueOf = DeepLink.valueOf(map);
                deepLinkValueOf.AFInAppEventType.put("is_deferred", false);
                deepLinkResult = new DeepLinkResult(deepLinkValueOf, null);
            } catch (JSONException e2) {
                AFLogger.afErrorLog("[DDL] Error occurred", e2, true);
                deepLinkResult = new DeepLinkResult(null, DeepLinkResult.Error.UNEXPECTED);
            }
            valueOf(deepLinkResult);
        } catch (Throwable th) {
            valueOf(new DeepLinkResult(null, null));
            throw th;
        }
    }

    public HttpURLConnection AFInAppEventParameterName() {
        HttpURLConnection httpURLConnection;
        String strAFInAppEventParameterName = "";
        co coVar = this.AFKeystoreWrapper;
        String str = coVar.init;
        String string = k.valueOf((Map<String, ?>) coVar.AFInAppEventParameterName()).toString();
        boolean zAfRDLog = this.AFKeystoreWrapper.afRDLog();
        boolean zAfDebugLog = this.AFKeystoreWrapper.afDebugLog();
        boolean zAfInfoLog = this.AFKeystoreWrapper.afInfoLog();
        boolean zAFInAppEventType = this.AFKeystoreWrapper.AFInAppEventType();
        byte[] bytes = string.getBytes();
        HttpURLConnection httpURLConnection2 = null;
        if (zAfRDLog) {
            return null;
        }
        boolean z = false;
        try {
            URL url = new URL(str);
            if (zAfInfoLog) {
                aj.values().AFInAppEventParameterName(url.toString(), string);
                int length = string.getBytes("UTF-8").length;
                StringBuilder sb = new StringBuilder("call = ");
                sb.append(url);
                sb.append("; size = ");
                sb.append(length);
                sb.append(" byte");
                sb.append(length > 1 ? "s" : "");
                sb.append("; body = ");
                sb.append(string);
                ae.AFInAppEventParameterName(sb.toString());
            }
            TrafficStats.setThreadStatsTag("AppsFlyer".hashCode());
            httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(url.openConnection()));
            try {
                httpURLConnection.setReadTimeout(30000);
                httpURLConnection.setConnectTimeout(30000);
                httpURLConnection.setRequestMethod("POST");
                httpURLConnection.setDoInput(true);
                httpURLConnection.setDoOutput(true);
                httpURLConnection.setRequestProperty("Content-Type", zAFInAppEventType ? "application/octet-stream" : "application/json");
                OutputStream outputStream = httpURLConnection.getOutputStream();
                if (zAFInAppEventType) {
                    try {
                        try {
                            bytes = (byte[]) ((Class) b.AFInAppEventParameterName((char) ((KeyEvent.getMaxKeyCode() >> 16) + 842), 24 - (ViewConfiguration.getPressedStateDuration() >> 16), ExpandableListView.getPackedPositionType(0L) + 24)).getMethod("AFInAppEventParameterName", byte[].class).invoke(((Class) b.AFInAppEventParameterName((char) (843 - (ViewConfiguration.getGlobalActionKeyTimeout() > 0L ? 1 : (ViewConfiguration.getGlobalActionKeyTimeout() == 0L ? 0 : -1))), 24 - KeyEvent.keyCodeFromString(""), MotionEvent.axisFromString("") + 25)).getMethod("values", String.class).invoke(null, this.AFKeystoreWrapper.afDebugLog), bytes);
                        } catch (Throwable th) {
                            Throwable cause = th.getCause();
                            if (cause != null) {
                                throw cause;
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        Throwable cause2 = th2.getCause();
                        if (cause2 != null) {
                            throw cause2;
                        }
                        throw th2;
                    }
                }
                outputStream.write(bytes);
                outputStream.close();
                httpURLConnection.connect();
                int responseCode = httpURLConnection.getResponseCode();
                strAFInAppEventParameterName = zAfDebugLog ? ab.AFInAppEventParameterName(httpURLConnection) : "";
                if (zAfInfoLog) {
                    aj.values().AFKeystoreWrapper(url.toString(), responseCode, strAFInAppEventParameterName);
                }
                if (responseCode == 200) {
                    AFLogger.afInfoLog("Status 200 ok");
                } else {
                    z = true;
                }
            } catch (Throwable th3) {
                th = th3;
                httpURLConnection2 = httpURLConnection;
                AFLogger.afErrorLog("Error while calling ".concat(String.valueOf(str)), th);
                httpURLConnection = httpURLConnection2;
            }
        } catch (Throwable th4) {
            th = th4;
        }
        StringBuilder sb2 = new StringBuilder("Connection ");
        sb2.append(z ? "error" : "call succeeded");
        sb2.append(": ");
        sb2.append(strAFInAppEventParameterName);
        AFLogger.afInfoLog(sb2.toString());
        return httpURLConnection;
    }

    @Override // java.lang.Runnable
    public void run() {
        HttpURLConnection httpURLConnectionAFInAppEventParameterName = AFInAppEventParameterName();
        if (httpURLConnectionAFInAppEventParameterName != null) {
            httpURLConnectionAFInAppEventParameterName.disconnect();
        }
    }

    public ao(co coVar) {
        this.AFKeystoreWrapper = coVar;
    }

    static void valueOf(DeepLinkResult deepLinkResult) {
        if (i.AFInAppEventParameterName().AFInAppEventParameterName != null) {
            StringBuilder sb = new StringBuilder("[DDL] Calling onDeepLinking with:\n");
            sb.append(deepLinkResult.toString());
            AFLogger.afDebugLog(sb.toString());
            try {
                i.AFInAppEventParameterName().AFInAppEventParameterName.onDeepLinking(deepLinkResult);
                return;
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
                return;
            }
        }
        AFLogger.afDebugLog("[DDL] skipping, no callback registered");
    }

    private static void values(String str) {
        if (ab.AFInAppEventParameterName != null) {
            try {
                AFLogger.afDebugLog("Calling onAppOpenAttributionFailure with: ".concat(String.valueOf(str)));
                ab.AFInAppEventParameterName.onAttributionFailure(str);
            } catch (Throwable th) {
                AFLogger.afErrorLog(th.getLocalizedMessage(), th);
            }
        }
    }
}
