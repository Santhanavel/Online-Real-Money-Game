package androidx.lifecycle;

import android.annotation.SuppressLint;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: LifecycleRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class m extends Lifecycle {
    private u.a.a.b.a<k, a> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Lifecycle.State f1417b;
    private final WeakReference<l> c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f1418e;
    private boolean f;
    private ArrayList<Lifecycle.State> g;
    private final boolean h;

    /* JADX INFO: compiled from: LifecycleRegistry.java */
    static class a {
        Lifecycle.State a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        j f1419b;

        a(k kVar, Lifecycle.State state) {
            this.f1419b = o.f(kVar);
            this.a = state;
        }

        void a(l lVar, Lifecycle.Event event) {
            Lifecycle.State targetState = event.getTargetState();
            this.a = m.k(this.a, targetState);
            this.f1419b.a(lVar, event);
            this.a = targetState;
        }
    }

    public m(l lVar) {
        this(lVar, true);
    }

    private void d(l lVar) {
        Iterator<Map.Entry<k, a>> itA = this.a.a();
        while (itA.hasNext() && !this.f) {
            Map.Entry<k, a> next = itA.next();
            a value = next.getValue();
            while (value.a.compareTo(this.f1417b) > 0 && !this.f && this.a.contains(next.getKey())) {
                Lifecycle.Event eventDownFrom = Lifecycle.Event.downFrom(value.a);
                if (eventDownFrom == null) {
                    throw new IllegalStateException("no event down from " + value.a);
                }
                n(eventDownFrom.getTargetState());
                value.a(lVar, eventDownFrom);
                m();
            }
        }
    }

    private Lifecycle.State e(k kVar) {
        Map.Entry<k, a> entryN = this.a.n(kVar);
        Lifecycle.State state = null;
        Lifecycle.State state2 = entryN != null ? entryN.getValue().a : null;
        if (!this.g.isEmpty()) {
            ArrayList<Lifecycle.State> arrayList = this.g;
            state = arrayList.get(arrayList.size() - 1);
        }
        return k(k(this.f1417b, state2), state);
    }

    @SuppressLint({"RestrictedApi"})
    private void f(String str) {
        if (!this.h || u.a.a.a.a.e().b()) {
            return;
        }
        throw new IllegalStateException("Method " + str + " must be called on the main thread");
    }

    private void g(l lVar) {
        u.a.a.b.b<k, a>.d dVarE = this.a.e();
        while (dVarE.hasNext() && !this.f) {
            Map.Entry next = dVarE.next();
            a aVar = (a) next.getValue();
            while (aVar.a.compareTo(this.f1417b) < 0 && !this.f && this.a.contains((k) next.getKey())) {
                n(aVar.a);
                Lifecycle.Event eventUpFrom = Lifecycle.Event.upFrom(aVar.a);
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + aVar.a);
                }
                aVar.a(lVar, eventUpFrom);
                m();
            }
        }
    }

    private boolean i() {
        if (this.a.size() == 0) {
            return true;
        }
        Lifecycle.State state = this.a.b().getValue().a;
        Lifecycle.State state2 = this.a.h().getValue().a;
        return state == state2 && this.f1417b == state2;
    }

    static Lifecycle.State k(Lifecycle.State state, Lifecycle.State state2) {
        return (state2 == null || state2.compareTo(state) >= 0) ? state : state2;
    }

    private void l(Lifecycle.State state) {
        if (this.f1417b == state) {
            return;
        }
        this.f1417b = state;
        if (this.f1418e || this.d != 0) {
            this.f = true;
            return;
        }
        this.f1418e = true;
        p();
        this.f1418e = false;
    }

    private void m() {
        ArrayList<Lifecycle.State> arrayList = this.g;
        arrayList.remove(arrayList.size() - 1);
    }

    private void n(Lifecycle.State state) {
        this.g.add(state);
    }

    private void p() {
        l lVar = this.c.get();
        if (lVar == null) {
            throw new IllegalStateException("LifecycleOwner of this LifecycleRegistry is alreadygarbage collected. It is too late to change lifecycle state.");
        }
        while (!i()) {
            this.f = false;
            if (this.f1417b.compareTo(this.a.b().getValue().a) < 0) {
                d(lVar);
            }
            Map.Entry<k, a> entryH = this.a.h();
            if (!this.f && entryH != null && this.f1417b.compareTo(entryH.getValue().a) > 0) {
                g(lVar);
            }
        }
        this.f = false;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void a(k kVar) {
        l lVar;
        f("addObserver");
        Lifecycle.State state = this.f1417b;
        Lifecycle.State state2 = Lifecycle.State.DESTROYED;
        if (state != state2) {
            state2 = Lifecycle.State.INITIALIZED;
        }
        a aVar = new a(kVar, state2);
        if (this.a.j(kVar, aVar) == null && (lVar = this.c.get()) != null) {
            boolean z = this.d != 0 || this.f1418e;
            Lifecycle.State stateE = e(kVar);
            this.d++;
            while (aVar.a.compareTo(stateE) < 0 && this.a.contains(kVar)) {
                n(aVar.a);
                Lifecycle.Event eventUpFrom = Lifecycle.Event.upFrom(aVar.a);
                if (eventUpFrom == null) {
                    throw new IllegalStateException("no event up from " + aVar.a);
                }
                aVar.a(lVar, eventUpFrom);
                m();
                stateE = e(kVar);
            }
            if (!z) {
                p();
            }
            this.d--;
        }
    }

    @Override // androidx.lifecycle.Lifecycle
    public Lifecycle.State b() {
        return this.f1417b;
    }

    @Override // androidx.lifecycle.Lifecycle
    public void c(k kVar) {
        f("removeObserver");
        this.a.k(kVar);
    }

    public void h(Lifecycle.Event event) {
        f("handleLifecycleEvent");
        l(event.getTargetState());
    }

    @Deprecated
    public void j(Lifecycle.State state) {
        f("markState");
        o(state);
    }

    public void o(Lifecycle.State state) {
        f("setCurrentState");
        l(state);
    }

    private m(l lVar, boolean z) {
        this.a = new u.a.a.b.a<>();
        this.d = 0;
        this.f1418e = false;
        this.f = false;
        this.g = new ArrayList<>();
        this.c = new WeakReference<>(lVar);
        this.f1417b = Lifecycle.State.INITIALIZED;
        this.h = z;
    }
}
