package com.mixpanel.android.mpmetrics;

import android.annotation.TargetApi;
import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import com.mixpanel.android.BuildConfig;
import java.lang.reflect.InvocationTargetException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.concurrent.Future;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: MixpanelAPI.java */
/* JADX INFO: loaded from: classes2.dex */
public class g {
    private static final Map<String, Map<Context, g>> m = new HashMap();
    private static final k n = new k();
    private static Future<SharedPreferences> o;
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.mixpanel.android.mpmetrics.a f5056b;
    private final com.mixpanel.android.mpmetrics.f c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final i f5057e;
    private final Map<String, f> f;
    private final com.mixpanel.android.mpmetrics.i g;
    private final com.mixpanel.android.mpmetrics.d h;
    private final Map<String, String> i;
    private final Map<String, Long> j;
    private com.mixpanel.android.mpmetrics.h k;
    private final j l;

    /* JADX INFO: compiled from: MixpanelAPI.java */
    class a implements l {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f5058b;

        a(g gVar, String str, Object obj) {
            this.a = str;
            this.f5058b = obj;
        }

        @Override // com.mixpanel.android.mpmetrics.l
        public JSONObject a(JSONObject jSONObject) {
            try {
                jSONObject.accumulate(this.a, this.f5058b);
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Failed to add groups superProperty", e2);
            }
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    class b implements l {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Object f5059b;

        b(String str, Object obj) {
            this.a = str;
            this.f5059b = obj;
        }

        @Override // com.mixpanel.android.mpmetrics.l
        public JSONObject a(JSONObject jSONObject) {
            try {
                JSONArray jSONArray = jSONObject.getJSONArray(this.a);
                JSONArray jSONArray2 = new JSONArray();
                if (jSONArray.length() <= 1) {
                    jSONObject.remove(this.a);
                    g.this.f5057e.a(this.a);
                } else {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        if (!jSONArray.get(i).equals(this.f5059b)) {
                            jSONArray2.put(jSONArray.get(i));
                        }
                    }
                    jSONObject.put(this.a, jSONArray2);
                    g.this.f5057e.e(this.a, this.f5059b);
                }
            } catch (JSONException unused) {
                jSONObject.remove(this.a);
                g.this.f5057e.a(this.a);
            }
            return jSONObject;
        }
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    class c implements k.b {
        c() {
        }

        @Override // com.mixpanel.android.mpmetrics.k.b
        public void a(SharedPreferences sharedPreferences) {
            String strS = com.mixpanel.android.mpmetrics.i.s(sharedPreferences);
            if (strS != null) {
                g.this.Q(strS);
            }
        }
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    class d extends BroadcastReceiver {
        d() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            JSONObject jSONObject = new JSONObject();
            Bundle bundleExtra = intent.getBundleExtra("event_args");
            if (bundleExtra != null) {
                for (String str : bundleExtra.keySet()) {
                    try {
                        jSONObject.put(str, bundleExtra.get(str));
                    } catch (JSONException e2) {
                        com.mixpanel.android.util.c.d("MixpanelAPI.AL", "failed to add key \"" + str + "\" to properties for tracking bolts event", e2);
                    }
                }
            }
            g.this.h0("$" + intent.getStringExtra("event_name"), jSONObject);
        }
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    public interface e {
        void a(String str);

        void b(String str, JSONArray jSONArray);

        void c(JSONObject jSONObject);

        void d(JSONObject jSONObject);

        void e(String str, Object obj);

        void f();
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    private class f implements e {
        private final String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Object f5060b;

        public f(String str, Object obj) {
            this.a = str;
            this.f5060b = obj;
        }

        private JSONObject i(String str, Object obj) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put(str, obj);
            jSONObject.put("$token", g.this.d);
            jSONObject.put("$time", System.currentTimeMillis());
            jSONObject.put("$group_key", this.a);
            jSONObject.put("$group_id", this.f5060b);
            jSONObject.put("$mp_metadata", g.this.l.b());
            return jSONObject;
        }

        @Override // com.mixpanel.android.mpmetrics.g.e
        public void a(String str) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str);
                g.this.R(i("$unset", jSONArray));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception unsetting a property", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.e
        public void b(String str, JSONArray jSONArray) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, jSONArray);
                g.this.R(i("$union", jSONObject));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception unioning a property", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.e
        public void c(JSONObject jSONObject) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
                g.this.R(i("$set", jSONObject2));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception setting group properties", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.e
        public void d(JSONObject jSONObject) {
            if (g.this.F()) {
                return;
            }
            try {
                g.this.R(i("$set_once", jSONObject));
            } catch (JSONException unused) {
                com.mixpanel.android.util.c.c("MixpanelAPI.API", "Exception setting group properties");
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.e
        public void e(String str, Object obj) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, obj);
                g.this.R(i("$remove", jSONObject));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception removing a property", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.e
        public void f() {
            try {
                g.this.R(i("$delete", JSONObject.NULL));
                g.this.f.remove(g.this.K(this.a, this.f5060b));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception deleting a group", e2);
            }
        }
    }

    /* JADX INFO: renamed from: com.mixpanel.android.mpmetrics.g$g, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MixpanelAPI.java */
    interface InterfaceC0297g {
        void a(g gVar);
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    public interface h {
        void a(String str);

        void b(String str, JSONArray jSONArray);

        void c(JSONObject jSONObject);

        void d(JSONObject jSONObject);

        void e(String str, Object obj);

        void f();

        void g(double d, JSONObject jSONObject);

        void h(String str, Object obj);

        void i(Map<String, ? extends Number> map);

        boolean j();

        void k(String str, double d);

        void l();
    }

    /* JADX INFO: compiled from: MixpanelAPI.java */
    private class i implements h {
        private i() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void o(String str) {
            synchronized (g.this.g) {
                g.this.g.a0(str);
                g.this.h.e(str);
            }
            g.this.Q(str);
        }

        private JSONObject q(String str, Object obj) throws JSONException {
            JSONObject jSONObject = new JSONObject();
            String strN = n();
            String strV = g.this.v();
            jSONObject.put(str, obj);
            jSONObject.put("$token", g.this.d);
            jSONObject.put("$time", System.currentTimeMillis());
            jSONObject.put("$had_persisted_distinct_id", g.this.g.o());
            if (strV != null) {
                jSONObject.put("$device_id", strV);
            }
            if (strN != null) {
                jSONObject.put("$distinct_id", strN);
                jSONObject.put("$user_id", strN);
            }
            jSONObject.put("$mp_metadata", g.this.l.b());
            if ((g.this.w().getApplicationInfo().flags & 2) != 0 && (obj instanceof JSONObject) && !((JSONObject) obj).keys().next().startsWith("$ae_")) {
                g.this.g.W(g.this.d);
            }
            return jSONObject;
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void a(String str) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONArray jSONArray = new JSONArray();
                jSONArray.put(str);
                g.this.S(q("$unset", jSONArray));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception unsetting a property", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void b(String str, JSONArray jSONArray) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, jSONArray);
                g.this.S(q("$union", jSONObject));
            } catch (JSONException unused) {
                com.mixpanel.android.util.c.c("MixpanelAPI.API", "Exception unioning a property");
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void c(JSONObject jSONObject) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject2 = new JSONObject(g.this.i);
                Iterator<String> itKeys = jSONObject.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject2.put(next, jSONObject.get(next));
                }
                g.this.S(q("$set", jSONObject2));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception setting people properties", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void d(JSONObject jSONObject) {
            if (g.this.F()) {
                return;
            }
            try {
                g.this.S(q("$set_once", jSONObject));
            } catch (JSONException unused) {
                com.mixpanel.android.util.c.c("MixpanelAPI.API", "Exception setting people properties");
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void e(String str, Object obj) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, obj);
                g.this.S(q("$remove", jSONObject));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception appending a property", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void f() {
            a("$transactions");
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void g(double d, JSONObject jSONObject) {
            if (g.this.F()) {
                return;
            }
            Date date = new Date();
            SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd'T'HH:mm:ss", Locale.US);
            simpleDateFormat.setTimeZone(TimeZone.getTimeZone("UTC"));
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("$amount", d);
                jSONObject2.put("$time", simpleDateFormat.format(date));
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.get(next));
                    }
                }
                h("$transactions", jSONObject2);
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception creating new charge", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void h(String str, Object obj) {
            if (g.this.F()) {
                return;
            }
            try {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put(str, obj);
                g.this.S(q("$append", jSONObject));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception appending a property", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void i(Map<String, ? extends Number> map) {
            if (g.this.F()) {
                return;
            }
            try {
                g.this.S(q("$add", new JSONObject(map)));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception incrementing properties", e2);
            }
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public boolean j() {
            return n() != null;
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void k(String str, double d) {
            if (g.this.F()) {
                return;
            }
            HashMap map = new HashMap();
            map.put(str, Double.valueOf(d));
            i(map);
        }

        @Override // com.mixpanel.android.mpmetrics.g.h
        public void l() {
            try {
                g.this.S(q("$delete", JSONObject.NULL));
            } catch (JSONException unused) {
                com.mixpanel.android.util.c.c("MixpanelAPI.API", "Exception deleting a user");
            }
        }

        public String n() {
            return g.this.g.r();
        }

        public void p(String str, Object obj) {
            if (g.this.F()) {
                return;
            }
            try {
                c(new JSONObject().put(str, obj));
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "set", e2);
            }
        }

        /* synthetic */ i(g gVar, a aVar) {
            this();
        }
    }

    g(Context context, Future<SharedPreferences> future, String str, boolean z, JSONObject jSONObject) {
        this(context, future, str, com.mixpanel.android.mpmetrics.f.l(context), z, jSONObject);
    }

    public static g A(Context context, String str, boolean z, JSONObject jSONObject) {
        g gVar;
        if (str == null || context == null) {
            return null;
        }
        synchronized (m) {
            Context applicationContext = context.getApplicationContext();
            if (o == null) {
                o = n.a(context, "com.mixpanel.android.mpmetrics.ReferralInfo", null);
            }
            Map<Context, g> map = m.get(str);
            if (map == null) {
                map = new HashMap<>();
                m.put(str, map);
            }
            gVar = map.get(applicationContext);
            if (gVar == null && com.mixpanel.android.mpmetrics.b.a(applicationContext)) {
                g gVar2 = new g(applicationContext, o, str, z, jSONObject);
                T(context, gVar2);
                map.put(applicationContext, gVar2);
                gVar = gVar2;
            }
            o(context);
        }
        return gVar;
    }

    /* JADX WARN: Code duplicated, block: B:24:0x006a A[Catch: all -> 0x0071, TryCatch #1 {, blocks: (B:10:0x0014, B:12:0x0026, B:13:0x002b, B:15:0x0033, B:16:0x0039, B:18:0x0044, B:20:0x0059, B:24:0x006a, B:25:0x006f, B:22:0x0061), top: B:32:0x0014, inners: #0 }] */
    private void I(String str, boolean z, boolean z2) {
        if (F()) {
            return;
        }
        if (str == null) {
            com.mixpanel.android.util.c.c("MixpanelAPI.API", "Can't identify with null distinct_id.");
            return;
        }
        synchronized (this.g) {
            String strM = this.g.m();
            this.g.N(strM);
            this.g.Q(str);
            if (z) {
                this.g.F();
            }
            String strR = this.g.r();
            if (strR == null) {
                strR = this.g.m();
            }
            this.h.e(strR);
            if (!str.equals(strM)) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("$anon_distinct_id", strM);
                    h0("$identify", jSONObject);
                    if (J()) {
                        this.g.U(this.d);
                    }
                } catch (JSONException unused) {
                    com.mixpanel.android.util.c.c("MixpanelAPI.API", "Could not track $identify event");
                }
                if (z2) {
                    this.f5057e.o(str);
                }
            } else if (z2) {
                this.f5057e.o(str);
            }
            throw th;
        }
    }

