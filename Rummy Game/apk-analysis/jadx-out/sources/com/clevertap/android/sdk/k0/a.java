package com.clevertap.android.sdk.k0;

import android.text.TextUtils;
import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.n;
import com.clevertap.android.sdk.task.Task;
import com.clevertap.android.sdk.task.g;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: CTFeatureFlagsController.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    String f2572b;
    final com.clevertap.android.sdk.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final com.clevertap.android.sdk.d f2573e;
    com.clevertap.android.sdk.p0.b f;
    boolean c = false;
    private final Map<String, Boolean> g = Collections.synchronizedMap(new HashMap());

    /* JADX INFO: renamed from: com.clevertap.android.sdk.k0.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CTFeatureFlagsController.java */
    class CallableC0157a implements Callable<Void> {
        CallableC0157a() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                a.this.d.a();
                return null;
            } catch (Exception e2) {
                a.this.j().s(a.this.l(), e2.getLocalizedMessage());
                return null;
            }
        }
    }

    /* JADX INFO: compiled from: CTFeatureFlagsController.java */
    class b implements g<Boolean> {
        b() {
        }

        @Override // com.clevertap.android.sdk.task.g
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            a.this.c = bool.booleanValue();
        }
    }

    /* JADX INFO: compiled from: CTFeatureFlagsController.java */
    class c implements Callable<Boolean> {
        c() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Boolean call() {
            Boolean bool;
            synchronized (this) {
                a.this.j().s(a.this.l(), "Feature flags init is called");
                String strI = a.this.i();
                try {
                    a.this.g.clear();
                    String strC = a.this.f.c(strI);
                    if (TextUtils.isEmpty(strC)) {
                        a.this.j().s(a.this.l(), "Feature flags file is empty-" + strI);
                    } else {
                        JSONArray jSONArray = new JSONObject(strC).getJSONArray("kv");
                        if (jSONArray != null && jSONArray.length() > 0) {
                            for (int i = 0; i < jSONArray.length(); i++) {
                                JSONObject jSONObject = (JSONObject) jSONArray.get(i);
                                if (jSONObject != null) {
                                    String string = jSONObject.getString("n");
                                    String string2 = jSONObject.getString("v");
                                    if (!TextUtils.isEmpty(string)) {
                                        a.this.g.put(string, Boolean.valueOf(Boolean.parseBoolean(string2)));
                                    }
                                }
                            }
                        }
                        a.this.j().s(a.this.l(), "Feature flags initialized from file " + strI + " with configs  " + a.this.g);
                    }
                    bool = Boolean.TRUE;
                } catch (Exception e2) {
                    e2.printStackTrace();
                    a.this.j().s(a.this.l(), "UnArchiveData failed file- " + strI + " " + e2.getLocalizedMessage());
                    return Boolean.FALSE;
                }
            }
            return bool;
        }
    }

    /* JADX INFO: compiled from: CTFeatureFlagsController.java */
    class d implements Callable<Void> {
        d() {
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            try {
                if (a.this.f2573e.d() == null) {
                    return null;
                }
                a.this.f2573e.d().featureFlagsUpdated();
                return null;
            } catch (Exception e2) {
                a.this.j().s(a.this.l(), e2.getLocalizedMessage());
                return null;
            }
        }
    }

    a(String str, n nVar, com.clevertap.android.sdk.d dVar, com.clevertap.android.sdk.c cVar, com.clevertap.android.sdk.p0.b bVar) {
        this.f2572b = str;
        this.a = nVar;
        this.f2573e = dVar;
        this.d = cVar;
        this.f = bVar;
        m();
    }

    private synchronized void d(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                this.f.d(g(), h(), jSONObject);
                j().s(l(), "Feature flags saved into file-[" + i() + "]" + this.g);
            } catch (Exception e2) {
                e2.printStackTrace();
                j().s(l(), "ArchiveData failed - " + e2.getLocalizedMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public d0 j() {
        return this.a.m();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String l() {
        return this.a.d() + "[Feature Flag]";
    }

    private void o() {
        if (this.f2573e.d() != null) {
            com.clevertap.android.sdk.task.a.a(this.a).b().d("notifyFeatureFlagUpdate", new d());
        }
    }

    public void e() {
        com.clevertap.android.sdk.task.a.a(this.a).b().d("fetchFeatureFlags", new CallableC0157a());
    }

    public Boolean f(String str, boolean z) {
        if (!this.c) {
            j().s(l(), "Controller not initialized, returning default value - " + z);
            return Boolean.valueOf(z);
        }
        j().s(l(), "Getting feature flag with key - " + str + " and default value - " + z);
        Boolean bool = this.g.get(str);
        if (bool != null) {
            return bool;
        }
        j().s(l(), "Feature flag not found, returning default value - " + z);
        return Boolean.valueOf(z);
    }

    String g() {
        return "Feature_Flag_" + this.a.d() + "_" + this.f2572b;
    }

    String h() {
        return "ff_cache.json";
    }

    String i() {
        return g() + "/" + h();
    }

    public String k() {
        return this.f2572b;
    }

    void m() {
        if (TextUtils.isEmpty(this.f2572b)) {
            return;
        }
        Task taskA = com.clevertap.android.sdk.task.a.a(this.a).a();
        taskA.b(new b());
        taskA.d("initFeatureFlags", new c());
    }

    public boolean n() {
        return this.c;
    }

    public void p(String str) {
        this.f2572b = str;
        m();
    }

    public void q(String str) {
        if (this.c) {
            return;
        }
        this.f2572b = str;
        m();
    }

    public synchronized void r(JSONObject jSONObject) throws JSONException {
        JSONArray jSONArray = jSONObject.getJSONArray("kv");
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                this.g.put(jSONObject2.getString("n"), Boolean.valueOf(jSONObject2.getBoolean("v")));
            } catch (JSONException e2) {
                j().s(l(), "Error parsing Feature Flag array " + e2.getLocalizedMessage());
            }
        }
        j().s(l(), "Updating feature flags..." + this.g);
        d(jSONObject);
        o();
    }
}
