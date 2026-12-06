package com.google.firebase.remoteconfig;

import android.content.Context;
import android.util.Log;
import com.google.android.gms.tasks.Task;
import com.google.firebase.abt.AbtException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: FirebaseRemoteConfig.java */
/* JADX INFO: loaded from: classes2.dex */
public class o {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.abt.b f4904b;
    private final Executor c;
    private final com.google.firebase.remoteconfig.internal.j d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.google.firebase.remoteconfig.internal.j f4905e;
    private final com.google.firebase.remoteconfig.internal.j f;
    private final com.google.firebase.remoteconfig.internal.l g;
    private final com.google.firebase.remoteconfig.internal.m h;
    private final com.google.firebase.remoteconfig.internal.n i;
    private final com.google.firebase.installations.h j;

    o(Context context, com.google.firebase.h hVar, com.google.firebase.installations.h hVar2, com.google.firebase.abt.b bVar, Executor executor, com.google.firebase.remoteconfig.internal.j jVar, com.google.firebase.remoteconfig.internal.j jVar2, com.google.firebase.remoteconfig.internal.j jVar3, com.google.firebase.remoteconfig.internal.l lVar, com.google.firebase.remoteconfig.internal.m mVar, com.google.firebase.remoteconfig.internal.n nVar) {
        this.a = context;
        this.j = hVar2;
        this.f4904b = bVar;
        this.c = executor;
        this.d = jVar;
        this.f4905e = jVar2;
        this.f = jVar3;
        this.g = lVar;
        this.h = mVar;
        this.i = nVar;
    }

    public static o h(com.google.firebase.h hVar) {
        return ((s) hVar.h(s.class)).d();
    }

    private static boolean i(com.google.firebase.remoteconfig.internal.k kVar, com.google.firebase.remoteconfig.internal.k kVar2) {
        return kVar2 == null || !kVar.e().equals(kVar2.e());
    }

    static /* synthetic */ p l(Task task, Task task2) throws Exception {
        return (p) task.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean s(Task<com.google.firebase.remoteconfig.internal.k> task) {
        if (!task.r()) {
            return false;
        }
        this.d.b();
        if (task.n() != null) {
            A(task.n().c());
            return true;
        }
        Log.e("FirebaseRemoteConfig", "Activated configs written to disk are null.");
        return true;
    }

    private Task<Void> x(Map<String, String> map) {
        try {
            com.google.firebase.remoteconfig.internal.k.b bVarG = com.google.firebase.remoteconfig.internal.k.g();
            bVarG.b(map);
            return this.f.i(bVarG.a()).s(new com.google.android.gms.tasks.e() { // from class: com.google.firebase.remoteconfig.i
                @Override // com.google.android.gms.tasks.e
                public final Task a(Object obj) {
                    return com.google.android.gms.tasks.h.f(null);
                }
            });
        } catch (JSONException e2) {
            Log.e("FirebaseRemoteConfig", "The provided defaults map could not be processed.", e2);
            return com.google.android.gms.tasks.h.f(null);
        }
    }

    static List<Map<String, String>> z(JSONArray jSONArray) throws JSONException {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < jSONArray.length(); i++) {
            HashMap map = new HashMap();
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            Iterator<String> itKeys = jSONObject.keys();
            while (itKeys.hasNext()) {
                String next = itKeys.next();
                map.put(next, jSONObject.getString(next));
            }
            arrayList.add(map);
        }
        return arrayList;
    }