    private boolean J() {
        return (w().getApplicationInfo().flags & 2) != 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String K(String str, Object obj) {
        return str + '_' + obj;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q(String str) {
        this.f5056b.q(new com.mixpanel.android.mpmetrics.a.g(str, this.d));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R(JSONObject jSONObject) {
        if (F()) {
            return;
        }
        if (jSONObject.has("$group_key") && jSONObject.has("$group_id")) {
            this.f5056b.j(new com.mixpanel.android.mpmetrics.a.c(jSONObject, this.d));
        } else {
            com.mixpanel.android.util.c.c("MixpanelAPI.API", "Attempt to update group without key and value--this should not happen.");
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S(JSONObject jSONObject) {
        if (F()) {
            return;
        }
        this.f5056b.o(new com.mixpanel.android.mpmetrics.a.f(jSONObject, this.d));
    }

    private static void T(Context context, g gVar) {
        try {
            Class<?> cls = Class.forName("u.f.a.a");
            cls.getMethod("registerReceiver", BroadcastReceiver.class, IntentFilter.class).invoke(cls.getMethod("getInstance", Context.class).invoke(null, context), gVar.new d(), new IntentFilter("com.parse.bolts.measurement_event"));
        } catch (ClassNotFoundException e2) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "To enable App Links tracking, add implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0': " + e2.getMessage());
        } catch (IllegalAccessException e3) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "App Links tracking will not be enabled due to this exception: " + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "To enable App Links tracking, add implementation 'androidx.localbroadcastmanager:localbroadcastmanager:1.0.0': " + e4.getMessage());
        } catch (InvocationTargetException e5) {
            com.mixpanel.android.util.c.b("MixpanelAPI.AL", "Failed to invoke LocalBroadcastManager.registerReceiver() -- App Links tracking will not be enabled due to this exception", e5);
        }
    }

    private void a0(String str, String str2, String str3, JSONObject jSONObject, boolean z) throws JSONException {
        String str4;
        String str5;
        JSONObject jSONObjectD = D();
        String str6 = null;
        if (jSONObjectD != null) {
            try {
                str4 = (String) jSONObjectD.get("mp_lib");
                try {
                    str5 = (String) jSONObjectD.get("$lib_version");
                    str6 = str4;
                } catch (JSONException unused) {
                }
            } catch (JSONException unused2) {
                str4 = null;
            }
        } else {
            str5 = null;
        }
        str4 = str6;
        str6 = str5;
        JSONObject jSONObject2 = new JSONObject();
        if (str4 == null) {
            str4 = "Android";
        }
        jSONObject2.put("mp_lib", str4);
        jSONObject2.put("distinct_id", str3);
        if (str6 == null) {
            str6 = BuildConfig.MIXPANEL_VERSION;
        }
        jSONObject2.put("$lib_version", str6);
        jSONObject2.put("DevX", true);
        jSONObject2.put("Project Token", str3);
        if (jSONObject != null) {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                jSONObject2.put(next, jSONObject.get(next));
            }
        }
        this.f5056b.f(new com.mixpanel.android.mpmetrics.a.C0295a(str, jSONObject2, str2));
        if (z) {
            JSONObject jSONObject3 = new JSONObject();
            JSONObject jSONObject4 = new JSONObject();
            jSONObject4.put(str, 1);
            jSONObject3.put("$add", jSONObject4);
            jSONObject3.put("$token", str2);
            jSONObject3.put("$distinct_id", str3);
            this.f5056b.o(new com.mixpanel.android.mpmetrics.a.f(jSONObject3, str2));
        }
        this.f5056b.p(new com.mixpanel.android.mpmetrics.a.b(str2, false));
    }

