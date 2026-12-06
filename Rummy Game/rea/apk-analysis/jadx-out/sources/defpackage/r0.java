package defpackage;

import android.os.Bundle;
import com.amazon.identity.auth.device.a.b.a;
import com.amazon.identity.auth.device.b.d;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Set;
import java.util.UUID;

/* JADX INFO: loaded from: classes2.dex */
final class r0 implements t0 {
    private static final String f = "r0";
    static final String g = t0.class.getName() + ".instanceState";
    private final s0 a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final x1 f6995b;
    private final Set<d> c;
    private WeakReference<u0> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UUID f6996e;

    r0(u0 u0Var) {
        this(u0Var, x1.c(), s0.a());
    }

    r0(u0 u0Var, x1 x1Var, s0 s0Var) {
        this.d = new WeakReference<>(u0Var);
        this.f6995b = x1Var;
        this.a = s0Var;
        this.c = new HashSet();
        this.f6996e = UUID.randomUUID();
    }

    @Override // defpackage.t0
    public synchronized void a(d dVar) {
        String str = dVar.a() == null ? "activity" : "fragment";
        q1.a(f, "InteractiveState " + this.f6996e + ": Recording " + str + " request " + dVar.c());
        this.c.add(dVar);
    }

    @Override // defpackage.t0
    public synchronized void b(a aVar) {
        if (f()) {
            h(aVar);
        } else {
            q1.a(f, "InteractiveState " + this.f6996e + ": No responses to process");
        }
    }

    a c(d dVar) {
        return this.a.b(d(dVar));
    }

    Object d(d dVar) {
        Bundle bundleA = dVar.a();
        Object objA = bundleA != null ? this.d.get().a(bundleA) : null;
        return objA == null ? this.d.get().a() : objA;
    }

    public void e(Bundle bundle) {
        Bundle bundle2;
        if (bundle == null || (bundle2 = bundle.getBundle(g)) == null) {
            return;
        }
        q1.a(f, "Restoring interactive state from saved instance state");
        String string = bundle2.getString("interactiveStateId");
        if (string == null) {
            q1.j(f, "Restoring interactive state from instance state but no state ID found");
        } else {
            q1.a(f, "Reassigning interactive state " + this.f6996e + " to " + string);
            this.f6996e = UUID.fromString(string);
        }
        ArrayList parcelableArrayList = bundle2.getParcelableArrayList("requestRecords");
        if (parcelableArrayList != null) {
            this.c.addAll(parcelableArrayList);
        }
    }

    public boolean f() {
        return (this.c.size() > 0) && (this.f6995b.a() > 0);
    }

    public void g(Bundle bundle) {
        if (this.c.size() > 0) {
            Bundle bundle2 = new Bundle();
            bundle2.putString("interactiveStateId", this.f6996e.toString());
            bundle2.putParcelableArrayList("requestRecords", new ArrayList<>(this.c));
            bundle.putBundle(g, bundle2);
            q1.a(f, "InteractiveState " + this.f6996e + ": writing to save instance state");
        }
    }

    void h(a aVar) {
        a aVarC;
        LinkedList linkedList = new LinkedList();
        for (d dVar : this.c) {
            String strC = dVar.c();
            if (this.f6995b.e(strC) && (aVarC = c(dVar)) == aVar) {
                q1.a(f, "InteractiveState " + this.f6996e + ": Processing request " + strC);
                aVarC.n(dVar, this.f6995b.b(strC));
                linkedList.add(dVar);
            }
        }
        this.c.removeAll(linkedList);
    }
}
