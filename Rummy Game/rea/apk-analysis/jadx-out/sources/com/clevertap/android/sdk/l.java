package com.clevertap.android.sdk;

import java.lang.ref.WeakReference;
import java.util.ArrayList;

/* JADX INFO: compiled from: CallbackManager.java */
/* JADX INFO: loaded from: classes.dex */
public class l extends d {
    private WeakReference<com.clevertap.android.sdk.displayunits.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private w f2574b;
    private WeakReference<y> c;
    private z d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private h f2575e;
    private final n f;
    private final u g;
    private v h;
    private WeakReference<g> i;
    private com.clevertap.android.sdk.l0.d j;
    private WeakReference<com.clevertap.android.sdk.product_config.c> k;
    private com.clevertap.android.sdk.pushnotification.amp.a l = null;
    private com.clevertap.android.sdk.pushnotification.a m = null;
    private h0 n = null;

    /* JADX INFO: compiled from: CallbackManager.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.this.f2575e != null) {
                l.this.f2575e.inboxMessagesDidUpdate();
            }
        }
    }

    /* JADX INFO: compiled from: CallbackManager.java */
    class b implements Runnable {
        final /* synthetic */ ArrayList a;

        b(ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (l.this.a == null || l.this.a.get() == null) {
                return;
            }
            ((com.clevertap.android.sdk.displayunits.b) l.this.a.get()).onDisplayUnitsLoaded(this.a);
        }
    }

    public l(n nVar, u uVar) {
        this.f = nVar;
        this.g = uVar;
    }

    @Override // com.clevertap.android.sdk.d
    void a() {
        h hVar = this.f2575e;
        if (hVar != null) {
            hVar.inboxDidInitialize();
        }
    }

    @Override // com.clevertap.android.sdk.d
    public void b() {
        if (this.f2575e != null) {
            j0.u(new a());
        }
    }

    @Override // com.clevertap.android.sdk.d
    public v c() {
        return this.h;
    }

    @Override // com.clevertap.android.sdk.d
    public g d() {
        WeakReference<g> weakReference = this.i;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.i.get();
    }

    @Override // com.clevertap.android.sdk.d
    public w e() {
        return this.f2574b;
    }

    @Override // com.clevertap.android.sdk.d
    public y f() {
        WeakReference<y> weakReference = this.c;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.c.get();
    }

    @Override // com.clevertap.android.sdk.d
    public z g() {
        return this.d;
    }

    @Override // com.clevertap.android.sdk.d
    public com.clevertap.android.sdk.l0.d h() {
        return this.j;
    }

    @Override // com.clevertap.android.sdk.d
    public com.clevertap.android.sdk.product_config.c i() {
        WeakReference<com.clevertap.android.sdk.product_config.c> weakReference = this.k;
        if (weakReference == null || weakReference.get() == null) {
            return null;
        }
        return this.k.get();
    }

    @Override // com.clevertap.android.sdk.d
    public com.clevertap.android.sdk.pushnotification.amp.a j() {
        return this.l;
    }

    @Override // com.clevertap.android.sdk.d
    public com.clevertap.android.sdk.pushnotification.a k() {
        return this.m;
    }

    @Override // com.clevertap.android.sdk.d
    public h0 l() {
        return this.n;
    }

    @Override // com.clevertap.android.sdk.d
    public void m(ArrayList<com.clevertap.android.sdk.displayunits.c.a> arrayList) {
        if (arrayList == null || arrayList.isEmpty()) {
            this.f.m().s(this.f.d(), "DisplayUnit : No Display Units found");
            return;
        }
        WeakReference<com.clevertap.android.sdk.displayunits.b> weakReference = this.a;
        if (weakReference == null || weakReference.get() == null) {
            this.f.m().s(this.f.d(), "DisplayUnit : No registered listener, failed to notify");
        } else {
            j0.u(new b(arrayList));
        }
    }

    @Override // com.clevertap.android.sdk.d
    public void n(String str) {
        if (str == null) {
            str = this.g.z();
        }
        if (str == null) {
            return;
        }
        try {
            h0 h0VarL = l();
            if (h0VarL != null) {
                h0VarL.profileDidInitialize(str);
            }
        } catch (Throwable unused) {
        }
    }

    @Override // com.clevertap.android.sdk.d
    public void o(com.clevertap.android.sdk.displayunits.b bVar) {
        if (bVar != null) {
            this.a = new WeakReference<>(bVar);
        } else {
            this.f.m().s(this.f.d(), "DisplayUnit : Failed to set - DisplayUnitListener can't be null");
        }
    }

    @Override // com.clevertap.android.sdk.d
    public void p(v vVar) {
        this.h = vVar;
    }

    @Override // com.clevertap.android.sdk.d
    public void q(g gVar) {
        this.i = new WeakReference<>(gVar);
    }

    @Override // com.clevertap.android.sdk.d
    public void r(y yVar) {
        this.c = new WeakReference<>(yVar);
    }

    @Override // com.clevertap.android.sdk.d
    public void s(z zVar) {
        this.d = zVar;
    }

    @Override // com.clevertap.android.sdk.d
    public void t(h hVar) {
        this.f2575e = hVar;
    }

    @Override // com.clevertap.android.sdk.d
    public void u(com.clevertap.android.sdk.l0.d dVar) {
        this.j = dVar;
    }

    @Override // com.clevertap.android.sdk.d
    public void v(com.clevertap.android.sdk.product_config.c cVar) {
        if (cVar != null) {
            this.k = new WeakReference<>(cVar);
        }
    }

    @Override // com.clevertap.android.sdk.d
    public void w(com.clevertap.android.sdk.pushnotification.a aVar) {
        this.m = aVar;
    }

    @Override // com.clevertap.android.sdk.d
    public void x(h0 h0Var) {
        this.n = h0Var;
    }
}
