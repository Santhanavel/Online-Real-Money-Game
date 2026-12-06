package androidx.fragment.app;

import android.os.Parcelable;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.xiaomi.mipush.sdk.Constants;

/* JADX INFO: compiled from: FragmentPagerAdapter.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class r extends androidx.viewpager.widget.a {
    private final m c;
    private final int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private w f1376e;
    private Fragment f;
    private boolean g;

    @Deprecated
    public r(m mVar) {
        this(mVar, 0);
    }

    private static String v(int i, long j) {
        return "android:switcher:" + i + Constants.COLON_SEPARATOR + j;
    }

    @Override // androidx.viewpager.widget.a
    public void a(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        if (this.f1376e == null) {
            this.f1376e = this.c.m();
        }
        this.f1376e.l(fragment);
        if (fragment.equals(this.f)) {
            this.f = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void c(ViewGroup viewGroup) {
        w wVar = this.f1376e;
        if (wVar != null) {
            if (!this.g) {
                try {
                    this.g = true;
                    wVar.k();
                    this.g = false;
                } catch (Throwable th) {
                    this.g = false;
                    throw th;
                }
            }
            this.f1376e = null;
        }
    }

    @Override // androidx.viewpager.widget.a
    public Object h(ViewGroup viewGroup, int i) {
        if (this.f1376e == null) {
            this.f1376e = this.c.m();
        }
        long jU = u(i);
        Fragment fragmentJ0 = this.c.j0(v(viewGroup.getId(), jU));
        if (fragmentJ0 != null) {
            this.f1376e.g(fragmentJ0);
        } else {
            fragmentJ0 = t(i);
            this.f1376e.c(viewGroup.getId(), fragmentJ0, v(viewGroup.getId(), jU));
        }
        if (fragmentJ0 != this.f) {
            fragmentJ0.setMenuVisibility(false);
            if (this.d == 1) {
                this.f1376e.u(fragmentJ0, Lifecycle.State.STARTED);
            } else {
                fragmentJ0.setUserVisibleHint(false);
            }
        }
        return fragmentJ0;
    }

    @Override // androidx.viewpager.widget.a
    public boolean i(View view, Object obj) {
        return ((Fragment) obj).getView() == view;
    }

    @Override // androidx.viewpager.widget.a
    public void l(Parcelable parcelable, ClassLoader classLoader) {
    }

    @Override // androidx.viewpager.widget.a
    public Parcelable m() {
        return null;
    }

    @Override // androidx.viewpager.widget.a
    public void o(ViewGroup viewGroup, int i, Object obj) {
        Fragment fragment = (Fragment) obj;
        Fragment fragment2 = this.f;
        if (fragment != fragment2) {
            if (fragment2 != null) {
                fragment2.setMenuVisibility(false);
                if (this.d == 1) {
                    if (this.f1376e == null) {
                        this.f1376e = this.c.m();
                    }
                    this.f1376e.u(this.f, Lifecycle.State.STARTED);
                } else {
                    this.f.setUserVisibleHint(false);
                }
            }
            fragment.setMenuVisibility(true);
            if (this.d == 1) {
                if (this.f1376e == null) {
                    this.f1376e = this.c.m();
                }
                this.f1376e.u(fragment, Lifecycle.State.RESUMED);
            } else {
                fragment.setUserVisibleHint(true);
            }
            this.f = fragment;
        }
    }

    @Override // androidx.viewpager.widget.a
    public void r(ViewGroup viewGroup) {
        if (viewGroup.getId() != -1) {
            return;
        }
        throw new IllegalStateException("ViewPager with adapter " + this + " requires a view id");
    }

    public abstract Fragment t(int i);

    public long u(int i) {
        return i;
    }

    public r(m mVar, int i) {
        this.f1376e = null;
        this.f = null;
        this.c = mVar;
        this.d = i;
    }
}
