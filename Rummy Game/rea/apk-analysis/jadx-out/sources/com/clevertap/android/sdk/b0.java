package com.clevertap.android.sdk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import com.clevertap.android.sdk.db.DBAdapter;
import com.xiaomi.mipush.sdk.Constants;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: LocalDataStore.java */
/* JADX INFO: loaded from: classes.dex */
public class b0 {
    private static long g;
    private final n c;
    private final Context d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DBAdapter f2468e;
    private final HashMap<String, Integer> a = new HashMap<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final HashMap<String, Object> f2467b = new HashMap<>();
    private final ExecutorService f = Executors.newFixedThreadPool(1);

    /* JADX INFO: compiled from: LocalDataStore.java */
    class a implements Runnable {
        final /* synthetic */ Context a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2469b;

        a(Context context, String str) {
            this.a = context;
            this.f2469b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (b0.this.f2468e == null) {
                b0.this.f2468e = new DBAdapter(this.a, b0.this.c);
            }
            synchronized (b0.this.f2467b) {
                try {
                    try {
                        JSONObject jSONObjectB = b0.this.f2468e.B(this.f2469b);
                        if (jSONObjectB == null) {
                            return;
                        }
                        Iterator<String> itKeys = jSONObjectB.keys();
                        while (itKeys.hasNext()) {
                            try {
                                String next = itKeys.next();
                                Object obj = jSONObjectB.get(next);
                                if (obj instanceof JSONObject) {
                                    b0.this.f2467b.put(next, jSONObjectB.getJSONObject(next));
                                } else if (obj instanceof JSONArray) {
                                    b0.this.f2467b.put(next, jSONObjectB.getJSONArray(next));
                                } else {
                                    b0.this.f2467b.put(next, obj);
                                }
                            } catch (JSONException unused) {
                            }
                        }
                        b0.this.q().s(b0.this.p(), "Local Data Store - Inflated local profile " + b0.this.f2467b.toString());
                    } catch (Throwable unused2) {
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    /* JADX INFO: compiled from: LocalDataStore.java */
    class b implements Runnable {
        final /* synthetic */ String a;

        b(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (b0.this.f2467b) {
                long jM = b0.this.f2468e.M(this.a, new JSONObject(b0.this.f2467b));
                b0.this.q().s(b0.this.p(), "Persist Local Profile complete with status " + jM + " for id " + this.a);
            }
        }
    }

    /* JADX INFO: compiled from: LocalDataStore.java */
    class c implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Runnable f2471b;

        c(String str, Runnable runnable) {
            this.a = str;
            this.f2471b = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            long unused = b0.g = Thread.currentThread().getId();
            try {
                b0.this.q().s(b0.this.p(), "Local Data Store Executor service: Starting task - " + this.a);
                this.f2471b.run();
            } catch (Throwable th) {
                b0.this.q().t(b0.this.p(), "Executor service: Failed to complete the scheduled task", th);
            }
        }
    }

    b0(Context context, n nVar) {
        this.d = context;
        this.c = nVar;
        A(context);
    }

    private void A(Context context) {
        F("LocalDataStore#inflateLocalProfileAsync", new a(context, this.c.d()));
    }

    private boolean B() {
        return this.c.u();
    }

    @SuppressLint({"CommitPrefEdits"})
    private void C(Context context, JSONObject jSONObject) {
        String str;
        try {
            String string = jSONObject.getString("evtName");
            if (string == null) {
                return;
            }
            if (this.c.s()) {
                str = "local_events";
            } else {
                str = "local_events:" + this.c.d();
            }
            SharedPreferences sharedPreferencesH = g0.h(context, str);
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            com.clevertap.android.sdk.events.b bVarN = n(string, y(string, o(iCurrentTimeMillis, iCurrentTimeMillis, 0), str));
            String strO = o(bVarN.b(), iCurrentTimeMillis, bVarN.a() + 1);
            SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
            editorEdit.putString(S(string), strO);
            g0.l(editorEdit);
        } catch (Throwable th) {
            q().t(p(), "Failed to persist event locally", th);
        }
    }

    private void E() {
        F("LocalDataStore#persistLocalProfileAsync", new b(this.c.d()));
    }

    private void F(String str, Runnable runnable) {
        try {
            if (Thread.currentThread().getId() == g) {
                runnable.run();
            } else {
                this.f.submit(new c(str, runnable));
            }
        } catch (Throwable th) {
            q().t(p(), "Failed to submit task to the executor service", th);
        }
    }

    private boolean G(Object obj) {
        if (obj == null) {
            return true;
        }
        boolean z = (obj instanceof String) && ((String) obj).trim().length() == 0;
        if (obj instanceof JSONArray) {
            return ((JSONArray) obj).length() <= 0;
        }
        return z;
    }

    private Boolean H(Object obj, Object obj2) {
        return Boolean.valueOf(T(obj).equals(T(obj2)));
    }

    private void J(String str, Boolean bool, boolean z) {
        if (str == null) {
            return;
        }
        try {
            b(str);
            if (!bool.booleanValue()) {
                X(str);
            }
        } catch (Throwable unused) {
        }
        if (z) {
            E();
        }
    }

    private void K() {
        synchronized (this.a) {
            this.a.clear();
        }
        synchronized (this.f2467b) {
            this.f2467b.clear();
        }
        this.f2468e.I(z());
    }

    private void M(Context context, int i) {
        g0.o(context, S("local_cache_expires_in"), i);
    }

    private void O(String str, Object obj, Boolean bool, boolean z) {
        if (str == null || obj == null) {
            return;
        }
        try {
            c(str, obj);
            if (!bool.booleanValue()) {
                X(str);
            }
        } catch (Throwable unused) {
        }
        if (z) {
            E();
        }
    }

    private void Q(JSONObject jSONObject, Boolean bool) {
        if (jSONObject == null) {
            return;
        }
        try {
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                O(string, jSONObject.get(string), bool, false);
            }
            E();
        } catch (Throwable th) {
            q().t(p(), "Failed to set profile fields", th);
        }
    }

    private Boolean R(String str, int i) {
        if (i <= 0) {
            i = (int) (System.currentTimeMillis() / 1000);
        }
        Integer numV = v(str);
        return Boolean.valueOf(numV != null && numV.intValue() > i);
    }

    private String S(String str) {
        return str + Constants.COLON_SEPARATOR + this.c.d();
    }

    private String T(Object obj) {
        return obj == null ? "" : obj.toString();
    }

    private JSONObject U(Context context, JSONObject jSONObject) {
        String str;
        b0 b0Var = this;
        try {
            if (b0Var.c.s()) {
                str = "local_events";
            } else {
                str = "local_events:" + b0Var.c.d();
            }
            String str2 = str;
            SharedPreferences sharedPreferencesH = g0.h(context, str2);
            Iterator<String> itKeys = jSONObject.keys();
            SharedPreferences.Editor editorEdit = sharedPreferencesH.edit();
            JSONObject jSONObject2 = null;
            while (itKeys.hasNext()) {
                String string = itKeys.next().toString();
                com.clevertap.android.sdk.events.b bVarN = b0Var.n(string, b0Var.y(string, b0Var.o(0, 0, 0), str2));
                JSONArray jSONArray = jSONObject.getJSONArray(string);
                if (jSONArray == null || jSONArray.length() < 3) {
                    q().s(p(), "Corrupted upstream event detail");
                } else {
                    try {
                        int i = jSONArray.getInt(0);
                        int i2 = jSONArray.getInt(1);
                        int i3 = jSONArray.getInt(2);
                        if (i > bVarN.a()) {
                            editorEdit.putString(b0Var.S(string), b0Var.o(i2, i3, i));
                            q().s(p(), "Accepted update for event " + string + " from upstream");
                            jSONObject2 = jSONObject2;
                            if (jSONObject2 == null) {
                                try {
                                    jSONObject2 = new JSONObject();
                                    jSONObject2 = jSONObject2;
                                } catch (Throwable th) {
                                    q().t(p(), "Couldn't set event updates", th);
                                }
                            }
                            JSONObject jSONObject3 = new JSONObject();
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("oldValue", bVarN.a());
                            jSONObject4.put("newValue", i);
                            jSONObject3.put("count", jSONObject4);
                            JSONObject jSONObject5 = new JSONObject();
                            jSONObject5.put("oldValue", bVarN.b());
                            jSONObject5.put("newValue", jSONArray.getInt(1));
                            jSONObject3.put("firstTime", jSONObject5);
                            JSONObject jSONObject6 = new JSONObject();
                            jSONObject6.put("oldValue", bVarN.c());
                            jSONObject6.put("newValue", jSONArray.getInt(2));
                            jSONObject3.put("lastTime", jSONObject6);
                            jSONObject2.put(string, jSONObject3);
                        } else {
                            q().s(p(), "Rejected update for event " + string + " from upstream");
                        }
                    } catch (Throwable unused) {
                        q().s(p(), "Failed to parse upstream event message: " + jSONArray.toString());
                    }
                }
                b0Var = this;
                jSONObject2 = jSONObject2;
            }
            g0.l(editorEdit);
            return jSONObject2;
        } catch (Throwable th2) {
            q().t(p(), "Couldn't sync events from upstream", th2);
            return null;
        }
    }

    private JSONObject V(JSONObject jSONObject) {
        JSONObject jSONObject2 = new JSONObject();
        if (jSONObject == null || jSONObject.length() <= 0) {
            return jSONObject2;
        }
        try {
            JSONObject jSONObject3 = new JSONObject();
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                try {
                    String string = itKeys.next().toString();
                    if (R(string, iCurrentTimeMillis).booleanValue()) {
                        q().s(p(), "Rejecting upstream value for key " + string + " because our local cache prohibits it");
                    } else {
                        Object objX = x(string);
                        Object obj = jSONObject.get(string);
                        if (G(obj)) {
                            obj = null;
                        }
                        if (!H(obj, objX).booleanValue()) {
                            if (obj != null) {
                                try {
                                    jSONObject3.put(string, obj);
                                } catch (Throwable th) {
                                    q().t(p(), "Failed to set profile updates", th);
                                }
                            } else {
                                J(string, Boolean.TRUE, true);
                            }
                            JSONObject jSONObjectK = k(objX, obj);
                            if (jSONObjectK != null) {
                                jSONObject2.put(string, jSONObjectK);
                            }
                        }
                    }
                } catch (Throwable th2) {
                    q().t(p(), "Failed to update profile field", th2);
                }
            }
            if (jSONObject3.length() > 0) {
                Q(jSONObject3, Boolean.TRUE);
            }
            return jSONObject2;
        } catch (Throwable th3) {
            q().t(p(), "Failed to sync remote profile", th3);
            return null;
        }
    }

    private void X(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.a) {
            this.a.put(str, Integer.valueOf(l()));
        }
    }

