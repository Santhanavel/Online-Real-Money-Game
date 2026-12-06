package p1.c.a.c.b.i;

import android.content.Context;
import android.location.Location;
import android.os.RemoteException;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-location@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class q {
    private final y<h> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f6963b = false;
    private final Map<com.google.android.gms.common.api.internal.j.a<com.google.android.gms.location.c>, p> c = new HashMap();
    private final Map<com.google.android.gms.common.api.internal.j.a, n> d = new HashMap();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<com.google.android.gms.common.api.internal.j.a<com.google.android.gms.location.b>, m> f6964e = new HashMap();

    public q(Context context, y<h> yVar) {
        this.a = yVar;
    }

    public final Location a(String str) throws RemoteException {
        ((b0) this.a).a.v();
        return ((b0) this.a).a().k0(str);
    }

    @Deprecated
    public final Location b() throws RemoteException {
        ((b0) this.a).a.v();
        return ((b0) this.a).a().c();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void c(u uVar, com.google.android.gms.common.api.internal.j<com.google.android.gms.location.b> jVar, f fVar) throws RemoteException {
        m mVar;
        ((b0) this.a).a.v();
        com.google.android.gms.common.api.internal.j.a<com.google.android.gms.location.b> aVarB = jVar.b();
        if (aVarB == null) {
            mVar = null;
        } else {
            synchronized (this.f6964e) {
                m mVar2 = this.f6964e.get(aVarB);
                if (mVar2 == null) {
                    mVar2 = new m(jVar);
                }
                mVar = mVar2;
                this.f6964e.put(aVarB, mVar);
            }
        }
        m mVar3 = mVar;
        if (mVar3 == null) {
            return;
        }
        ((b0) this.a).a().C(new w(1, uVar, null, null, mVar3, fVar));
    }

    public final void d(com.google.android.gms.common.api.internal.j.a<com.google.android.gms.location.b> aVar, f fVar) throws RemoteException {
        ((b0) this.a).a.v();
        com.google.android.gms.common.internal.r.l(aVar, "Invalid null listener key");
        synchronized (this.f6964e) {
            m mVarRemove = this.f6964e.remove(aVar);
            if (mVarRemove != null) {
                mVarRemove.E();
                ((b0) this.a).a().C(w.H(mVarRemove, fVar));
            }
        }
    }

    public final void e(boolean z) throws RemoteException {
        ((b0) this.a).a.v();
        ((b0) this.a).a().Q1(z);
        this.f6963b = z;
    }

    public final void f() throws RemoteException {
        synchronized (this.c) {
            for (p pVar : this.c.values()) {
                if (pVar != null) {
                    ((b0) this.a).a().C(w.G(pVar, null));
                }
            }
            this.c.clear();
        }
        synchronized (this.f6964e) {
            for (m mVar : this.f6964e.values()) {
                if (mVar != null) {
                    ((b0) this.a).a().C(w.H(mVar, null));
                }
            }
            this.f6964e.clear();
        }
        synchronized (this.d) {
            for (n nVar : this.d.values()) {
                if (nVar != null) {
                    ((b0) this.a).a().y0(new f0(2, null, nVar, null));
                }
            }
            this.d.clear();
        }
    }

    public final void g() throws RemoteException {
        if (this.f6963b) {
            e(false);
        }
    }
}
