package androidx.fragment.app;

import android.util.Log;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;

/* JADX INFO: compiled from: FragmentManagerViewModel.java */
/* JADX INFO: loaded from: classes.dex */
final class p extends androidx.lifecycle.y {
    private static final androidx.lifecycle.z.b j = new a();
    private final boolean f;
    private final HashMap<String, Fragment> c = new HashMap<>();
    private final HashMap<String, p> d = new HashMap<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, androidx.lifecycle.a0> f1375e = new HashMap<>();
    private boolean g = false;
    private boolean h = false;
    private boolean i = false;

    /* JADX INFO: compiled from: FragmentManagerViewModel.java */
    class a implements androidx.lifecycle.z.b {
        a() {
        }

        @Override // androidx.lifecycle.z.b
        public <T extends androidx.lifecycle.y> T a(Class<T> cls) {
            return new p(true);
        }
    }

    p(boolean z) {
        this.f = z;
    }

    static p j(androidx.lifecycle.a0 a0Var) {
        return (p) new androidx.lifecycle.z(a0Var, j).a(p.class);
    }

    @Override // androidx.lifecycle.y
    protected void d() {
        if (m.H0(3)) {
            Log.d("FragmentManager", "onCleared called for " + this);
        }
        this.g = true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || p.class != obj.getClass()) {
            return false;
        }
        p pVar = (p) obj;
        return this.c.equals(pVar.c) && this.d.equals(pVar.d) && this.f1375e.equals(pVar.f1375e);
    }

    void f(Fragment fragment) {
        if (this.i) {
            if (m.H0(2)) {
                Log.v("FragmentManager", "Ignoring addRetainedFragment as the state is already saved");
            }
        } else {
            if (this.c.containsKey(fragment.mWho)) {
                return;
            }
            this.c.put(fragment.mWho, fragment);
            if (m.H0(2)) {
                Log.v("FragmentManager", "Updating retained Fragments: Added " + fragment);
            }
        }
    }

    void g(Fragment fragment) {
        if (m.H0(3)) {
            Log.d("FragmentManager", "Clearing non-config state for " + fragment);
        }
        p pVar = this.d.get(fragment.mWho);
        if (pVar != null) {
            pVar.d();
            this.d.remove(fragment.mWho);
        }
        androidx.lifecycle.a0 a0Var = this.f1375e.get(fragment.mWho);
        if (a0Var != null) {
            a0Var.a();
            this.f1375e.remove(fragment.mWho);
        }
    }

    Fragment h(String str) {
        return this.c.get(str);
    }

    public int hashCode() {
        return (((this.c.hashCode() * 31) + this.d.hashCode()) * 31) + this.f1375e.hashCode();
    }

    p i(Fragment fragment) {
        p pVar = this.d.get(fragment.mWho);
        if (pVar != null) {
            return pVar;
        }
        p pVar2 = new p(this.f);
        this.d.put(fragment.mWho, pVar2);
        return pVar2;
    }

    Collection<Fragment> k() {
        return new ArrayList(this.c.values());
    }

    androidx.lifecycle.a0 l(Fragment fragment) {
        androidx.lifecycle.a0 a0Var = this.f1375e.get(fragment.mWho);
        if (a0Var != null) {
            return a0Var;
        }
        androidx.lifecycle.a0 a0Var2 = new androidx.lifecycle.a0();
        this.f1375e.put(fragment.mWho, a0Var2);
        return a0Var2;
    }

    boolean m() {
        return this.g;
    }

    void n(Fragment fragment) {
        if (this.i) {
            if (m.H0(2)) {
                Log.v("FragmentManager", "Ignoring removeRetainedFragment as the state is already saved");
                return;
            }
            return;
        }
        if ((this.c.remove(fragment.mWho) != null) && m.H0(2)) {
            Log.v("FragmentManager", "Updating retained Fragments: Removed " + fragment);
        }
    }

    void o(boolean z) {
        this.i = z;
    }

    boolean p(Fragment fragment) {
        if (this.c.containsKey(fragment.mWho)) {
            return this.f ? this.g : !this.h;
        }
        return true;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("FragmentManagerViewModel{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        sb.append("} Fragments (");
        Iterator<Fragment> it = this.c.values().iterator();
        while (it.hasNext()) {
            sb.append(it.next());
            if (it.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") Child Non Config (");
        Iterator<String> it2 = this.d.keySet().iterator();
        while (it2.hasNext()) {
            sb.append(it2.next());
            if (it2.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(") ViewModelStores (");
        Iterator<String> it3 = this.f1375e.keySet().iterator();
        while (it3.hasNext()) {
            sb.append(it3.next());
            if (it3.hasNext()) {
                sb.append(", ");
            }
        }
        sb.append(')');
        return sb.toString();
    }
}