    private void j0() throws JSONException {
        int iJ = this.g.j(this.d) + 1;
        this.g.P(this.d, iJ);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Debug Launch Count", iJ);
        a0("SDK Debug Launch", "metrics-1", this.d, jSONObject, true);
    }

    private void l0() throws JSONException {
        j0();
        m0();
    }

    private void m0() throws JSONException {
        if (this.g.w(this.d)) {
            return;
        }
        int i2 = (this.g.z(this.d) ? 1 : 0) + 0 + (this.g.y(this.d) ? 1 : 0) + (this.g.x(this.d) ? 1 : 0) + (this.g.A(this.d) ? 1 : 0);
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("Tracked", this.g.z(this.d));
        jSONObject.put("Identified", this.g.y(this.d));
        jSONObject.put("Aliased", this.g.x(this.d));
        jSONObject.put("Used People", this.g.A(this.d));
        if (i2 >= 3) {
            a0("SDK Implemented", "metrics-1", this.d, jSONObject, true);
            this.g.R(this.d);
        }
    }

    static void n(InterfaceC0297g interfaceC0297g) {
        synchronized (m) {
            Iterator<Map<Context, g>> it = m.values().iterator();
            while (it.hasNext()) {
                Iterator<g> it2 = it.next().values().iterator();
                while (it2.hasNext()) {
                    interfaceC0297g.a(it2.next());
                }
            }
        }
    }

