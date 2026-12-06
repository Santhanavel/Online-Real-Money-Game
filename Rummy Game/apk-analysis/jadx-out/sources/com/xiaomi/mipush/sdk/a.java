package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes3.dex */
public class a {
    private static volatile a a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Context f43a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private C0310a f44a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    String f45a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Map<String, C0310a> f46a;

    /* JADX INFO: renamed from: com.xiaomi.mipush.sdk.a$a, reason: collision with other inner class name */
    public static class C0310a {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private Context f47a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public String f48a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public String f5342b;
        public String c;
        public String d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public String f5343e;
        public String f;
        public String g;
        public String h;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        public boolean f49a = true;

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        public boolean f50b = false;
        public int a = 1;

        public C0310a(Context context) {
            this.f47a = context;
        }

        public static C0310a a(Context context, String str) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                C0310a c0310a = new C0310a(context);
                c0310a.f48a = jSONObject.getString("appId");
                c0310a.f5342b = jSONObject.getString("appToken");
                c0310a.c = jSONObject.getString("regId");
                c0310a.d = jSONObject.getString("regSec");
                c0310a.f = jSONObject.getString("devId");
                c0310a.f5343e = jSONObject.getString("vName");
                c0310a.f49a = jSONObject.getBoolean("valid");
                c0310a.f50b = jSONObject.getBoolean("paused");
                c0310a.a = jSONObject.getInt("envType");
                c0310a.g = jSONObject.getString("regResource");
                return c0310a;
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        private String a() {
            Context context = this.f47a;
            return com.xiaomi.push.g.m428a(context, context.getPackageName());
        }

        public static String a(C0310a c0310a) {
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("appId", c0310a.f48a);
                jSONObject.put("appToken", c0310a.f5342b);
                jSONObject.put("regId", c0310a.c);
                jSONObject.put("regSec", c0310a.d);
                jSONObject.put("devId", c0310a.f);
                jSONObject.put("vName", c0310a.f5343e);
                jSONObject.put("valid", c0310a.f49a);
                jSONObject.put("paused", c0310a.f50b);
                jSONObject.put("envType", c0310a.a);
                jSONObject.put("regResource", c0310a.g);
                return jSONObject.toString();
            } catch (Throwable th) {
                com.xiaomi.channel.commonutils.logger.b.a(th);
                return null;
            }
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public void m47a() {
            a.a(this.f47a).edit().clear().commit();
            this.f48a = null;
            this.f5342b = null;
            this.c = null;
            this.d = null;
            this.f = null;
            this.f5343e = null;
            this.f49a = false;
            this.f50b = false;
            this.h = null;
            this.a = 1;
        }

        public void a(int i) {
            this.a = i;
        }

        public void a(String str, String str2) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.e(this.f47a);
            this.f5343e = a();
            this.f49a = true;
        }

        public void a(String str, String str2, String str3) {
            this.f48a = str;
            this.f5342b = str2;
            this.g = str3;
            SharedPreferences.Editor editorEdit = a.a(this.f47a).edit();
            editorEdit.putString("appId", this.f48a);
            editorEdit.putString("appToken", str2);
            editorEdit.putString("regResource", str3);
            editorEdit.commit();
        }