    private Object a(String str) {
        Object obj;
        if (str == null) {
            return null;
        }
        synchronized (this.f2467b) {
            try {
                obj = this.f2467b.get(str);
            } catch (Throwable th) {
                q().t(p(), "Failed to retrieve local profile property", th);
                return null;
            }
        }
        return obj;
    }

    private void b(String str) {
        if (str == null) {
            return;
        }
        synchronized (this.f2467b) {
            try {
                this.f2467b.remove(str);
            } catch (Throwable th) {
                q().t(p(), "Failed to remove local profile value for key " + str, th);
            }
        }
    }

    private void c(String str, Object obj) {
        if (str == null || obj == null) {
            return;
        }
        synchronized (this.f2467b) {
            this.f2467b.put(str, obj);
        }
    }

    private JSONObject k(Object obj, Object obj2) {
        if (obj == null && obj2 == null) {
            return null;
        }
        JSONObject jSONObject = new JSONObject();
        if (obj2 == null) {
            try {
                obj2 = -1;
            } catch (Throwable th) {
                q().t(p(), "Failed to create profile changed values object", th);
                return null;
            }
        }
        jSONObject.put("newValue", obj2);
        if (obj != null) {
            jSONObject.put("oldValue", obj);
        }
        return jSONObject;
    }