    private static void o(Context context) {
        if (!(context instanceof Activity)) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "Context is not an instance of Activity. To detect inbound App Links, pass an instance of an Activity to getInstance.");
            return;
        }
        try {
            Class.forName("bolts.AppLinks").getMethod("getTargetUrlFromInboundIntent", Context.class, Intent.class).invoke(null, context, ((Activity) context).getIntent());
        } catch (ClassNotFoundException e2) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "Please install the Bolts library >= 1.1.2 to track App Links: " + e2.getMessage());
        } catch (IllegalAccessException e3) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "Unable to detect inbound App Links: " + e3.getMessage());
        } catch (NoSuchMethodException e4) {
            com.mixpanel.android.util.c.a("MixpanelAPI.AL", "Please install the Bolts library >= 1.1.2 to track App Links: " + e4.getMessage());
        } catch (InvocationTargetException e5) {
            com.mixpanel.android.util.c.b("MixpanelAPI.AL", "Failed to invoke bolts.AppLinks.getTargetUrlFromInboundIntent() -- Unable to detect inbound App Links", e5);
        }
    }

    public static g z(Context context, String str) {
        return A(context, str, false, null);
    }

    public h B() {
        return this.f5057e;
    }

    com.mixpanel.android.mpmetrics.i C(Context context, Future<SharedPreferences> future, String str) {
        return new com.mixpanel.android.mpmetrics.i(future, n.a(context, "com.mixpanel.android.mpmetrics.MixpanelAPI_" + str, new c()), n.a(context, "com.mixpanel.android.mpmetrics.MixpanelAPI.TimeEvents_" + str, null), n.a(context, "com.mixpanel.android.mpmetrics.Mixpanel", null));
    }

    public JSONObject D() {
        JSONObject jSONObject = new JSONObject();
        this.g.d(jSONObject);
        return jSONObject;
    }

    protected String E() {
        return this.g.n();
    }

    public boolean F() {
        return this.g.q(this.d);
    }

    public void G(String str) {
        I(str, true, true);
    }

    public void H(String str, boolean z) {
        I(str, true, z);
    }

    void L() {
        if (this.c.j()) {
            s();
        }
    }

    void M() {
        this.l.d();
    }

    public void N() {
        O(null, null);
    }

    public void O(String str, JSONObject jSONObject) {
        this.g.Z(false, this.d);
        if (str != null) {
            G(str);
        }
        h0("$opt_in", jSONObject);
    }

    public void P() {
        u().e(new com.mixpanel.android.mpmetrics.a.d(this.d));
        if (B().j()) {
            B().l();
            B().f();
        }
        this.g.f();
        synchronized (this.j) {
            this.j.clear();
            this.g.i();
        }
        this.g.g();
        this.g.Z(true, this.d);
    }

    @TargetApi(14)
    void U() {
        if (Build.VERSION.SDK_INT >= 14) {
            if (!(this.a.getApplicationContext() instanceof Application)) {
                com.mixpanel.android.util.c.e("MixpanelAPI.API", "Context is not an Application, Mixpanel won't be able to automatically flush on an app background.");
                return;
            }
            Application application = (Application) this.a.getApplicationContext();
            com.mixpanel.android.mpmetrics.h hVar = new com.mixpanel.android.mpmetrics.h(this, this.c);
            this.k = hVar;
            application.registerActivityLifecycleCallbacks(hVar);
        }
    }

    public void V(JSONObject jSONObject) {
        if (F()) {
            return;
        }
        this.g.K(jSONObject);
    }

    public void W(JSONObject jSONObject) {
        if (F()) {
            return;
        }
        this.g.L(jSONObject);
    }

    public void X(String str, Object obj) {
        if (F()) {
            return;
        }
        p0(new b(str, obj));
    }

    public void Y() {
        this.g.f();
        u().c(new com.mixpanel.android.mpmetrics.a.d(this.d));
        H(x(), false);
        s();
    }

    boolean Z() {
        return !this.c.d();
    }

    public void b0(boolean z) {
        this.c.w(z);
        JSONObject jSONObject = new JSONObject();
        if (J()) {
            try {
                jSONObject.put("Logging Enabled", z);
                a0("Toggle SDK Logging", "metrics-1", this.d, jSONObject, true);
            } catch (JSONException e2) {
                e2.printStackTrace();
            }
        }
    }

    public void c0(String str, Object obj) {
        if (F()) {
            return;
        }
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(obj);
        d0(str, arrayList);
    }

    public void d0(String str, List<Object> list) {
        if (F()) {
            return;
        }
        JSONArray jSONArray = new JSONArray();
        for (Object obj : list) {
            if (obj == null) {
                com.mixpanel.android.util.c.k("MixpanelAPI.API", "groupID must be non-null");
            } else {
                jSONArray.put(obj);
            }
        }
        try {
            V(new JSONObject().put(str, jSONArray));
            this.f5057e.p(str, jSONArray);
        } catch (JSONException unused) {
            com.mixpanel.android.util.c.k("MixpanelAPI.API", "groupKey must be non-null");
        }
    }

    public void e0(String str) {
        this.c.D(str);
    }

    public void f0(boolean z) {
        this.c.E(z);
    }

    public void g0(String str) {
        if (F()) {
            return;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.j) {
            this.j.put(str, Long.valueOf(jCurrentTimeMillis));
            this.g.e(str, Long.valueOf(jCurrentTimeMillis));
        }
    }

    public void h0(String str, JSONObject jSONObject) {
        if (F()) {
            return;
        }
        i0(str, jSONObject, false);
    }

    protected void i0(String str, JSONObject jSONObject, boolean z) {
        Long l;
        if (F()) {
            return;
        }
        if (!z || this.h.f()) {
            synchronized (this.j) {
                l = this.j.get(str);
                this.j.remove(str);
                this.g.M(str);
            }
            try {
                JSONObject jSONObject2 = new JSONObject();
                for (Map.Entry<String, String> entry : this.g.t().entrySet()) {
                    jSONObject2.put(entry.getKey(), entry.getValue());
                }
                this.g.d(jSONObject2);
                double dCurrentTimeMillis = System.currentTimeMillis() / 1000.0d;
                String strX = x();
                String strV = v();
                String strE = E();
                jSONObject2.put("time", System.currentTimeMillis());
                jSONObject2.put("distinct_id", strX);
                jSONObject2.put("$had_persisted_distinct_id", this.g.o());
                if (strV != null) {
                    jSONObject2.put("$device_id", strV);
                }
                if (strE != null) {
                    jSONObject2.put("$user_id", strE);
                }
                if (l != null) {
                    jSONObject2.put("$duration", dCurrentTimeMillis - (l.longValue() / 1000.0d));
                }
                if (jSONObject != null) {
                    Iterator<String> itKeys = jSONObject.keys();
                    while (itKeys.hasNext()) {
                        String next = itKeys.next();
                        jSONObject2.put(next, jSONObject.get(next));
                    }
                }
                this.f5056b.f(new com.mixpanel.android.mpmetrics.a.C0295a(str, jSONObject2, this.d, z, this.l.a()));
                if (!J() || str.startsWith("$")) {
                    return;
                }
                this.g.V(this.d);
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception tracking event " + str, e2);
            }
        }
    }

    public void k0(String str, Map<String, Object> map) {
        if (F()) {
            return;
        }
        if (map == null) {
            h0(str, null);
            return;
        }
        try {
            h0(str, new JSONObject(map));
        } catch (NullPointerException unused) {
            com.mixpanel.android.util.c.k("MixpanelAPI.API", "Can't have null keys in the properties of trackMap!");
        }
    }

    public void l(String str, Object obj) {
        if (F()) {
            return;
        }
        p0(new a(this, str, obj));
        this.f5057e.b(str, new JSONArray().put(obj));
    }

    public void m(String str, String str2) {
        if (F()) {
            return;
        }
        if (str2 == null) {
            str2 = x();
        }
        if (str.equals(str2)) {
            com.mixpanel.android.util.c.k("MixpanelAPI.API", "Attempted to alias identical distinct_ids " + str + ". Alias message will not be sent.");
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("alias", str);
            jSONObject.put("original", str2);
            h0("$create_alias", jSONObject);
            if (J()) {
                this.g.T(this.d);
            }
        } catch (JSONException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.API", "Failed to alias", e2);
        }
        s();
    }

    public void n0(String str, Map<String, Object> map, Map<String, Object> map2) {
        if (F()) {
            return;
        }
        if (map2 == null) {
            k0(str, map);
            return;
        }
        if (map == null) {
            k0(str, map2);
            return;
        }
        for (Map.Entry<String, Object> entry : map2.entrySet()) {
            if (entry.getValue() != null) {
                map.put(entry.getKey(), entry.getValue());
            }
        }
        k0(str, map);
    }

    public void o0(String str) {
        if (F()) {
            return;
        }
        this.g.c0(str);
    }

    public void p() {
        this.g.h();
    }

    public void p0(l lVar) {
        if (F()) {
            return;
        }
        this.g.d0(lVar);
    }

    com.mixpanel.android.mpmetrics.d q(String str) {
        return new com.mixpanel.android.mpmetrics.d(this.a, str);
    }

    public double r(String str) {
        Long l;
        long jCurrentTimeMillis = System.currentTimeMillis();
        synchronized (this.j) {
            l = this.j.get(str);
        }
        if (l == null) {
            return 0.0d;
        }
        return (jCurrentTimeMillis - l.longValue()) / 1000;
    }

    public void s() {
        if (F()) {
            return;
        }
        this.f5056b.p(new com.mixpanel.android.mpmetrics.a.b(this.d));
    }

    protected void t() {
        if (F()) {
            return;
        }
        this.f5056b.p(new com.mixpanel.android.mpmetrics.a.b(this.d, false));
    }

    com.mixpanel.android.mpmetrics.a u() {
        return com.mixpanel.android.mpmetrics.a.h(this.a);
    }

    public String v() {
        return this.g.k();
    }

    Context w() {
        return this.a;
    }

    public String x() {
        return this.g.m();
    }

    public e y(String str, Object obj) {
        String strK = K(str, obj);
        f fVar = this.f.get(strK);
        if (fVar == null) {
            fVar = new f(str, obj);
            this.f.put(strK, fVar);
        }
        if (fVar.a.equals(str) && fVar.f5060b.equals(obj)) {
            return fVar;
        }
        com.mixpanel.android.util.c.e("MixpanelAPI.API", "groups map key collision " + strK);
        f fVar2 = new f(str, obj);
        this.f.put(strK, fVar2);
        return fVar2;
    }

    g(Context context, Future<SharedPreferences> future, String str, com.mixpanel.android.mpmetrics.f fVar, boolean z, JSONObject jSONObject) {
        this.a = context;
        this.d = str;
        this.f5057e = new i(this, null);
        this.f = new HashMap();
        this.c = fVar;
        HashMap map = new HashMap();
        map.put("$android_lib_version", BuildConfig.MIXPANEL_VERSION);
        map.put("$android_os", "Android");
        String str2 = Build.VERSION.RELEASE;
        map.put("$android_os_version", str2 == null ? "UNKNOWN" : str2);
        String str3 = Build.MANUFACTURER;
        map.put("$android_manufacturer", str3 == null ? "UNKNOWN" : str3);
        String str4 = Build.BRAND;
        map.put("$android_brand", str4 == null ? "UNKNOWN" : str4);
        String str5 = Build.MODEL;
        map.put("$android_model", str5 != null ? str5 : "UNKNOWN");
        try {
            PackageInfo packageInfo = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0);
            map.put("$android_app_version", packageInfo.versionName);
            map.put("$android_app_version_code", Integer.toString(packageInfo.versionCode));
        } catch (PackageManager.NameNotFoundException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.API", "Exception getting app version name", e2);
        }
        this.i = Collections.unmodifiableMap(map);
        this.l = new j();
        this.f5056b = u();
        com.mixpanel.android.mpmetrics.i iVarC = C(context, future, str);
        this.g = iVarC;
        this.j = iVarC.v();
        if (z && (F() || !this.g.B(str))) {
            P();
        }
        if (jSONObject != null) {
            V(jSONObject);
        }
        this.h = q(str);
        String strR = this.g.r();
        this.h.e(strR == null ? this.g.m() : strR);
        boolean zExists = MPDbAdapter.s(this.a).r().exists();
        U();
        if (this.g.D(zExists, this.d)) {
            i0("$ae_first_open", null, true);
            this.g.S(this.d);
        }
        if (!this.c.e()) {
            this.f5056b.k(this.h);
        }
        if (Z()) {
            h0("$app_open", null);
        }
        if (!this.g.C(this.d)) {
            try {
                a0("Integration", "85053bf24bba75239b16a601d9387e17", str, null, false);
                this.g.Y(this.d);
            } catch (JSONException unused) {
            }
        }
        if (this.g.E((String) map.get("$android_app_version_code"))) {
            try {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("$ae_updated_version", map.get("$android_app_version"));
                i0("$ae_updated", jSONObject2, true);
            } catch (JSONException unused2) {
            }
        }
        if (J()) {
            try {
                if (this.d.length() == 32) {
                    l0();
                }
            } catch (JSONException unused3) {
            }
        }
        if (this.c.f()) {
            return;
        }
        com.mixpanel.android.mpmetrics.e.a();
    }
}
