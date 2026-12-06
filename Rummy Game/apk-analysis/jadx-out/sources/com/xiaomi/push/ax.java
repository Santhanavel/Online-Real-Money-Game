package com.xiaomi.push;

import android.app.ActivityManager;
import android.content.Context;
import android.content.pm.PackageInfo;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.os.Process;
import android.text.TextUtils;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.mipush.sdk.Constants;
import in.juspay.hypersdk.core.Labels;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.UnsupportedEncodingException;
import java.net.URL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class ax {
    protected static Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static a f111a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private static ax f112a;
    private static String c;
    private static String d;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f114a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private aw f115a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected b f116a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f117a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected final Map<String, au> f118a;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final long f119b;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private String f120b;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private long f121c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected static final Map<String, at> f5358b = new HashMap();

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    protected static boolean f113a = false;

    public interface a {
        ax a(Context context, aw awVar, b bVar, String str);
    }

    public interface b {
        String a(String str);
    }

    protected ax(Context context, aw awVar, b bVar, String str) {
        this(context, awVar, bVar, str, null, null);
    }

    protected ax(Context context, aw awVar, b bVar, String str, String str2, String str3) {
        this.f118a = new HashMap();
        this.f117a = "0";
        this.f114a = 0L;
        this.f119b = 15L;
        this.f121c = 0L;
        this.f120b = "isp_prov_city_country_ip";
        this.f116a = bVar;
        this.f115a = awVar == null ? new ay(this) : awVar;
        this.f117a = str;
        c = str2 == null ? context.getPackageName() : str2;
        d = str3 == null ? e() : str3;
    }

    public static synchronized ax a() {
        if (f112a == null) {
            throw new IllegalStateException("the host manager is not initialized yet.");
        }
        return f112a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    static String m108a() {
        NetworkInfo activeNetworkInfo;
        Context context = a;
        if (context == null) {
            return "unknown";
        }
        try {
            ConnectivityManager connectivityManager = (ConnectivityManager) context.getSystemService("connectivity");
            if (connectivityManager == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null) {
                return "unknown";
            }
            if (activeNetworkInfo.getType() == 1) {
                return "WIFI-UNKNOWN";
            }
            return activeNetworkInfo.getTypeName() + Constants.ACCEPT_TIME_SEPARATOR_SERVER + activeNetworkInfo.getSubtypeName();
        } catch (Throwable unused) {
            return "unknown";
        }
    }

    static String a(String str) {
        try {
            int length = str.length();
            byte[] bytes = str.getBytes("UTF-8");
            for (int i = 0; i < bytes.length; i++) {
                byte b2 = bytes[i];
                int i2 = b2 & 240;
                if (i2 != 240) {
                    bytes[i] = (byte) (((b2 & 15) ^ ((byte) (((b2 >> 4) + length) & 15))) | i2);
                }
            }
            return new String(bytes);
        } catch (UnsupportedEncodingException unused) {
            return str;
        }
    }

    private ArrayList<at> a(ArrayList<String> arrayList) {
        JSONObject jSONObject;
        m117d();
        synchronized (this.f118a) {
            m113a();
            for (String str : this.f118a.keySet()) {
                if (!arrayList.contains(str)) {
                    arrayList.add(str);
                }
            }
        }
        synchronized (f5358b) {
            for (Object obj : f5358b.values().toArray()) {
                at atVar = (at) obj;
                if (!atVar.b()) {
                    f5358b.remove(atVar.f108b);
                }
            }
        }
        if (!arrayList.contains(b())) {
            arrayList.add(b());
        }
        ArrayList<at> arrayList2 = new ArrayList<>(arrayList.size());
        for (int i = 0; i < arrayList.size(); i++) {
            arrayList2.add(null);
        }
        try {
            String str2 = al.d(a) ? "wifi" : "wap";
            String strA = a(arrayList, str2, this.f117a, true);
            if (!TextUtils.isEmpty(strA)) {
                JSONObject jSONObject2 = new JSONObject(strA);
                com.xiaomi.channel.commonutils.logger.b.b(strA);
                if ("OK".equalsIgnoreCase(jSONObject2.getString("S"))) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("R");
                    String string = jSONObject3.getString("province");
                    String string2 = jSONObject3.getString("city");
                    String string3 = jSONObject3.getString("isp");
                    String string4 = jSONObject3.getString("ip");
                    String string5 = jSONObject3.getString("country");
                    JSONObject jSONObject4 = jSONObject3.getJSONObject(str2);
                    com.xiaomi.channel.commonutils.logger.b.c("get bucket: net=" + string3 + ", hosts=" + jSONObject4.toString());
                    int i2 = 0;
                    while (i2 < arrayList.size()) {
                        String str3 = arrayList.get(i2);
                        JSONArray jSONArrayOptJSONArray = jSONObject4.optJSONArray(str3);
                        if (jSONArrayOptJSONArray == null) {
                            com.xiaomi.channel.commonutils.logger.b.m28a("no bucket found for " + str3);
                            jSONObject = jSONObject4;
                        } else {
                            at atVar2 = new at(str3);
                            int i3 = 0;
                            while (i3 < jSONArrayOptJSONArray.length()) {
                                String string6 = jSONArrayOptJSONArray.getString(i3);
                                if (!TextUtils.isEmpty(string6)) {
                                    atVar2.a(new bc(string6, jSONArrayOptJSONArray.length() - i3));
                                }
                                i3++;
                                jSONObject4 = jSONObject4;
                            }
                            jSONObject = jSONObject4;
                            arrayList2.set(i2, atVar2);
                            atVar2.g = string5;
                            atVar2.c = string;
                            atVar2.f5357e = string3;
                            atVar2.f = string4;
                            atVar2.d = string2;
                            if (jSONObject3.has("stat-percent")) {
                                atVar2.a(jSONObject3.getDouble("stat-percent"));
                            }
                            if (jSONObject3.has("stat-domain")) {
                                atVar2.b(jSONObject3.getString("stat-domain"));
                            }
                            if (jSONObject3.has("ttl")) {
                                atVar2.a(((long) jSONObject3.getInt("ttl")) * 1000);
                            }
                            m112a(atVar2.a());
                        }
                        i2++;
                        jSONObject4 = jSONObject;
                    }
                    JSONObject jSONObjectOptJSONObject = jSONObject3.optJSONObject("reserved");
                    if (jSONObjectOptJSONObject != null) {
                        long j = jSONObject3.has("reserved-ttl") ? ((long) jSONObject3.getInt("reserved-ttl")) * 1000 : 604800000L;
                        Iterator<String> itKeys = jSONObjectOptJSONObject.keys();
                        while (itKeys.hasNext()) {
                            String next = itKeys.next();
                            JSONArray jSONArrayOptJSONArray2 = jSONObjectOptJSONObject.optJSONArray(next);
                            if (jSONArrayOptJSONArray2 == null) {
                                com.xiaomi.channel.commonutils.logger.b.m28a("no bucket found for " + next);
                            } else {
                                at atVar3 = new at(next);
                                atVar3.a(j);
                                for (int i4 = 0; i4 < jSONArrayOptJSONArray2.length(); i4++) {
                                    String string7 = jSONArrayOptJSONArray2.getString(i4);
                                    if (!TextUtils.isEmpty(string7)) {
                                        atVar3.a(new bc(string7, jSONArrayOptJSONArray2.length() - i4));
                                    }
                                }
                                synchronized (f5358b) {
                                    if (this.f115a.a(next)) {
                                        f5358b.put(next, atVar3);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("failed to get bucket " + e2.getMessage());
        }
        for (int i5 = 0; i5 < arrayList.size(); i5++) {
            at atVar4 = arrayList2.get(i5);
            if (atVar4 != null) {
                a(arrayList.get(i5), atVar4);
            }
        }
        m116c();
        return arrayList2;
    }

    public static synchronized void a(Context context, aw awVar, b bVar, String str, String str2, String str3) {
        Context applicationContext = context.getApplicationContext();
        a = applicationContext;
        if (applicationContext == null) {
            a = context;
        }
        if (f112a == null) {
            if (f111a == null) {
                f112a = new ax(context, awVar, bVar, str, str2, str3);
            } else {
                f112a = f111a.a(context, awVar, bVar, str);
            }
        }
    }

    public static synchronized void a(a aVar) {
        f111a = aVar;
        f112a = null;
    }

    public static void a(String str, String str2) {
        at atVar = f5358b.get(str);
        synchronized (f5358b) {
            try {
                if (atVar == null) {
                    at atVar2 = new at(str);
                    atVar2.a(604800000L);
                    atVar2.m101a(str2);
                    f5358b.put(str, atVar2);
                } else {
                    atVar.m101a(str2);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    private String e() {
        try {
            PackageInfo packageInfo = a.getPackageManager().getPackageInfo(a.getPackageName(), 16384);
            return packageInfo != null ? packageInfo.versionName : "0";
        } catch (Exception unused) {
            return "0";
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public at m109a(String str) {
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the url is empty");
        }
        return a(new URL(str).getHost(), true);
    }

    public at a(String str, boolean z) {
        at atVarE;
        if (TextUtils.isEmpty(str)) {
            throw new IllegalArgumentException("the host is empty");
        }
        if (!this.f115a.a(str)) {
            return null;
        }
        at atVarC = c(str);
        if (atVarC == null || !atVarC.b()) {
            return (z && al.m94a(a) && (atVarE = e(str)) != null) ? atVarE : new az(this, str, atVarC);
        }
        return atVarC;
    }

    protected String a(ArrayList<String> arrayList, String str, String str2, boolean z) throws IOException {
        ArrayList<String> arrayList2 = new ArrayList<>();
        ArrayList<ak> arrayList3 = new ArrayList();
        if (str.equals("wap")) {
            arrayList3.add(new ai("conpt", a(al.m91a(a))));
        }
        if (z) {
            arrayList3.add(new ai("reserved", BuildConfig.DISABLE_CONSOLE));
        }
        arrayList3.add(new ai("list", aq.a(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP)));
        arrayList3.add(new ai("countrycode", com.xiaomi.push.service.a.a(a).b()));
        at atVarC = c(b());
        String str3 = String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", b());
        if (atVarC == null) {
            arrayList2.add(str3);
            synchronized (f5358b) {
                at atVar = f5358b.get(b());
                if (atVar != null) {
                    Iterator<String> it = atVar.a(true).iterator();
                    while (it.hasNext()) {
                        arrayList2.add(String.format(Locale.US, "https://%1$s/gslb/?ver=4.0", it.next()));
                    }
                }
            }
        } else {
            arrayList2 = atVarC.a(str3);
        }
        Iterator<String> it2 = arrayList2.iterator();
        IOException e2 = null;
        while (it2.hasNext()) {
            Uri.Builder builderBuildUpon = Uri.parse(it2.next()).buildUpon();
            for (ak akVar : arrayList3) {
                builderBuildUpon.appendQueryParameter(akVar.a(), akVar.b());
            }
            try {
                return this.f116a == null ? al.a(a, new URL(builderBuildUpon.toString())) : this.f116a.a(builderBuildUpon.toString());
            } catch (IOException e3) {
                e2 = e3;
            }
        }
        if (e2 == null) {
            return null;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("network exception: " + e2.getMessage());
        throw e2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected JSONObject m110a() {
        JSONObject jSONObject;
        synchronized (this.f118a) {
            jSONObject = new JSONObject();
            jSONObject.put("ver", 2);
            JSONArray jSONArray = new JSONArray();
            Iterator<au> it = this.f118a.values().iterator();
            while (it.hasNext()) {
                jSONArray.put(it.next().m105a());
            }
            jSONObject.put(Labels.Device.DATA, jSONArray);
            JSONArray jSONArray2 = new JSONArray();
            Iterator<at> it2 = f5358b.values().iterator();
            while (it2.hasNext()) {
                jSONArray2.put(it2.next().m100a());
            }
            jSONObject.put("reserved", jSONArray2);
        }
        return jSONObject;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m111a() {
        synchronized (this.f118a) {
            this.f118a.clear();
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m112a(String str) {
        this.f120b = str;
    }

    public void a(String str, at atVar) {
        if (TextUtils.isEmpty(str) || atVar == null) {
            throw new IllegalArgumentException("the argument is invalid " + str + ", " + atVar);
        }
        if (this.f115a.a(str)) {
            synchronized (this.f118a) {
                m113a();
                if (this.f118a.containsKey(str)) {
                    this.f118a.get(str).a(atVar);
                } else {
                    au auVar = new au(str);
                    auVar.a(atVar);
                    this.f118a.put(str, auVar);
                }
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    protected boolean m113a() {
        synchronized (this.f118a) {
            if (f113a) {
                return true;
            }
            f113a = true;
            this.f118a.clear();
            try {
                String strC = c();
                if (!TextUtils.isEmpty(strC)) {
                    m115b(strC);
                    com.xiaomi.channel.commonutils.logger.b.b("loading the new hosts succeed");
                    return true;
                }
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.m28a("load bucket failure: " + th.getMessage());
            }
            return false;
        }
    }

    public at b(String str) {
        return a(str, true);
    }

    protected String b() {
        String strA = com.xiaomi.push.service.a.a(a).a();
        if (TextUtils.isEmpty(strA) || o.Global.name().equals(strA)) {
            return "resolver.msg.global.xiaomi.net";
        }
        if (o.Europe.name().equals(strA)) {
            return "fr.resolver.msg.global.xiaomi.net";
        }
        if (o.Russia.name().equals(strA)) {
            return "ru.resolver.msg.global.xiaomi.net";
        }
        return o.India.name().equals(strA) ? "mb.resolver.msg.global.xiaomi.net" : "resolver.msg.global.xiaomi.net";
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m114b() {
        ArrayList<String> arrayList;
        synchronized (this.f118a) {
            m113a();
            arrayList = new ArrayList<>(this.f118a.keySet());
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                au auVar = this.f118a.get(arrayList.get(size));
                if (auVar != null && auVar.a() != null) {
                    arrayList.remove(size);
                }
            }
        }
        ArrayList<at> arrayListA = a(arrayList);
        for (int i = 0; i < arrayList.size(); i++) {
            if (arrayListA.get(i) != null) {
                a(arrayList.get(i), arrayListA.get(i));
            }
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    protected void m115b(String str) {
        synchronized (this.f118a) {
            this.f118a.clear();
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.optInt("ver") != 2) {
                throw new JSONException("Bad version");
            }
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray(Labels.Device.DATA);
            if (jSONArrayOptJSONArray != null) {
                for (int i = 0; i < jSONArrayOptJSONArray.length(); i++) {
                    au auVarA = new au().a(jSONArrayOptJSONArray.getJSONObject(i));
                    this.f118a.put(auVarA.m103a(), auVarA);
                }
            }
            JSONArray jSONArrayOptJSONArray2 = jSONObject.optJSONArray("reserved");
            if (jSONArrayOptJSONArray2 != null) {
                for (int i2 = 0; i2 < jSONArrayOptJSONArray2.length(); i2++) {
                    JSONObject jSONObject2 = jSONArrayOptJSONArray2.getJSONObject(i2);
                    String strOptString = jSONObject2.optString("host");
                    if (!TextUtils.isEmpty(strOptString)) {
                        try {
                            at atVarA = new at(strOptString).a(jSONObject2);
                            f5358b.put(atVarA.f108b, atVarA);
                            com.xiaomi.channel.commonutils.logger.b.m28a("load local reserved host for " + atVarA.f108b);
                        } catch (JSONException unused) {
                            com.xiaomi.channel.commonutils.logger.b.m28a("parse reserved host fail.");
                        }
                    }
                }
            }
        }
    }

    protected at c(String str) {
        au auVar;
        at atVarA;
        synchronized (this.f118a) {
            m113a();
            auVar = this.f118a.get(str);
        }
        if (auVar == null || (atVarA = auVar.a()) == null) {
            return null;
        }
        return atVarA;
    }

    protected String c() {
        BufferedReader bufferedReader;
        try {
            try {
                File file = new File(a.getFilesDir(), d());
                if (!file.isFile()) {
                    u.a((Closeable) null);
                    return null;
                }
                bufferedReader = new BufferedReader(new InputStreamReader(new FileInputStream(file)));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String line = bufferedReader.readLine();
                        if (line == null) {
                            String string = sb.toString();
                            u.a(bufferedReader);
                            return string;
                        }
                        sb.append(line);
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (Throwable th2) {
                th = th2;
                bufferedReader = null;
            }
            com.xiaomi.channel.commonutils.logger.b.m28a("load host exception " + th.getMessage());
            return null;
        } finally {
            u.a(bufferedReader);
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m116c() {
        synchronized (this.f118a) {
            try {
                BufferedWriter bufferedWriter = new BufferedWriter(new OutputStreamWriter(a.openFileOutput(d(), 0)));
                String string = m110a().toString();
                if (!TextUtils.isEmpty(string)) {
                    bufferedWriter.write(string);
                }
                bufferedWriter.close();
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.m28a("persist bucket failure: " + e2.getMessage());
            }
        }
    }

    public at d(String str) {
        at atVar;
        synchronized (f5358b) {
            atVar = f5358b.get(str);
        }
        return atVar;
    }

    protected String d() {
        List<ActivityManager.RunningAppProcessInfo> runningAppProcesses = ((ActivityManager) a.getSystemService("activity")).getRunningAppProcesses();
        if (runningAppProcesses == null) {
            return "com.xiaomi";
        }
        for (ActivityManager.RunningAppProcessInfo runningAppProcessInfo : runningAppProcesses) {
            if (runningAppProcessInfo.pid == Process.myPid()) {
                return runningAppProcessInfo.processName;
            }
        }
        return "com.xiaomi";
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m117d() {
        String next;
        synchronized (this.f118a) {
            Iterator<au> it = this.f118a.values().iterator();
            while (it.hasNext()) {
                it.next().a(true);
            }
            while (true) {
                boolean z = false;
                while (true) {
                    if (!z) {
                        Iterator<String> it2 = this.f118a.keySet().iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                next = it2.next();
                                if (this.f118a.get(next).m104a().isEmpty()) {
                                    break;
                                }
                            } else {
                                z = true;
                            }
                        }
                    }
                }
                this.f118a.remove(next);
            }
        }
    }

    protected at e(String str) {
        if (System.currentTimeMillis() - this.f121c <= this.f114a * 60 * 1000) {
            return null;
        }
        this.f121c = System.currentTimeMillis();
        ArrayList<String> arrayList = new ArrayList<>();
        arrayList.add(str);
        at atVar = a(arrayList).get(0);
        if (atVar != null) {
            this.f114a = 0L;
            return atVar;
        }
        long j = this.f114a;
        if (j >= 15) {
            return null;
        }
        this.f114a = j + 1;
        return null;
    }
}