    private int l() {
        return ((int) (System.currentTimeMillis() / 1000)) + u(0);
    }

    private com.clevertap.android.sdk.events.b n(String str, String str2) {
        if (str2 == null) {
            return null;
        }
        String[] strArrSplit = str2.split("\\|");
        return new com.clevertap.android.sdk.events.b(Integer.parseInt(strArrSplit[0]), Integer.parseInt(strArrSplit[1]), Integer.parseInt(strArrSplit[2]), str);
    }

    private String o(int i, int i2, int i3) {
        return i3 + "|" + i + "|" + i2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String p() {
        return this.c.d();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 q() {
        return this.c.m();
    }

    private int t(String str, int i) {
        if (!this.c.s()) {
            return g0.c(this.d, S(str), i);
        }
        int iC = g0.c(this.d, S(str), -1000);
        return iC != -1000 ? iC : g0.c(this.d, str, i);
    }

    private int u(int i) {
        return t("local_cache_expires_in", i);
    }

    private Integer v(String str) {
        Integer num;
        if (str == null) {
            return 0;
        }
        synchronized (this.a) {
            num = this.a.get(str);
        }
        return num;
    }

    private String y(String str, String str2, String str3) {
        if (!this.c.s()) {
            return g0.j(this.d, str3, S(str), str2);
        }
        String strJ = g0.j(this.d, str3, S(str), str2);
        return strJ != null ? strJ : g0.j(this.d, str3, str, str2);
    }

    private String z() {
        return this.c.d();
    }

    public void D(Context context, JSONObject jSONObject, int i) {
        if (jSONObject != null && i == 4) {
            try {
                C(context, jSONObject);
            } catch (Throwable th) {
                q().t(p(), "Failed to sync with upstream", th);
            }
        }
    }

    void I(String str) {
        J(str, Boolean.FALSE, true);
    }

    public void L(JSONObject jSONObject) {
        try {
            if (!this.c.u()) {
                jSONObject.put("dsync", false);
                return;
            }
            String string = jSONObject.getString("type");
            if ("event".equals(string) && "App Launched".equals(jSONObject.getString("evtName"))) {
                q().s(p(), "Local cache needs to be updated (triggered by App Launched)");
                jSONObject.put("dsync", true);
                return;
            }
            if ("profile".equals(string)) {
                jSONObject.put("dsync", true);
                q().s(p(), "Local cache needs to be updated (profile event)");
                return;
            }
            int iCurrentTimeMillis = (int) (System.currentTimeMillis() / 1000);
            if (t("local_cache_last_update", iCurrentTimeMillis) + u(1200) < iCurrentTimeMillis) {
                jSONObject.put("dsync", true);
                q().s(p(), "Local cache needs to be updated");
            } else {
                jSONObject.put("dsync", false);
                q().s(p(), "Local cache doesn't need to be updated");
            }
        } catch (Throwable th) {
            q().t(p(), "Failed to sync with upstream", th);
        }
    }

    void N(String str, Object obj) {
        O(str, obj, Boolean.FALSE, true);
    }

    void P(JSONObject jSONObject) {
        Q(jSONObject, Boolean.FALSE);
    }

    public void W(Context context, JSONObject jSONObject) {
        JSONObject jSONObjectV;
        Object jSONArray;
        try {
            if (jSONObject.has("evpr")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("evpr");
                h0 h0VarK0 = null;
                if (jSONObject2.has("profile")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("profile");
                    if (jSONObject3.has("_custom")) {
                        JSONObject jSONObject4 = jSONObject3.getJSONObject("_custom");
                        jSONObject3.remove("_custom");
                        Iterator<String> itKeys = jSONObject4.keys();
                        while (itKeys.hasNext()) {
                            String string = itKeys.next().toString();
                            try {
                                try {
                                    jSONArray = jSONObject4.getJSONArray(string);
                                } catch (Throwable unused) {
                                    jSONArray = jSONObject4.get(string);
                                }
                            } catch (JSONException unused2) {
                                jSONArray = null;
                            }
                            if (jSONArray != null) {
                                jSONObject3.put(string, jSONArray);
                            }
                        }
                    }
                    jSONObjectV = V(jSONObject3);
                } else {
                    jSONObjectV = null;
                }
                JSONObject jSONObjectU = jSONObject2.has("events") ? U(context, jSONObject2.getJSONObject("events")) : null;
                if (jSONObject2.has("expires_in")) {
                    M(context, jSONObject2.getInt("expires_in"));
                }
                g0.o(context, S("local_cache_last_update"), (int) (System.currentTimeMillis() / 1000));
                boolean z = true;
                Boolean boolValueOf = Boolean.valueOf(jSONObjectV != null && jSONObjectV.length() > 0);
                if (jSONObjectU == null || jSONObjectU.length() <= 0) {
                    z = false;
                }
                Boolean boolValueOf2 = Boolean.valueOf(z);
                if (boolValueOf.booleanValue() || boolValueOf2.booleanValue()) {
                    JSONObject jSONObject5 = new JSONObject();
                    if (boolValueOf.booleanValue()) {
                        jSONObject5.put("profile", jSONObjectV);
                    }
                    if (boolValueOf2.booleanValue()) {
                        jSONObject5.put("events", jSONObjectU);
                    }
                    try {
                        CleverTapAPI cleverTapAPIT = CleverTapAPI.T(context);
                        if (cleverTapAPIT != null) {
                            h0VarK0 = cleverTapAPIT.k0();
                        }
                    } catch (Throwable unused3) {
                    }
                    if (h0VarK0 != null) {
                        try {
                            h0VarK0.profileDataUpdated(jSONObject5);
                        } catch (Throwable th) {
                            q().t(p(), "Execution of sync listener failed", th);
                        }
                    }
                }
            }
        } catch (Throwable th2) {
            q().t(p(), "Failed to sync with upstream", th2);
        }
    }

    public void m() {
        K();
    }

    com.clevertap.android.sdk.events.b r(String str) {
        String str2;
        try {
            if (!B()) {
                return null;
            }
            if (this.c.s()) {
                str2 = "local_events";
            } else {
                str2 = "local_events:" + this.c.d();
            }
            return n(str, y(str, null, str2));
        } catch (Throwable th) {
            q().t(p(), "Failed to retrieve local event detail", th);
            return null;
        }
    }

    Map<String, com.clevertap.android.sdk.events.b> s(Context context) {
        try {
            Map<String, ?> all = g0.h(context, this.c.s() ? "local_events" : "local_events:" + this.c.d()).getAll();
            HashMap map = new HashMap();
            for (String str : all.keySet()) {
                map.put(str, n(str, all.get(str).toString()));
            }
            return map;
        } catch (Throwable th) {
            q().t(p(), "Failed to retrieve local event history", th);
            return null;
        }
    }

    Object w(String str) {
        return x(str);
    }

    Object x(String str) {
        return a(str);
    }
}
