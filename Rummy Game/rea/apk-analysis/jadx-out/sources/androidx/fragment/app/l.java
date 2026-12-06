package androidx.fragment.app;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import java.util.concurrent.CopyOnWriteArrayList;

/* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
class l {
    private final CopyOnWriteArrayList<a> a = new CopyOnWriteArrayList<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final m f1362b;

    /* JADX INFO: compiled from: FragmentLifecycleCallbacksDispatcher.java */
    private static final class a {
        final m.l a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final boolean f1363b;

        a(m.l lVar, boolean z) {
            this.a = lVar;
            this.f1363b = z;
        }
    }

    l(m mVar) {
        this.f1362b = mVar;
    }

    void a(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().a(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.a(this.f1362b, fragment, bundle);
            }
        }
    }

    void b(Fragment fragment, boolean z) {
        Context contextF = this.f1362b.v0().f();
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().b(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.b(this.f1362b, fragment, contextF);
            }
        }
    }

    void c(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().c(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.c(this.f1362b, fragment, bundle);
            }
        }
    }

    void d(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().d(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.d(this.f1362b, fragment);
            }
        }
    }

    void e(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().e(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.e(this.f1362b, fragment);
            }
        }
    }

    void f(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().f(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.f(this.f1362b, fragment);
            }
        }
    }

    void g(Fragment fragment, boolean z) {
        Context contextF = this.f1362b.v0().f();
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().g(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.g(this.f1362b, fragment, contextF);
            }
        }
    }

    void h(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().h(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.h(this.f1362b, fragment, bundle);
            }
        }
    }

    void i(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().i(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.i(this.f1362b, fragment);
            }
        }
    }

    void j(Fragment fragment, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().j(fragment, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.j(this.f1362b, fragment, bundle);
            }
        }
    }

    void k(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().k(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.k(this.f1362b, fragment);
            }
        }
    }

    void l(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().l(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.l(this.f1362b, fragment);
            }
        }
    }

    void m(Fragment fragment, View view, Bundle bundle, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().m(fragment, view, bundle, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.m(this.f1362b, fragment, view, bundle);
            }
        }
    }

    void n(Fragment fragment, boolean z) {
        Fragment fragmentY0 = this.f1362b.y0();
        if (fragmentY0 != null) {
            fragmentY0.getParentFragmentManager().x0().n(fragment, true);
        }
        for (a aVar : this.a) {
            if (!z || aVar.f1363b) {
                aVar.a.n(this.f1362b, fragment);
            }
        }
    }

    public void o(m.l lVar, boolean z) {
        this.a.add(new a(lVar, z));
    }

    public void p(m.l lVar) {
        synchronized (this.a) {
            int size = this.a.size();
            for (int i = 0; i < size; i++) {
                if (this.a.get(i).a == lVar) {
                    this.a.remove(i);
                    break;
                }
            }
        }
    }
}