    void A(JSONArray jSONArray) {
        if (this.f4904b == null) {
            return;
        }
        try {
            this.f4904b.k(z(jSONArray));
        } catch (AbtException e2) {
            Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e2);
        } catch (JSONException e3) {
            Log.e("FirebaseRemoteConfig", "Could not parse ABT experiments from the JSON response.", e3);
        }
    }

    public Task<Boolean> a() {
        final Task<com.google.firebase.remoteconfig.internal.k> taskC = this.d.c();
        final Task<com.google.firebase.remoteconfig.internal.k> taskC2 = this.f4905e.c();
        return com.google.android.gms.tasks.h.j(taskC, taskC2).l(this.c, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.remoteconfig.c
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return this.a.k(taskC, taskC2, task);
            }
        });
    }

    public Task<p> b() {
        Task<com.google.firebase.remoteconfig.internal.k> taskC = this.f4905e.c();
        Task<com.google.firebase.remoteconfig.internal.k> taskC2 = this.f.c();
        Task<com.google.firebase.remoteconfig.internal.k> taskC3 = this.d.c();
        final Task taskD = com.google.android.gms.tasks.h.d(this.c, new Callable() { // from class: com.google.firebase.remoteconfig.j
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.g();
            }
        });
        return com.google.android.gms.tasks.h.j(taskC, taskC2, taskC3, taskD, this.j.a(), this.j.b(false)).k(this.c, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.remoteconfig.b
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task) {
                return o.l(taskD, task);
            }
        });
    }

    public Task<Void> c() {
        return this.g.d().s(new com.google.android.gms.tasks.e() { // from class: com.google.firebase.remoteconfig.e
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return com.google.android.gms.tasks.h.f(null);
            }
        });
    }

    public Task<Void> d(long j) {
        return this.g.e(j).s(new com.google.android.gms.tasks.e() { // from class: com.google.firebase.remoteconfig.g
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return com.google.android.gms.tasks.h.f(null);
            }
        });
    }

    public Task<Boolean> e() {
        return c().t(this.c, new com.google.android.gms.tasks.e() { // from class: com.google.firebase.remoteconfig.h
            @Override // com.google.android.gms.tasks.e
            public final Task a(Object obj) {
                return this.a.o((Void) obj);
            }
        });
    }

    public Map<String, r> f() {
        return this.h.c();
    }

    public p g() {
        return this.i.d();
    }

    public /* synthetic */ Task k(Task task, Task task2, Task task3) throws Exception {
        if (!task.r() || task.n() == null) {
            return com.google.android.gms.tasks.h.f(Boolean.FALSE);
        }
        com.google.firebase.remoteconfig.internal.k kVar = (com.google.firebase.remoteconfig.internal.k) task.n();
        return (!task2.r() || i(kVar, (com.google.firebase.remoteconfig.internal.k) task2.n())) ? this.f4905e.i(kVar).k(this.c, new com.google.android.gms.tasks.a() { // from class: com.google.firebase.remoteconfig.a
            @Override // com.google.android.gms.tasks.a
            public final Object a(Task task4) {
                return Boolean.valueOf(this.a.s(task4));
            }
        }) : com.google.android.gms.tasks.h.f(Boolean.FALSE);
    }

    public /* synthetic */ Task o(Void r1) throws Exception {
        return a();
    }

    public /* synthetic */ Void p() throws Exception {
        this.f4905e.b();
        this.d.b();
        this.f.b();
        this.i.a();
        return null;
    }

    public /* synthetic */ Void q(q qVar) throws Exception {
        this.i.j(qVar);
        return null;
    }

    public Task<Void> t() {
        return com.google.android.gms.tasks.h.d(this.c, new Callable() { // from class: com.google.firebase.remoteconfig.d
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.p();
            }
        });
    }

    public Task<Void> u(final q qVar) {
        return com.google.android.gms.tasks.h.d(this.c, new Callable() { // from class: com.google.firebase.remoteconfig.f
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return this.a.q(qVar);
            }
        });
    }

    public Task<Void> v(int i) {
        return x(com.google.firebase.remoteconfig.internal.p.a(this.a, i));
    }

    public Task<Void> w(Map<String, Object> map) {
        HashMap map2 = new HashMap();
        for (Map.Entry<String, Object> entry : map.entrySet()) {
            Object value = entry.getValue();
            if (value instanceof byte[]) {
                map2.put(entry.getKey(), new String((byte[]) value));
            } else {
                map2.put(entry.getKey(), value.toString());
            }
        }
        return x(map2);
    }

    void y() {
        this.f4905e.c();
        this.f.c();
        this.d.c();
    }
}
