package com.mixpanel.android.mpmetrics;

import android.annotation.SuppressLint;
import android.content.SharedPreferences;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: PersistentIdentity.java */
/* JADX INFO: loaded from: classes2.dex */
@SuppressLint({"CommitPrefEdits"})
class i {
    private static Integer p = null;
    private static Boolean q = null;
    private static boolean r = true;
    private static final Object s = new Object();
    private final Future<SharedPreferences> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Future<SharedPreferences> f5063b;
    private final Future<SharedPreferences> c;
    private final Future<SharedPreferences> d;
    private String j;
    private boolean k;
    private String l;
    private String m;
    private boolean n;
    private Boolean o;
    private final Object g = new Object();
    private JSONObject f = null;
    private Map<String, String> h = null;
    private boolean i = false;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final SharedPreferences.OnSharedPreferenceChangeListener f5064e = new a();

    /* JADX INFO: compiled from: PersistentIdentity.java */
    class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            synchronized (i.s) {
                i.this.I();
                boolean unused = i.r = false;
            }
        }
    }

    public i(Future<SharedPreferences> future, Future<SharedPreferences> future2, Future<SharedPreferences> future3, Future<SharedPreferences> future4) {
        this.f5063b = future;
        this.a = future2;
        this.c = future3;
        this.d = future4;
    }

    private void G() {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = this.a.get();
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot read distinct ids from sharedPreferences.", e2);
            sharedPreferences = null;
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot read distinct ids from sharedPreferences.", e3.getCause());
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return;
        }
        this.j = sharedPreferences.getString("events_distinct_id", null);
        this.k = sharedPreferences.getBoolean("events_user_id_present", false);
        this.l = sharedPreferences.getString("people_distinct_id", null);
        this.m = sharedPreferences.getString("anonymous_id", null);
        this.n = sharedPreferences.getBoolean("had_persisted_distinct_id", false);
        if (this.j == null) {
            String string = UUID.randomUUID().toString();
            this.m = string;
            this.j = string;
            this.k = false;
            f0();
        }
        this.i = true;
    }

    private void H(String str) {
        SharedPreferences sharedPreferences;
        try {
            sharedPreferences = this.d.get();
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot read opt out flag from sharedPreferences.", e2);
            sharedPreferences = null;
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot read opt out flag from sharedPreferences.", e3.getCause());
            sharedPreferences = null;
        }
        if (sharedPreferences == null) {
            return;
        }
        this.o = Boolean.valueOf(sharedPreferences.getBoolean("opt_out_" + str, false));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I() {
        this.h = new HashMap();
        try {
            SharedPreferences sharedPreferences = this.f5063b.get();
            sharedPreferences.unregisterOnSharedPreferenceChangeListener(this.f5064e);
            sharedPreferences.registerOnSharedPreferenceChangeListener(this.f5064e);
            for (Map.Entry<String, ?> entry : sharedPreferences.getAll().entrySet()) {
                this.h.put(entry.getKey(), entry.getValue().toString());
            }
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e3.getCause());
        }
    }

    private void J() {
        JSONObject jSONObject;
        try {
            try {
                try {
                    String string = this.a.get().getString("super_properties", "{}");
                    com.mixpanel.android.util.c.i("MixpanelAPI.PIdentity", "Loading Super Properties " + string);
                    JSONObject jSONObject2 = new JSONObject(string);
                    this.f = jSONObject2;
                    if (jSONObject2 == null) {
                        jSONObject = new JSONObject();
                        this.f = jSONObject;
                    }
                } catch (InterruptedException e2) {
                    com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot load superProperties from SharedPreferences.", e2);
                    if (this.f == null) {
                        jSONObject = new JSONObject();
                    }
                }
            } catch (ExecutionException e3) {
                com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot load superProperties from SharedPreferences.", e3.getCause());
                if (this.f == null) {
                    jSONObject = new JSONObject();
                }
            } catch (JSONException unused) {
                com.mixpanel.android.util.c.c("MixpanelAPI.PIdentity", "Cannot parse stored superProperties");
                b0();
                if (this.f == null) {
                    jSONObject = new JSONObject();
                }
            }
        } catch (Throwable th) {
            if (this.f == null) {
                this.f = new JSONObject();
            }
            throw th;
        }
    }

    private synchronized void O(String str, String str2, boolean z) {
        try {
            SharedPreferences.Editor editorEdit = this.d.get().edit();
            editorEdit.putBoolean(str + str2, z);
            e0(editorEdit);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel from shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e3.getCause());
        }
    }

    private synchronized void X(String str, String str2, int i) {
        try {
            SharedPreferences.Editor editorEdit = this.d.get().edit();
            editorEdit.putInt(str + str2, i);
            e0(editorEdit);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel from shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e3.getCause());
        }
    }

    private void b0() {
        JSONObject jSONObject = this.f;
        if (jSONObject == null) {
            com.mixpanel.android.util.c.c("MixpanelAPI.PIdentity", "storeSuperProperties should not be called with uninitialized superPropertiesCache.");
            return;
        }
        String string = jSONObject.toString();
        com.mixpanel.android.util.c.i("MixpanelAPI.PIdentity", "Storing Super Properties " + string);
        try {
            SharedPreferences.Editor editorEdit = this.a.get().edit();
            editorEdit.putString("super_properties", string);
            e0(editorEdit);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot store superProperties in shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot store superProperties in shared preferences.", e3.getCause());
        }
    }

    private static void e0(SharedPreferences.Editor editor) {
        editor.apply();
    }

    private void f0() {
        try {
            SharedPreferences.Editor editorEdit = this.a.get().edit();
            editorEdit.putString("events_distinct_id", this.j);
            editorEdit.putBoolean("events_user_id_present", this.k);
            editorEdit.putString("people_distinct_id", this.l);
            editorEdit.putString("anonymous_id", this.m);
            editorEdit.putBoolean("had_persisted_distinct_id", this.n);
            e0(editorEdit);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't write distinct ids to shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't write distinct ids to shared preferences.", e3.getCause());
        }
    }

    private void g0(String str) {
        try {
            SharedPreferences.Editor editorEdit = this.d.get().edit();
            editorEdit.putBoolean("opt_out_" + str, this.o.booleanValue());
            e0(editorEdit);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't write opt-out shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't write opt-out shared preferences.", e3.getCause());
        }
    }

    private synchronized boolean l(String str, String str2) {
        boolean z;
        z = false;
        try {
            z = this.d.get().getBoolean(str + str2, false);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't read internal Mixpanel from shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't read internal Mixpanel shared preferences.", e3.getCause());
        }
        return z;
    }

    private synchronized int p(String str, String str2) {
        int i;
        i = 0;
        try {
            i = this.d.get().getInt(str + str2, 0);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't read internal Mixpanel from shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't read internal Mixpanel shared preferences.", e3.getCause());
        }
        return i;
    }

    public static String s(SharedPreferences sharedPreferences) {
        return sharedPreferences.getString("people_distinct_id", null);
    }

    private JSONObject u() {
        if (this.f == null) {
            J();
        }
        return this.f;
    }

    public synchronized boolean A(String str) {
        return l(str, "mpHasDebugUsedPeople");
    }

    protected boolean B(String str) {
        try {
            return this.d.get().contains("opt_out_" + str);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't read opt-out shared preferences.", e2);
            return false;
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't read opt-out shared preferences.", e3.getCause());
            return false;
        }
    }

    public synchronized boolean C(String str) {
        boolean z;
        z = false;
        try {
            z = this.d.get().getBoolean(str, false);
        } catch (InterruptedException e2) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't read internal Mixpanel from shared preferences.", e2);
        } catch (ExecutionException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't read internal Mixpanel shared preferences.", e3.getCause());
        }
        return z;
    }

    public synchronized boolean D(boolean z, String str) {
        if (q == null) {
            try {
                if (this.d.get().getBoolean("has_launched_" + str, false)) {
                    q = Boolean.FALSE;
                } else {
                    Boolean boolValueOf = Boolean.valueOf(z ? false : true);
                    q = boolValueOf;
                    if (!boolValueOf.booleanValue()) {
                        S(str);
                    }
                }
            } catch (InterruptedException unused) {
                q = Boolean.FALSE;
            } catch (ExecutionException unused2) {
                q = Boolean.FALSE;
            }
        }
        return q.booleanValue();
    }

    public synchronized boolean E(String str) {
        if (str == null) {
            return false;
        }
        try {
            Integer numValueOf = Integer.valueOf(str);
            try {
                try {
                    if (p == null) {
                        Integer numValueOf2 = Integer.valueOf(this.d.get().getInt("latest_version_code", -1));
                        p = numValueOf2;
                        if (numValueOf2.intValue() == -1) {
                            p = numValueOf;
                            SharedPreferences.Editor editorEdit = this.d.get().edit();
                            editorEdit.putInt("latest_version_code", numValueOf.intValue());
                            e0(editorEdit);
                        }
                    }
                    if (p.intValue() < numValueOf.intValue()) {
                        SharedPreferences.Editor editorEdit2 = this.d.get().edit();
                        editorEdit2.putInt("latest_version_code", numValueOf.intValue());
                        e0(editorEdit2);
                        return true;
                    }
                } catch (InterruptedException e2) {
                    com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel from shared preferences.", e2);
                }
            } catch (ExecutionException e3) {
                com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e3.getCause());
            }
            return false;
        } catch (Throwable th) {
            throw th;
        }
    }

    public synchronized void F() {
        if (!this.i) {
            G();
        }
        this.k = true;
        f0();
    }

    public void K(JSONObject jSONObject) {
        synchronized (this.g) {
            JSONObject jSONObjectU = u();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObjectU.put(next, jSONObject.get(next));
                } catch (JSONException e2) {
                    com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Exception registering super property.", e2);
                }
            }
            b0();
        }
    }

    public void L(JSONObject jSONObject) {
        synchronized (this.g) {
            JSONObject jSONObjectU = u();
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                if (!jSONObjectU.has(next)) {
                    try {
                        jSONObjectU.put(next, jSONObject.get(next));
                    } catch (JSONException e2) {
                        com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Exception registering super property.", e2);
                    }
                }
            }
            b0();
        }
    }

    public void M(String str) {
        try {
            SharedPreferences.Editor editorEdit = this.c.get().edit();
            editorEdit.remove(str);
            e0(editorEdit);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        } catch (ExecutionException e3) {
            e3.printStackTrace();
        }
    }

    public synchronized void N(String str) {
        if (!this.i) {
            G();
        }
        if (this.m != null) {
            return;
        }
        this.m = str;
        this.n = true;
        f0();
    }

    public synchronized void P(String str, int i) {
        X(str, "mpDebugInitCount", i);
    }

    public synchronized void Q(String str) {
        if (!this.i) {
            G();
        }
        this.j = str;
        f0();
    }

    public synchronized void R(String str) {
        O(str, "mpHasImplemented", true);
    }

    public synchronized void S(String str) {
        try {
            try {
                SharedPreferences.Editor editorEdit = this.d.get().edit();
                editorEdit.putBoolean("has_launched_" + str, true);
                e0(editorEdit);
            } catch (ExecutionException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e2.getCause());
            }
        } catch (InterruptedException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e3);
        }
    }

    public synchronized void T(String str) {
        O(str, "mpHasDebugAliased", true);
    }

    public synchronized void U(String str) {
        O(str, "mpHasDebugIdentified", true);
    }

    public synchronized void V(String str) {
        O(str, "mpHasDebugTracked", true);
    }

    public synchronized void W(String str) {
        O(str, "mpHasDebugUsedPeople", true);
    }

    public synchronized void Y(String str) {
        try {
            try {
                SharedPreferences.Editor editorEdit = this.d.get().edit();
                editorEdit.putBoolean(str, true);
                e0(editorEdit);
            } catch (ExecutionException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel shared preferences.", e2.getCause());
            }
        } catch (InterruptedException e3) {
            com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Couldn't write internal Mixpanel from shared preferences.", e3);
        }
    }

    public synchronized void Z(boolean z, String str) {
        this.o = Boolean.valueOf(z);
        g0(str);
    }

    public synchronized void a0(String str) {
        if (!this.i) {
            G();
        }
        this.l = str;
        f0();
    }

    public void c0(String str) {
        synchronized (this.g) {
            u().remove(str);
            b0();
        }
    }

    public void d(JSONObject jSONObject) {
        synchronized (this.g) {
            JSONObject jSONObjectU = u();
            Iterator<String> itKeys = jSONObjectU.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                try {
                    jSONObject.put(next, jSONObjectU.get(next));
                } catch (JSONException e2) {
                    com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Object read from one JSON Object cannot be written to another", e2);
                }
            }
        }
    }

    public void d0(l lVar) {
        synchronized (this.g) {
            JSONObject jSONObjectU = u();
            JSONObject jSONObject = new JSONObject();
            try {
                Iterator<String> itKeys = jSONObjectU.keys();
                while (itKeys.hasNext()) {
                    String next = itKeys.next();
                    jSONObject.put(next, jSONObjectU.get(next));
                }
                JSONObject jSONObjectA = lVar.a(jSONObject);
                if (jSONObjectA == null) {
                    com.mixpanel.android.util.c.k("MixpanelAPI.PIdentity", "An update to Mixpanel's super properties returned null, and will have no effect.");
                } else {
                    this.f = jSONObjectA;
                    b0();
                }
            } catch (JSONException e2) {
                com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Can't copy from one JSONObject to another", e2);
            }
        }
    }

    public void e(String str, Long l) {
        try {
            SharedPreferences.Editor editorEdit = this.c.get().edit();
            editorEdit.putLong(str, l.longValue());
            e0(editorEdit);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        } catch (ExecutionException e3) {
            e3.printStackTrace();
        }
    }

    public synchronized void f() {
        try {
            SharedPreferences.Editor editorEdit = this.a.get().edit();
            editorEdit.clear();
            e0(editorEdit);
            J();
            G();
        } catch (InterruptedException e2) {
            throw new RuntimeException(e2.getCause());
        } catch (ExecutionException e3) {
            throw new RuntimeException(e3.getCause());
        }
    }

    public void g() {
        synchronized (s) {
            try {
                try {
                    SharedPreferences.Editor editorEdit = this.f5063b.get().edit();
                    editorEdit.clear();
                    e0(editorEdit);
                } catch (ExecutionException e2) {
                    com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e2.getCause());
                }
            } catch (InterruptedException e3) {
                com.mixpanel.android.util.c.d("MixpanelAPI.PIdentity", "Cannot load referrer properties from shared preferences.", e3);
            }
        }
    }

    public void h() {
        synchronized (this.g) {
            this.f = new JSONObject();
            b0();
        }
    }

    public void i() {
        try {
            SharedPreferences.Editor editorEdit = this.c.get().edit();
            editorEdit.clear();
            e0(editorEdit);
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        } catch (ExecutionException e3) {
            e3.printStackTrace();
        }
    }

    public synchronized int j(String str) {
        return p(str, "mpDebugInitCount");
    }

    public synchronized String k() {
        if (!this.i) {
            G();
        }
        return this.m;
    }

    public synchronized String m() {
        if (!this.i) {
            G();
        }
        return this.j;
    }

    public synchronized String n() {
        if (!this.i) {
            G();
        }
        if (!this.k) {
            return null;
        }
        return this.j;
    }

    public synchronized boolean o() {
        if (!this.i) {
            G();
        }
        return this.n;
    }

    public synchronized boolean q(String str) {
        if (this.o == null) {
            H(str);
        }
        return this.o.booleanValue();
    }

    public synchronized String r() {
        if (!this.i) {
            G();
        }
        return this.l;
    }

    public Map<String, String> t() {
        synchronized (s) {
            if (r || this.h == null) {
                I();
                r = false;
            }
        }
        return this.h;
    }

    public Map<String, Long> v() {
        HashMap map = new HashMap();
        try {
            for (Map.Entry<String, ?> entry : this.c.get().getAll().entrySet()) {
                map.put(entry.getKey(), Long.valueOf(entry.getValue().toString()));
            }
        } catch (InterruptedException e2) {
            e2.printStackTrace();
        } catch (ExecutionException e3) {
            e3.printStackTrace();
        }
        return map;
    }

    public synchronized boolean w(String str) {
        return l(str, "mpHasImplemented");
    }

    public synchronized boolean x(String str) {
        return l(str, "mpHasDebugAliased");
    }

    public synchronized boolean y(String str) {
        return l(str, "mpHasDebugIdentified");
    }

    public synchronized boolean z(String str) {
        return l(str, "mpHasDebugTracked");
    }
}