        public void a(boolean z) {
            this.f50b = z;
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m48a() {
            return m49a(this.f48a, this.f5342b);
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m49a(String str, String str2) {
            boolean zEquals = TextUtils.equals(this.f48a, str);
            boolean zEquals2 = TextUtils.equals(this.f5342b, str2);
            boolean z = !TextUtils.isEmpty(this.c);
            boolean z2 = !TextUtils.isEmpty(this.d);
            boolean z3 = TextUtils.equals(this.f, com.xiaomi.push.i.e(this.f47a)) || TextUtils.equals(this.f, com.xiaomi.push.i.d(this.f47a));
            boolean z4 = zEquals && zEquals2 && z && z2 && z3;
            if (!z4) {
                com.xiaomi.channel.commonutils.logger.b.e(String.format("register invalid, aid=%s;atn=%s;rid=%s;rse=%s;did=%s", Boolean.valueOf(zEquals), Boolean.valueOf(zEquals2), Boolean.valueOf(z), Boolean.valueOf(z2), Boolean.valueOf(z3)));
            }
            return z4;
        }

        public void b() {
            this.f49a = false;
            a.a(this.f47a).edit().putBoolean("valid", this.f49a).commit();
        }

        public void b(String str, String str2, String str3) {
            this.c = str;
            this.d = str2;
            this.f = com.xiaomi.push.i.e(this.f47a);
            this.f5343e = a();
            this.f49a = true;
            this.h = str3;
            SharedPreferences.Editor editorEdit = a.a(this.f47a).edit();
            editorEdit.putString("regId", str);
            editorEdit.putString("regSec", str2);
            editorEdit.putString("devId", this.f);
            editorEdit.putString("vName", a());
            editorEdit.putBoolean("valid", true);
            editorEdit.putString("appRegion", str3);
            editorEdit.commit();
        }

        public void c(String str, String str2, String str3) {
            this.f48a = str;
            this.f5342b = str2;
            this.g = str3;
        }
    }

    private a(Context context) {
        this.f43a = context;
        c();
    }

    public static SharedPreferences a(Context context) {
        return context.getSharedPreferences("mipush", 0);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public static a m34a(Context context) {
        if (a == null) {
            synchronized (a.class) {
                if (a == null) {
                    a = new a(context);
                }
            }
        }
        return a;
    }

    private void c() {
        this.f44a = new C0310a(this.f43a);
        this.f46a = new HashMap();
        SharedPreferences sharedPreferencesA = a(this.f43a);
        this.f44a.f48a = sharedPreferencesA.getString("appId", null);
        this.f44a.f5342b = sharedPreferencesA.getString("appToken", null);
        this.f44a.c = sharedPreferencesA.getString("regId", null);
        this.f44a.d = sharedPreferencesA.getString("regSec", null);
        this.f44a.f = sharedPreferencesA.getString("devId", null);
        if (!TextUtils.isEmpty(this.f44a.f) && com.xiaomi.push.i.a(this.f44a.f)) {
            this.f44a.f = com.xiaomi.push.i.e(this.f43a);
            sharedPreferencesA.edit().putString("devId", this.f44a.f).commit();
        }
        this.f44a.f5343e = sharedPreferencesA.getString("vName", null);
        this.f44a.f49a = sharedPreferencesA.getBoolean("valid", true);
        this.f44a.f50b = sharedPreferencesA.getBoolean("paused", false);
        this.f44a.a = sharedPreferencesA.getInt("envType", 1);
        this.f44a.g = sharedPreferencesA.getString("regResource", null);
        this.f44a.h = sharedPreferencesA.getString("appRegion", null);
    }

    public int a() {
        return this.f44a.a;
    }

    public C0310a a(String str) {
        if (this.f46a.containsKey(str)) {
            return this.f46a.get(str);
        }
        String str2 = "hybrid_app_info_" + str;
        SharedPreferences sharedPreferencesA = a(this.f43a);
        if (!sharedPreferencesA.contains(str2)) {
            return null;
        }
        C0310a c0310aA = C0310a.a(this.f43a, sharedPreferencesA.getString(str2, ""));
        this.f46a.put(str2, c0310aA);
        return c0310aA;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public String m35a() {
        return this.f44a.f48a;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m36a() {
        this.f44a.m47a();
    }

    public void a(int i) {
        this.f44a.a(i);
        a(this.f43a).edit().putInt("envType", i).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m37a(String str) {
        SharedPreferences.Editor editorEdit = a(this.f43a).edit();
        editorEdit.putString("vName", str);
        editorEdit.commit();
        this.f44a.f5343e = str;
    }

    public void a(String str, C0310a c0310a) {
        this.f46a.put(str, c0310a);
        a(this.f43a).edit().putString("hybrid_app_info_" + str, C0310a.a(c0310a)).commit();
    }

    public void a(String str, String str2, String str3) {
        this.f44a.a(str, str2, str3);
    }

    public void a(boolean z) {
        this.f44a.a(z);
        a(this.f43a).edit().putBoolean("paused", z).commit();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m38a() {
        Context context = this.f43a;
        return !TextUtils.equals(com.xiaomi.push.g.m428a(context, context.getPackageName()), this.f44a.f5343e);
    }

    public boolean a(String str, String str2) {
        return this.f44a.m49a(str, str2);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m39a(String str, String str2, String str3) {
        C0310a c0310aA = a(str3);
        return c0310aA != null && TextUtils.equals(str, c0310aA.f48a) && TextUtils.equals(str2, c0310aA.f5342b);
    }

    public String b() {
        return this.f44a.f5342b;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m40b() {
        this.f44a.b();
    }

    public void b(String str) {
        this.f46a.remove(str);
        a(this.f43a).edit().remove("hybrid_app_info_" + str).commit();
    }

    public void b(String str, String str2, String str3) {
        this.f44a.b(str, str2, str3);
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public boolean m41b() {
        if (this.f44a.m48a()) {
            return true;
        }
        com.xiaomi.channel.commonutils.logger.b.m28a("Don't send message before initialization succeeded!");
        return false;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public String m42c() {
        return this.f44a.c;
    }

    /* JADX INFO: renamed from: c, reason: collision with other method in class */
    public boolean m43c() {
        return this.f44a.m48a();
    }

    public String d() {
        return this.f44a.d;
    }

    /* JADX INFO: renamed from: d, reason: collision with other method in class */
    public boolean m44d() {
        return (TextUtils.isEmpty(this.f44a.f48a) || TextUtils.isEmpty(this.f44a.f5342b) || TextUtils.isEmpty(this.f44a.c) || TextUtils.isEmpty(this.f44a.d)) ? false : true;
    }

    public String e() {
        return this.f44a.g;
    }

    /* JADX INFO: renamed from: e, reason: collision with other method in class */
    public boolean m45e() {
        return this.f44a.f50b;
    }

    public String f() {
        return this.f44a.h;
    }

    /* JADX INFO: renamed from: f, reason: collision with other method in class */
    public boolean m46f() {
        return !this.f44a.f49a;
    }
}
