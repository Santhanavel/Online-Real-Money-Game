package com.appsflyer.internal;

import com.appsflyer.AFLogger;
import com.appsflyer.internal.components.network.http.exceptions.HttpException;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.xiaomi.mipush.sdk.Constants;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes.dex */
public final class bd {
    private final int values;

    public bd(int i) {
        this.values = i;
    }

    /* JADX WARN: Code duplicated, block: B:74:0x0225  */
    public final bl<String> AFInAppEventParameterName(aa aaVar) throws Throwable {
        long jCurrentTimeMillis = System.currentTimeMillis();
        HttpURLConnection httpURLConnection = null;
        BufferedOutputStream bufferedOutputStream = null;
        httpURLConnection = null;
        try {
            byte[] bArrValues = aaVar.values();
            StringBuilder sb = new StringBuilder();
            sb.append(aaVar.AFInAppEventType);
            sb.append(Constants.COLON_SEPARATOR);
            sb.append(aaVar.AFKeystoreWrapper);
            StringBuilder sb2 = new StringBuilder(sb.toString());
            byte[] bArrValues2 = aaVar.values();
            if (bArrValues2 != null) {
                String str = aaVar.AFInAppEventType() ? "<encrypted>" : new String(bArrValues2);
                sb2.append("\n payload: ");
                sb2.append(str);
            }
            for (Map.Entry<String, String> entry : aaVar.valueOf.entrySet()) {
                sb2.append("\n ");
                sb2.append(entry.getKey());
                sb2.append(": ");
                sb2.append(entry.getValue());
            }
            StringBuilder sb3 = new StringBuilder("HTTP: [");
            sb3.append(aaVar.hashCode());
            sb3.append("] ");
            sb3.append((Object) sb2);
            AFLogger.afDebugLog(sb3.toString());
            HttpURLConnection httpURLConnection2 = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(aaVar.AFKeystoreWrapper).openConnection()));
            try {
                httpURLConnection2.setRequestMethod(aaVar.AFInAppEventType);
                if (aaVar.valueOf()) {
                    httpURLConnection2.setUseCaches(false);
                }
                if (!aaVar.AFKeystoreWrapper()) {
                    httpURLConnection2.setInstanceFollowRedirects(false);
                }
                try {
                    int i = this.values;
                    int i2 = aaVar.afDebugLog;
                    if (i2 != -1) {
                        i = i2;
                    }
                    httpURLConnection2.setConnectTimeout(i);
                    httpURLConnection2.setReadTimeout(i);
                    httpURLConnection2.addRequestProperty("Content-Type", aaVar.AFInAppEventType() ? "application/octet-stream" : "application/json");
                    for (Map.Entry<String, String> entry2 : aaVar.valueOf.entrySet()) {
                        httpURLConnection2.setRequestProperty(entry2.getKey(), entry2.getValue());
                    }
                    if (bArrValues != null) {
                        httpURLConnection2.setDoOutput(true);
                        StringBuilder sb4 = new StringBuilder();
                        sb4.append(bArrValues.length);
                        httpURLConnection2.setRequestProperty("Content-Length", sb4.toString());
                        try {
                            BufferedOutputStream bufferedOutputStream2 = new BufferedOutputStream(httpURLConnection2.getOutputStream());
                            try {
                                bufferedOutputStream2.write(bArrValues);
                                bufferedOutputStream2.close();
                            } catch (Throwable th) {
                                th = th;
                                bufferedOutputStream = bufferedOutputStream2;
                                if (bufferedOutputStream != null) {
                                    bufferedOutputStream.close();
                                }
                                throw th;
                            }
                        } catch (Throwable th2) {
                            th = th2;
                        }
                    }
                    boolean z = httpURLConnection2.getResponseCode() / 100 == 2;
                    String strAFInAppEventParameterName = aaVar.AFInAppEventParameterName() ? AFInAppEventParameterName(httpURLConnection2, z) : "";
                    be beVar = new be(System.currentTimeMillis() - jCurrentTimeMillis);
                    StringBuilder sb5 = new StringBuilder("response code:");
                    sb5.append(httpURLConnection2.getResponseCode());
                    sb5.append(" ");
                    sb5.append(httpURLConnection2.getResponseMessage());
                    sb5.append("\n body:");
                    sb5.append(strAFInAppEventParameterName);
                    sb5.append("\n took ");
                    sb5.append(beVar.AFInAppEventParameterName);
                    sb5.append("ms");
                    String string = sb5.toString();
                    StringBuilder sb6 = new StringBuilder("HTTP: [");
                    sb6.append(aaVar.hashCode());
                    sb6.append("] ");
                    sb6.append(string);
                    AFLogger.afDebugLog(sb6.toString());
                    HashMap map = new HashMap(httpURLConnection2.getHeaderFields());
                    map.remove(null);
                    bl<String> blVar = new bl<>(strAFInAppEventParameterName, httpURLConnection2.getResponseCode(), z, map, beVar);
                    if (httpURLConnection2 != null) {
                        httpURLConnection2.disconnect();
                    }
                    return blVar;
                } catch (Exception e2) {
                    e = e2;
                    httpURLConnection = httpURLConnection2;
                    try {
                        be beVar2 = new be(System.currentTimeMillis() - jCurrentTimeMillis);
                        StringBuilder sb7 = new StringBuilder("error: ");
                        sb7.append(e);
                        sb7.append("\n took ");
                        sb7.append(beVar2.AFInAppEventParameterName);
                        sb7.append("ms");
                        String string2 = sb7.toString();
                        StringBuilder sb8 = new StringBuilder("HTTP: [");
                        sb8.append(aaVar.hashCode());
                        sb8.append("] ");
                        sb8.append(string2);
                        AFLogger.afErrorLog(sb8.toString(), e);
                        throw new HttpException(e, beVar2);
                    } catch (Throwable th3) {
                        th = th3;
                        if (httpURLConnection != null) {
                            httpURLConnection.disconnect();
                        }
                        throw th;
                    }
                } catch (Throwable th4) {
                    th = th4;
                    httpURLConnection = httpURLConnection2;
                    if (httpURLConnection != null) {
                        httpURLConnection.disconnect();
                    }
                    throw th;
                }
            } catch (Exception e3) {
                e = e3;
            } catch (Throwable th5) {
                th = th5;
            }
        } catch (Exception e4) {
            e = e4;
        } catch (Throwable th6) {
            th = th6;
        }
    }

    private static String AFInAppEventParameterName(HttpURLConnection httpURLConnection, boolean z) throws Throwable {
        BufferedReader bufferedReader;
        InputStream errorStream;
        InputStreamReader inputStreamReader = null;
        try {
            if (z) {
                errorStream = httpURLConnection.getInputStream();
            } else {
                errorStream = httpURLConnection.getErrorStream();
            }
            if (errorStream == null) {
                return "";
            }
            StringBuilder sb = new StringBuilder();
            InputStreamReader inputStreamReader2 = new InputStreamReader(errorStream);
            try {
                BufferedReader bufferedReader2 = new BufferedReader(inputStreamReader2);
                boolean z2 = true;
                while (true) {
                    try {
                        String line = bufferedReader2.readLine();
                        if (line != null) {
                            if (!z2) {
                                sb.append('\n');
                            }
                            sb.append(line);
                            z2 = false;
                        } else {
                            String string = sb.toString();
                            inputStreamReader2.close();
                            bufferedReader2.close();
                            return string;
                        }
                    } catch (Throwable th) {
                        inputStreamReader = inputStreamReader2;
                        bufferedReader = bufferedReader2;
                        th = th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
                inputStreamReader = inputStreamReader2;
            }
        } catch (Throwable th3) {
            th = th3;
            bufferedReader = null;
        }
        if (inputStreamReader != null) {
            inputStreamReader.close();
        }
        if (bufferedReader != null) {
            bufferedReader.close();
        }
        throw th;
    }
}
