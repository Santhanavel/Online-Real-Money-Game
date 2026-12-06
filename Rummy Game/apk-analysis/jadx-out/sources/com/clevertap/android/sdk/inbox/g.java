package com.clevertap.android.sdk.inbox;

import com.clevertap.android.sdk.d0;
import com.clevertap.android.sdk.db.DBAdapter;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Callable;
import org.json.JSONArray;
import org.json.JSONException;

/* JADX INFO: compiled from: CTInboxController.java */
/* JADX INFO: loaded from: classes.dex */
public class g {
    private final DBAdapter a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private ArrayList<m> f2554b;
    private final Object c = new Object();
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final boolean f2555e;
    private final com.clevertap.android.sdk.j f;
    private final com.clevertap.android.sdk.d g;
    private final com.clevertap.android.sdk.n h;

    /* JADX INFO: compiled from: CTInboxController.java */
    class a implements Callable<Void> {
        final /* synthetic */ i a;

        a(i iVar) {
            this.a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (g.this.f.b()) {
                if (g.this.a(this.a.f())) {
                    g.this.g.b();
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CTInboxController.java */
    class b implements Callable<Void> {
        final /* synthetic */ i a;

        b(i iVar) {
            this.a = iVar;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            synchronized (g.this.f.b()) {
                if (g.this.b(this.a.f())) {
                    g.this.g.b();
                }
            }
            return null;
        }
    }

    /* JADX INFO: compiled from: CTInboxController.java */
    class c implements Callable<Void> {
        final /* synthetic */ String a;

        c(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            g.this.a.w(this.a, g.this.d);
            return null;
        }
    }

    /* JADX INFO: compiled from: CTInboxController.java */
    class d implements Callable<Void> {
        final /* synthetic */ String a;

        d(String str) {
            this.a = str;
        }

        @Override // java.util.concurrent.Callable
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public Void call() {
            g.this.a.G(this.a, g.this.d);
            return null;
        }
    }

    public g(com.clevertap.android.sdk.n nVar, String str, DBAdapter dBAdapter, com.clevertap.android.sdk.j jVar, com.clevertap.android.sdk.d dVar, boolean z) {
        this.d = str;
        this.a = dBAdapter;
        this.f2554b = dBAdapter.F(str);
        this.f2555e = z;
        this.f = jVar;
        this.g = dVar;
        this.h = nVar;
    }

    private m i(String str) {
        synchronized (this.c) {
            for (m mVar : this.f2554b) {
                if (mVar.e().equals(str)) {
                    return mVar;
                }
            }
            d0.n("Inbox Message for message id - " + str + " not found");
            return null;
        }
    }

    private void n() {
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            for (m mVar : this.f2554b) {
                if (this.f2555e || !mVar.a()) {
                    long jD = mVar.d();
                    if (jD > 0 && System.currentTimeMillis() / 1000 > jD) {
                        d0.n("Inbox Message: " + mVar.e() + " is expired - removing");
                        arrayList.add(mVar);
                    }
                } else {
                    d0.a("Removing inbox message containing video/audio as app does not support video. For more information checkout CleverTap documentation.");
                    arrayList.add(mVar);
                }
            }
            if (arrayList.size() <= 0) {
                return;
            }
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                a(((m) it.next()).e());
            }
        }
    }

    boolean a(String str) {
        m mVarI = i(str);
        if (mVarI == null) {
            return false;
        }
        synchronized (this.c) {
            this.f2554b.remove(mVarI);
        }
        com.clevertap.android.sdk.task.a.a(this.h).c().d("RunDeleteMessage", new c(str));
        return true;
    }

    boolean b(String str) {
        m mVarI = i(str);
        if (mVarI == null) {
            return false;
        }
        synchronized (this.c) {
            mVarI.r(1);
        }
        com.clevertap.android.sdk.task.a.a(this.h).c().d("RunMarkMessageRead", new d(str));
        return true;
    }

    public int g() {
        return k().size();
    }

    public void h(i iVar) {
        com.clevertap.android.sdk.task.a.a(this.h).c().d("deleteInboxMessage", new a(iVar));
    }

    public m j(String str) {
        return i(str);
    }

    public ArrayList<m> k() {
        ArrayList<m> arrayList;
        synchronized (this.c) {
            n();
            arrayList = this.f2554b;
        }
        return arrayList;
    }

    public ArrayList<m> l() {
        ArrayList<m> arrayList = new ArrayList<>();
        synchronized (this.c) {
            for (m mVar : k()) {
                if (mVar.l() == 0) {
                    arrayList.add(mVar);
                }
            }
        }
        return arrayList;
    }

    public void m(i iVar) {
        com.clevertap.android.sdk.task.a.a(this.h).c().d("markReadInboxMessage", new b(iVar));
    }

    public int o() {
        return l().size();
    }

    public boolean p(JSONArray jSONArray) {
        ArrayList<m> arrayList = new ArrayList<>();
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                m mVarK = m.k(jSONArray.getJSONObject(i), this.d);
                if (mVarK != null) {
                    if (this.f2555e || !mVarK.a()) {
                        arrayList.add(mVarK);
                        d0.n("Inbox Message for message id - " + mVarK.e() + " added");
                    } else {
                        d0.a("Dropping inbox message containing video/audio as app does not support video. For more information checkout CleverTap documentation.");
                    }
                }
            } catch (JSONException e2) {
                d0.a("Unable to update notification inbox messages - " + e2.getLocalizedMessage());
            }
        }
        if (arrayList.size() <= 0) {
            return false;
        }
        this.a.O(arrayList);
        d0.n("New Notification Inbox messages added");
        synchronized (this.c) {
            this.f2554b = this.a.F(this.d);
            n();
        }
        return true;
    }
}
