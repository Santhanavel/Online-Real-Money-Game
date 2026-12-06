package com.xiaomi.push.service;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.net.NetworkInfo;
import android.os.Build;
import android.text.TextUtils;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.mipush.sdk.Constants;
import com.xiaomi.push.dm;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class n {

    @SuppressLint({"StaticFieldLeak"})
    private static volatile n a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f778a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final Context f779a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final SharedPreferences f780a;

    /* JADX INFO: renamed from: c, reason: collision with other field name */
    private final boolean f786c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final AtomicInteger f782a = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private String f781a = null;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f783a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f5525b = null;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final AtomicInteger f784b = new AtomicInteger(0);
    private final AtomicInteger c = new AtomicInteger(0);

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private int f777a = -1;

    /* JADX INFO: renamed from: b, reason: collision with other field name */
    private final boolean f785b = false;

    private static class a {
        public static String a() {
            return "support_wifi_digest";
        }

        public static String a(String str) {
            return String.format("HB_%s", str);
        }

        public static String b() {
            return "record_support_wifi_digest_reported";
        }

        public static String b(String str) {
            return String.format("HB_dead_time_%s", str);
        }

        public static String c() {
            return "record_hb_count_start";
        }

        public static String d() {
            return "record_short_hb_count";
        }

        public static String e() {
            return "record_long_hb_count";
        }

        public static String f() {
            return "record_hb_change";
        }

        public static String g() {
            return "record_mobile_ptc";
        }

        public static String h() {
            return "record_wifi_ptc";
        }

        public static String i() {
            return "record_ptc_start";
        }

        public static String j() {
            return "keep_short_hb_effective_time";
        }
    }

    private n(Context context) {
        this.f779a = context;
        this.f786c = com.xiaomi.push.l.m439a(context);
        this.f780a = this.f779a.getSharedPreferences("hb_record", 0);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (this.f780a.getLong(a.c(), -1L) == -1) {
            this.f780a.edit().putLong(a.c(), jCurrentTimeMillis).apply();
        }
        long j = this.f780a.getLong(a.i(), -1L);
        this.f778a = j;
        if (j == -1) {
            this.f778a = jCurrentTimeMillis;
            this.f780a.edit().putLong(a.i(), jCurrentTimeMillis).apply();
        }
    }

    private int a() {
        if (TextUtils.isEmpty(this.f781a)) {
            return -1;
        }
        try {
            return this.f780a.getInt(a.a(this.f781a), -1);
        } catch (Throwable unused) {
            return -1;
        }
    }

    public static n a(Context context) {
        if (a == null) {
            synchronized (n.class) {
                if (a == null) {
                    a = new n(context);
                }
            }
        }
        return a;
    }

    private void a(String str, String str2, Map<String, String> map) {
    }

    private void a(boolean z) {
        if (m535c()) {
            int iIncrementAndGet = (z ? this.f784b : this.c).incrementAndGet();
            Object[] objArr = new Object[2];
            objArr[0] = z ? "short" : "long";
            objArr[1] = Integer.valueOf(iIncrementAndGet);
            com.xiaomi.channel.commonutils.logger.b.b(String.format("[HB] %s ping interval count: %s", objArr));
            if (iIncrementAndGet >= 5) {
                String strD = z ? a.d() : a.e();
                int i = this.f780a.getInt(strD, 0) + iIncrementAndGet;
                this.f780a.edit().putInt(strD, i).apply();
                Object[] objArr2 = new Object[2];
                objArr2[0] = z ? "short" : "long";
                objArr2[1] = Integer.valueOf(i);
                com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[HB] accumulate %s hb count(%s) and write to file. ", objArr2));
                (z ? this.f784b : this.c).set(0);
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    private boolean m533a() {
        return this.f782a.get() >= Math.max(5, 3);
    }

    private boolean a(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.startsWith("W-") || str.startsWith("M-");
    }

    private long b() {
        return this.f780a.getLong(a.j(), -1L);
    }

    private void b(String str) {
        SharedPreferences.Editor editorRemove;
        if ("WIFI-ID-UNKNOWN".equals(str)) {
            String str2 = this.f781a;
            if (str2 == null || !str2.startsWith("W-")) {
                str = null;
                this.f781a = str;
            }
        } else {
            this.f781a = str;
        }
        int i = this.f780a.getInt(a.a(this.f781a), -1);
        long j = this.f780a.getLong(a.b(this.f781a), -1L);
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (i != -1) {
            if (j == -1) {
                editorRemove = this.f780a.edit().putLong(a.b(this.f781a), jCurrentTimeMillis + c());
            } else if (jCurrentTimeMillis > j) {
                editorRemove = this.f780a.edit().remove(a.a(this.f781a)).remove(a.b(this.f781a));
            }
            editorRemove.apply();
        }
        this.f782a.getAndSet(0);
        if (TextUtils.isEmpty(this.f781a) || a() != -1) {
            this.f783a = false;
        } else {
            this.f783a = true;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a(String.format("[HB] network changed, netid:%s, %s", this.f781a, Boolean.valueOf(this.f783a)));
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    private boolean m534b() {
        return !TextUtils.isEmpty(this.f781a) && this.f781a.startsWith("M-");
    }

    private long c() {
        return 777600000L;
    }

    private void c(String str) {
        if (a(str)) {
            this.f780a.edit().putInt(a.a(str), 235000).apply();
            this.f780a.edit().putLong(a.b(this.f781a), System.currentTimeMillis() + c()).apply();
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    private boolean m535c() {
        return false;
    }

    private void d(String str) {
        String str2;
        String string;
        if (m535c() && !TextUtils.isEmpty(str)) {
            if (str.startsWith("W-")) {
                str2 = "W";
            } else if (!str.startsWith("M-")) {
                return;
            } else {
                str2 = "M";
            }
            String strValueOf = String.valueOf(235000);
            String strValueOf2 = String.valueOf(System.currentTimeMillis() / 1000);
            StringBuilder sb = new StringBuilder();
            sb.append(str);
            sb.append(":::");
            sb.append(str2);
            sb.append(":::");
            sb.append(strValueOf);
            sb.append(":::");
            sb.append(strValueOf2);
            String string2 = this.f780a.getString(a.f(), null);
            if (TextUtils.isEmpty(string2)) {
                string = sb.toString();
            } else {
                string = string2 + "###" + sb.toString();
            }
            this.f780a.edit().putString(a.f(), string).apply();
        }
    }

    private boolean d() {
        return this.f786c && (this.f785b || ((b() > System.currentTimeMillis() ? 1 : (b() == System.currentTimeMillis() ? 0 : -1)) >= 0));
    }

    private void e() {
        if (this.f780a.getBoolean(a.a(), false)) {
            return;
        }
        this.f780a.edit().putBoolean(a.a(), true).apply();
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    private boolean m536e() {
        long j = this.f780a.getLong(a.c(), -1L);
        if (j == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        return j > jCurrentTimeMillis || jCurrentTimeMillis - j >= 259200000;
    }

    private void f() {
        String strG;
        int i = this.f777a;
        if (i != 0) {
            strG = i != 1 ? null : a.h();
        } else {
            strG = a.g();
        }
        if (TextUtils.isEmpty(strG)) {
            return;
        }
        if (this.f780a.getLong(a.i(), -1L) == -1) {
            this.f778a = System.currentTimeMillis();
            this.f780a.edit().putLong(a.i(), this.f778a).apply();
        }
        this.f780a.edit().putInt(strG, this.f780a.getInt(strG, 0) + 1).apply();
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    private boolean m537f() {
        if (this.f778a == -1) {
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        long j = this.f778a;
        return j > jCurrentTimeMillis || jCurrentTimeMillis - j >= 259200000;
    }

    private void g() {
        int i;
        String[] strArrSplit;
        String[] strArrSplit2;
        if (m535c()) {
            String string = this.f780a.getString(a.f(), null);
            char c = 1;
            char c2 = 0;
            if (!TextUtils.isEmpty(string) && (strArrSplit = string.split("###")) != null) {
                int i2 = 0;
                while (i2 < strArrSplit.length) {
                    if (!TextUtils.isEmpty(strArrSplit[i2]) && (strArrSplit2 = strArrSplit[i2].split(":::")) != null && strArrSplit2.length >= 4) {
                        String str = strArrSplit2[c2];
                        String str2 = strArrSplit2[c];
                        String str3 = strArrSplit2[2];
                        String str4 = strArrSplit2[3];
                        HashMap map = new HashMap();
                        map.put("event", "change");
                        map.put("model", Build.MODEL);
                        map.put("net_type", str2);
                        map.put("net_name", str);
                        map.put("interval", str3);
                        map.put(PaymentConstants.TIMESTAMP, str4);
                        a("category_hb_change", null, map);
                        com.xiaomi.channel.commonutils.logger.b.m28a("[HB] report hb changed events.");
                    }
                    i2++;
                    c = 1;
                    c2 = 0;
                }
                this.f780a.edit().remove(a.f()).apply();
            }
            if (this.f780a.getBoolean(a.a(), false) && !this.f780a.getBoolean(a.b(), false)) {
                HashMap map2 = new HashMap();
                map2.put("event", "support");
                map2.put("model", Build.MODEL);
                map2.put(PaymentConstants.TIMESTAMP, String.valueOf(System.currentTimeMillis() / 1000));
                a("category_hb_change", null, map2);
                com.xiaomi.channel.commonutils.logger.b.m28a("[HB] report support wifi digest events.");
                this.f780a.edit().putBoolean(a.b(), true).apply();
            }
            if (m536e()) {
                int i3 = this.f780a.getInt(a.d(), 0);
                int i4 = this.f780a.getInt(a.e(), 0);
                if (i3 > 0 || i4 > 0) {
                    long j = this.f780a.getLong(a.c(), -1L);
                    String strValueOf = String.valueOf(235000);
                    String strValueOf2 = String.valueOf(j);
                    String strValueOf3 = String.valueOf(System.currentTimeMillis());
                    try {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("interval", strValueOf);
                        jSONObject.put("c_short", String.valueOf(i3));
                        jSONObject.put("c_long", String.valueOf(i4));
                        jSONObject.put("count", String.valueOf(i3 + i4));
                        jSONObject.put("start_time", strValueOf2);
                        jSONObject.put("end_time", strValueOf3);
                        String string2 = jSONObject.toString();
                        HashMap map3 = new HashMap();
                        map3.put("event", "long_and_short_hb_count");
                        a("category_hb_count", string2, map3);
                        com.xiaomi.channel.commonutils.logger.b.m28a("[HB] report short/long hb count events.");
                    } catch (Throwable unused) {
                    }
                }
                this.f780a.edit().putInt(a.d(), 0).putInt(a.e(), 0).putLong(a.c(), System.currentTimeMillis()).apply();
            }
            if (m537f()) {
                String strValueOf4 = String.valueOf(this.f778a);
                String strValueOf5 = String.valueOf(System.currentTimeMillis());
                int i5 = this.f780a.getInt(a.g(), 0);
                if (i5 > 0) {
                    try {
                        JSONObject jSONObject2 = new JSONObject();
                        jSONObject2.put("net_type", "M");
                        jSONObject2.put("ptc", i5);
                        jSONObject2.put("start_time", strValueOf4);
                        jSONObject2.put("end_time", strValueOf5);
                        String string3 = jSONObject2.toString();
                        HashMap map4 = new HashMap();
                        map4.put("event", "ptc_event");
                        a("category_lc_ptc", string3, map4);
                        com.xiaomi.channel.commonutils.logger.b.m28a("[HB] report ping timeout count events of mobile network.");
                        this.f780a.edit().putInt(a.g(), 0).apply();
                    } catch (Throwable unused2) {
                        i = 0;
                        this.f780a.edit().putInt(a.g(), 0).apply();
                    }
                }
                i = 0;
                int i6 = this.f780a.getInt(a.h(), i);
                if (i6 > 0) {
                    try {
                        JSONObject jSONObject3 = new JSONObject();
                        jSONObject3.put("net_type", "W");
                        jSONObject3.put("ptc", i6);
                        jSONObject3.put("start_time", strValueOf4);
                        jSONObject3.put("end_time", strValueOf5);
                        String string4 = jSONObject3.toString();
                        HashMap map5 = new HashMap();
                        map5.put("event", "ptc_event");
                        a("category_lc_ptc", string4, map5);
                        com.xiaomi.channel.commonutils.logger.b.m28a("[HB] report ping timeout count events of wifi network.");
                    } catch (Throwable unused3) {
                    }
                    this.f780a.edit().putInt(a.h(), 0).apply();
                }
                this.f778a = System.currentTimeMillis();
                this.f780a.edit().putLong(a.i(), this.f778a).apply();
            }
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public long m538a() {
        int iA;
        long jB = com.xiaomi.push.cj.b();
        if (this.f786c && !m534b() && ((at.a(this.f779a).a(dm.IntelligentHeartbeatSwitchBoolean.a(), true) || b() >= System.currentTimeMillis()) && (iA = a()) != -1)) {
            jB = iA;
        }
        if (!TextUtils.isEmpty(this.f781a) && !"WIFI-ID-UNKNOWN".equals(this.f781a) && this.f777a == 1) {
            a(jB < Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("[HB] ping interval:" + jB);
        return jB;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m539a() {
    }

    public void a(int i) {
        this.f780a.edit().putLong(a.j(), System.currentTimeMillis() + ((long) (i * RNCWebViewManager.COMMAND_CLEAR_FORM_DATA))).apply();
    }

    public synchronized void a(NetworkInfo networkInfo) {
        if (d()) {
            String str = null;
            if (networkInfo == null) {
                b(null);
            } else if (networkInfo.getType() == 0) {
                String subtypeName = networkInfo.getSubtypeName();
                if (!TextUtils.isEmpty(subtypeName) && !"UNKNOWN".equalsIgnoreCase(subtypeName)) {
                    str = "M-" + subtypeName;
                }
                b(str);
                this.f777a = 0;
            } else if (networkInfo.getType() == 1 || networkInfo.getType() == 6) {
                b("WIFI-ID-UNKNOWN");
                this.f777a = 1;
            } else {
                b(null);
            }
            this.f777a = -1;
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public synchronized void m540a(String str) {
        if (!TextUtils.isEmpty(str)) {
            e();
        }
        if (d() && !TextUtils.isEmpty(str)) {
            b("W-" + str);
        }
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m541b() {
        if (d()) {
            f();
            if (this.f783a && !TextUtils.isEmpty(this.f781a) && this.f781a.equals(this.f5525b)) {
                this.f782a.getAndIncrement();
                com.xiaomi.channel.commonutils.logger.b.m28a("[HB] ping timeout count:" + this.f782a);
                if (m533a()) {
                    com.xiaomi.channel.commonutils.logger.b.m28a("[HB] change hb interval for net:" + this.f781a);
                    c(this.f781a);
                    this.f783a = false;
                    this.f782a.getAndSet(0);
                    d(this.f781a);
                }
            }
        }
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public void m542c() {
        if (d()) {
            this.f5525b = this.f781a;
        }
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public void m543d() {
        if (d()) {
            g();
            if (this.f783a) {
                this.f782a.getAndSet(0);
            }
        }
    }
}
