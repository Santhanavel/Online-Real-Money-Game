package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.api.a.d;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class j1<O extends com.google.android.gms.common.api.a.d> implements com.google.android.gms.common.api.d.b, com.google.android.gms.common.api.d.c, k3 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @NotOnlyInitialized
    private final com.google.android.gms.common.api.a.f f3498b;
    private final b<O> c;
    private final int g;
    private final k2 h;
    private boolean i;
    final /* synthetic */ g m;
    private final Queue<y2> a = new LinkedList();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<b3> f3499e = new HashSet();
    private final Map<j.a<?>, a2> f = new HashMap();
    private final List<l1> j = new ArrayList();
    private com.google.android.gms.common.b k = null;
    private int l = 0;
    private final z d = new z();

    public j1(g gVar, com.google.android.gms.common.api.c<O> cVar) {
        this.m = gVar;
        this.f3498b = cVar.q(gVar.p.getLooper(), this);
        this.c = cVar.l();
        this.g = cVar.p();
        if (this.f3498b.s()) {
            this.h = cVar.r(gVar.g, gVar.p);
        } else {
            this.h = null;
        }
    }

    static /* bridge */ /* synthetic */ void C(j1 j1Var, l1 l1Var) {
        if (j1Var.j.contains(l1Var) && !j1Var.i) {
            if (j1Var.f3498b.isConnected()) {
                j1Var.f();
            } else {
                j1Var.F();
            }
        }
    }

    static /* bridge */ /* synthetic */ void D(j1 j1Var, l1 l1Var) {
        com.google.android.gms.common.d[] dVarArrG;
        if (j1Var.j.remove(l1Var)) {
            j1Var.m.p.removeMessages(15, l1Var);
            j1Var.m.p.removeMessages(16, l1Var);
            com.google.android.gms.common.d dVar = l1Var.f3507b;
            ArrayList arrayList = new ArrayList(j1Var.a.size());
            for (y2 y2Var : j1Var.a) {
                if ((y2Var instanceof r1) && (dVarArrG = ((r1) y2Var).g(j1Var)) != null && com.google.android.gms.common.util.b.c(dVarArrG, dVar)) {
                    arrayList.add(y2Var);
                }
            }
            int size = arrayList.size();
            for (int i = 0; i < size; i++) {
                y2 y2Var2 = (y2) arrayList.get(i);
                j1Var.a.remove(y2Var2);
                y2Var2.b(new UnsupportedApiCallException(dVar));
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private final com.google.android.gms.common.d b(com.google.android.gms.common.d[] dVarArr) {
        if (dVarArr != null && dVarArr.length != 0) {
            com.google.android.gms.common.d[] dVarArrN = this.f3498b.n();
            if (dVarArrN == null) {
                dVarArrN = new com.google.android.gms.common.d[0];
            }
            u.b.a aVar = new u.b.a(dVarArrN.length);
            for (com.google.android.gms.common.d dVar : dVarArrN) {
                aVar.put(dVar.G(), Long.valueOf(dVar.H()));
            }
            for (com.google.android.gms.common.d dVar2 : dVarArr) {
                Long l = (Long) aVar.get(dVar2.G());
                if (l == null || l.longValue() < dVar2.H()) {
                    return dVar2;
                }
            }
        }
        return null;
    }

    private final void c(com.google.android.gms.common.b bVar) {
        Iterator<b3> it = this.f3499e.iterator();
        while (it.hasNext()) {
            it.next().b(this.c, bVar, com.google.android.gms.common.internal.p.b(bVar, com.google.android.gms.common.b.f3550e) ? this.f3498b.g() : null);
        }
        this.f3499e.clear();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void d(Status status) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        e(status, null, false);
    }

    private final void e(Status status, Exception exc, boolean z) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        if ((status == null) == (exc == null)) {
            throw new IllegalArgumentException("Status XOR exception should be null");
        }
        Iterator<y2> it = this.a.iterator();
        while (it.hasNext()) {
            y2 next = it.next();
            if (!z || next.a == 2) {
                if (status != null) {
                    next.a(status);
                } else {
                    next.b(exc);
                }
                it.remove();
            }
        }
    }

    private final void f() {
        ArrayList arrayList = new ArrayList(this.a);
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            y2 y2Var = (y2) arrayList.get(i);
            if (!this.f3498b.isConnected()) {
                return;
            }
            if (o(y2Var)) {
                this.a.remove(y2Var);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void g() {
        E();
        c(com.google.android.gms.common.b.f3550e);
        n();
        Iterator<a2> it = this.f.values().iterator();
        while (it.hasNext()) {
            a2 next = it.next();
            if (b(next.a.c()) != null) {
                it.remove();
            } else {
                try {
                    next.a.d(this.f3498b, new com.google.android.gms.tasks.f<>());
                } catch (DeadObjectException unused) {
                    j(3);
                    this.f3498b.e("DeadObjectException thrown while calling register listener method.");
                } catch (RemoteException unused2) {
                    it.remove();
                }
            }
        }
        f();
        i();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void h(int i) {
        E();
        this.i = true;
        this.d.e(i, this.f3498b.q());
        g gVar = this.m;
        gVar.p.sendMessageDelayed(Message.obtain(gVar.p, 9, this.c), this.m.a);
        g gVar2 = this.m;
        gVar2.p.sendMessageDelayed(Message.obtain(gVar2.p, 11, this.c), this.m.f3489b);
        this.m.i.c();
        Iterator<a2> it = this.f.values().iterator();
        while (it.hasNext()) {
            it.next().c.run();
        }
    }

    private final void i() {
        this.m.p.removeMessages(12, this.c);
        g gVar = this.m;
        gVar.p.sendMessageDelayed(gVar.p.obtainMessage(12, this.c), this.m.c);
    }

    private final void l(y2 y2Var) {
        y2Var.d(this.d, Q());
        try {
            y2Var.c(this);
        } catch (DeadObjectException unused) {
            j(1);
            this.f3498b.e("DeadObjectException thrown while running ApiCallRunner.");
        }
    }

    private final void n() {
        if (this.i) {
            this.m.p.removeMessages(11, this.c);
            this.m.p.removeMessages(9, this.c);
            this.i = false;
        }
    }

    private final boolean o(y2 y2Var) {
        if (!(y2Var instanceof r1)) {
            l(y2Var);
            return true;
        }
        r1 r1Var = (r1) y2Var;
        com.google.android.gms.common.d dVarB = b(r1Var.g(this));
        if (dVarB == null) {
            l(y2Var);
            return true;
        }
        String name = this.f3498b.getClass().getName();
        String strG = dVarB.G();
        long jH = dVarB.H();
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 77 + String.valueOf(strG).length());
        sb.append(name);
        sb.append(" could not execute call because it requires feature (");
        sb.append(strG);
        sb.append(", ");
        sb.append(jH);
        sb.append(").");
        Log.w("GoogleApiManager", sb.toString());
        if (!this.m.q || !r1Var.f(this)) {
            r1Var.b(new UnsupportedApiCallException(dVarB));
            return true;
        }
        l1 l1Var = new l1(this.c, dVarB, null);
        int iIndexOf = this.j.indexOf(l1Var);
        if (iIndexOf >= 0) {
            l1 l1Var2 = this.j.get(iIndexOf);
            this.m.p.removeMessages(15, l1Var2);
            g gVar = this.m;
            gVar.p.sendMessageDelayed(Message.obtain(gVar.p, 15, l1Var2), this.m.a);
            return false;
        }
        this.j.add(l1Var);
        g gVar2 = this.m;
        gVar2.p.sendMessageDelayed(Message.obtain(gVar2.p, 15, l1Var), this.m.a);
        g gVar3 = this.m;
        gVar3.p.sendMessageDelayed(Message.obtain(gVar3.p, 16, l1Var), this.m.f3489b);
        com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(2, null);
        if (p(bVar)) {
            return false;
        }
        this.m.h(bVar, this.g);
        return false;
    }

    private final boolean p(com.google.android.gms.common.b bVar) {
        synchronized (g.f3487t) {
            g gVar = this.m;
            if (gVar.m == null || !gVar.n.contains(this.c)) {
                return false;
            }
            this.m.m.s(bVar, this.g);
            return true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final boolean q(boolean z) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        if (!this.f3498b.isConnected() || this.f.size() != 0) {
            return false;
        }
        if (!this.d.g()) {
            this.f3498b.e("Timing out service connection.");
            return true;
        }
        if (z) {
            i();
        }
        return false;
    }

    public final void E() {
        com.google.android.gms.common.internal.r.d(this.m.p);
        this.k = null;
    }

    public final void F() {
        com.google.android.gms.common.internal.r.d(this.m.p);
        if (this.f3498b.isConnected() || this.f3498b.f()) {
            return;
        }
        try {
            g gVar = this.m;
            int iB = gVar.i.b(gVar.g, this.f3498b);
            if (iB != 0) {
                com.google.android.gms.common.b bVar = new com.google.android.gms.common.b(iB, null);
                String name = this.f3498b.getClass().getName();
                String string = bVar.toString();
                StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 35 + string.length());
                sb.append("The service for ");
                sb.append(name);
                sb.append(" is not available: ");
                sb.append(string);
                Log.w("GoogleApiManager", sb.toString());
                I(bVar, null);
                return;
            }
            g gVar2 = this.m;
            com.google.android.gms.common.api.a.f fVar = this.f3498b;
            n1 n1Var = new n1(gVar2, fVar, this.c);
            if (fVar.s()) {
                k2 k2Var = this.h;
                com.google.android.gms.common.internal.r.k(k2Var);
                k2Var.c1(n1Var);
            }
            try {
                this.f3498b.h(n1Var);
            } catch (SecurityException e2) {
                I(new com.google.android.gms.common.b(10), e2);
            }
        } catch (IllegalStateException e3) {
            I(new com.google.android.gms.common.b(10), e3);
        }
    }

    public final void G(y2 y2Var) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        if (this.f3498b.isConnected()) {
            if (o(y2Var)) {
                i();
                return;
            } else {
                this.a.add(y2Var);
                return;
            }
        }
        this.a.add(y2Var);
        com.google.android.gms.common.b bVar = this.k;
        if (bVar == null || !bVar.T()) {
            F();
        } else {
            I(this.k, null);
        }
    }

    final void H() {
        this.l++;
    }

    public final void I(com.google.android.gms.common.b bVar, Exception exc) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        k2 k2Var = this.h;
        if (k2Var != null) {
            k2Var.f1();
        }
        E();
        this.m.i.c();
        c(bVar);
        if ((this.f3498b instanceof com.google.android.gms.common.internal.z.e) && bVar.G() != 24) {
            this.m.d = true;
            g gVar = this.m;
            gVar.p.sendMessageDelayed(gVar.p.obtainMessage(19), Constants.ASSEMBLE_PUSH_NETWORK_INTERVAL);
        }
        if (bVar.G() == 4) {
            d(g.s);
            return;
        }
        if (this.a.isEmpty()) {
            this.k = bVar;
            return;
        }
        if (exc != null) {
            com.google.android.gms.common.internal.r.d(this.m.p);
            e(null, exc, false);
            return;
        }
        if (!this.m.q) {
            d(g.i(this.c, bVar));
            return;
        }
        e(g.i(this.c, bVar), null, true);
        if (this.a.isEmpty() || p(bVar) || this.m.h(bVar, this.g)) {
            return;
        }
        if (bVar.G() == 18) {
            this.i = true;
        }
        if (!this.i) {
            d(g.i(this.c, bVar));
        } else {
            g gVar2 = this.m;
            gVar2.p.sendMessageDelayed(Message.obtain(gVar2.p, 9, this.c), this.m.a);
        }
    }

    public final void J(com.google.android.gms.common.b bVar) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        com.google.android.gms.common.api.a.f fVar = this.f3498b;
        String name = fVar.getClass().getName();
        String strValueOf = String.valueOf(bVar);
        StringBuilder sb = new StringBuilder(String.valueOf(name).length() + 25 + String.valueOf(strValueOf).length());
        sb.append("onSignInFailed for ");
        sb.append(name);
        sb.append(" with ");
        sb.append(strValueOf);
        fVar.e(sb.toString());
        I(bVar, null);
    }

    public final void K(b3 b3Var) {
        com.google.android.gms.common.internal.r.d(this.m.p);
        this.f3499e.add(b3Var);
    }

    public final void L() {
        com.google.android.gms.common.internal.r.d(this.m.p);
        if (this.i) {
            F();
        }
    }

    public final void M() {
        com.google.android.gms.common.internal.r.d(this.m.p);
        d(g.r);
        this.d.f();
        for (j.a aVar : (j.a[]) this.f.keySet().toArray(new j.a[0])) {
            G(new x2(aVar, new com.google.android.gms.tasks.f()));
        }
        c(new com.google.android.gms.common.b(4));
        if (this.f3498b.isConnected()) {
            this.f3498b.i(new i1(this));
        }
    }

    public final void N() {
        com.google.android.gms.common.internal.r.d(this.m.p);
        if (this.i) {
            n();
            g gVar = this.m;
            d(gVar.h.i(gVar.g) == 18 ? new Status(21, "Connection timed out waiting for Google Play services update to complete.") : new Status(22, "API failed to connect while resuming due to an unknown error."));
            this.f3498b.e("Timing out connection while resuming.");
        }
    }

    final boolean P() {
        return this.f3498b.isConnected();
    }

    public final boolean Q() {
        return this.f3498b.s();
    }

    public final boolean a() {
        return q(true);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void j(int i) {
        if (Looper.myLooper() == this.m.p.getLooper()) {
            h(i);
        } else {
            this.m.p.post(new g1(this, i));
        }
    }

    @Override // com.google.android.gms.common.api.internal.m
    public final void k(com.google.android.gms.common.b bVar) {
        I(bVar, null);
    }

    @Override // com.google.android.gms.common.api.internal.f
    public final void m(Bundle bundle) {
        if (Looper.myLooper() == this.m.p.getLooper()) {
            g();
        } else {
            this.m.p.post(new f1(this));
        }
    }

    public final int r() {
        return this.g;
    }

    final int s() {
        return this.l;
    }

    public final com.google.android.gms.common.b t() {
        com.google.android.gms.common.internal.r.d(this.m.p);
        return this.k;
    }

    public final com.google.android.gms.common.api.a.f v() {
        return this.f3498b;
    }

    @Override // com.google.android.gms.common.api.internal.k3
    public final void x(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z) {
        throw null;
    }

    public final Map<j.a<?>, a2> y() {
        return this.f;
    }
}
