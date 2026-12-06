package u1;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.os.Message;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.google.logging.type.LogSeverity;
import com.xiaomi.mipush.sdk.Constants;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.net.URL;
import java.net.URLConnection;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import javax.net.ssl.HttpsURLConnection;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import timber.log.Timber;

/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static <T> T a(T t2, String str) throws IllegalArgumentException {
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException(String.format("%s cannot be null", str));
    }

    public static String b(Map<String, ?> map) {
        if (map == null || map.isEmpty()) {
            return "";
        }
        Iterator it = new TreeMap(map).entrySet().iterator();
        StringBuilder sb = new StringBuilder();
        while (it.hasNext()) {
            Map.Entry entry = (Map.Entry) it.next();
            Object value = entry.getValue();
            sb.append((String) entry.getKey());
            sb.append("=");
            String strValueOf = String.valueOf(value);
            try {
                sb.append(URLEncoder.encode(strValueOf, "UTF-8").replace("+", "%20").replace("*", "%2A").replace("%7E", Constants.WAVE_SEPARATOR));
                if (it.hasNext()) {
                    sb.append("&");
                }
            } catch (UnsupportedEncodingException unused) {
                throw new IllegalArgumentException("Unable to URL encode:" + strValueOf);
            }
        }
        return sb.toString();
    }

    public static List<Object> c(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            Object objD = jSONArray.get(i);
            if (objD instanceof JSONArray) {
                objD = c((JSONArray) objD);
            } else if (objD instanceof JSONObject) {
                objD = d((JSONObject) objD);
            }
            arrayList.add(objD);
        }
        return arrayList;
    }

    public static Map<String, Object> d(JSONObject jSONObject) throws JSONException {
        TreeMap treeMap = new TreeMap();
        Iterator<String> itKeys = jSONObject.keys();
        while (itKeys.hasNext()) {
            String next = itKeys.next();
            Object objD = jSONObject.get(next);
            if (objD instanceof JSONArray) {
                objD = c((JSONArray) objD);
            } else if (objD instanceof JSONObject) {
                objD = d((JSONObject) objD);
            }
            treeMap.put(next, objD);
        }
        return treeMap;
    }

    public static HttpsURLConnection e(String str, String str2, Map<String, String> map) throws IOException {
        HttpsURLConnection httpsURLConnection = (HttpsURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
        httpsURLConnection.setRequestMethod(str2);
        httpsURLConnection.setDoOutput(true);
        httpsURLConnection.setUseCaches(false);
        httpsURLConnection.setRequestProperty("Connection", "close");
        httpsURLConnection.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
        httpsURLConnection.setRequestProperty("charset", "UTF-8");
        for (String str3 : map.keySet()) {
            httpsURLConnection.setRequestProperty(str3, map.get(str3));
        }
        return httpsURLConnection;
    }

    public static void f(Context context) throws IllegalArgumentException {
        a(context, "Context");
        if (!(context instanceof Activity)) {
            throw new IllegalArgumentException("Do not pass ApplicationContext. Pass activity context instead.");
        }
    }

    public static void g(String str) {
        try {
            h(str, "payUrl");
            URI uri = new URI(str);
            if ("amazonpay.amazon.in".equalsIgnoreCase(uri.getHost()) && "https".equalsIgnoreCase(uri.getScheme())) {
            } else {
                throw new IllegalArgumentException();
            }
        } catch (Exception unused) {
            throw new IllegalArgumentException(String.format("The supplied pay url (%s) is invalid", String.valueOf(str)));
        }
    }

    public static void h(String str, String str2) throws IllegalArgumentException {
        if (str == null || str.length() == 0) {
            throw new IllegalArgumentException(String.format("%s cannot be null or empty", str2));
        }
    }

    public static Message i(String str, String str2, Map<String, String> map) {
        Timber.d("HttpsClient:post url: %s", new Object[]{str});
        Timber.d("HttpsClient:post payload: %s", new Object[]{str2});
        Bundle bundle = new Bundle();
        try {
            HttpsURLConnection httpsURLConnectionE = e(str, "POST", map);
            httpsURLConnectionE.setRequestProperty("Content-Length", Integer.toString(str2.getBytes().length));
            DataOutputStream dataOutputStream = new DataOutputStream(httpsURLConnectionE.getOutputStream());
            dataOutputStream.write(str2.getBytes());
            dataOutputStream.flush();
            dataOutputStream.close();
            bundle.putInt("responseCode", httpsURLConnectionE.getResponseCode());
            Timber.d("HttpsClient:post response: %s", new Object[]{Integer.valueOf(httpsURLConnectionE.getResponseCode())});
        } catch (IOException e2) {
            Timber.w(e2, "IOException occurred while calling HttpsClient:post method", new Object[0]);
            bundle.putInt("responseCode", LogSeverity.ERROR_VALUE);
        }
        Message message = new Message();
        message.setData(bundle);
        return message;
    }
}
