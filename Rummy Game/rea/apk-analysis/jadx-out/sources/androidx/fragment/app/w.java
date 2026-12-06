package androidx.fragment.app;

import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import java.lang.reflect.Modifier;
import java.util.ArrayList;

/* JADX INFO: compiled from: FragmentTransaction.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class w {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    int f1382b;
    int c;
    int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    int f1383e;
    int f;
    boolean g;
    String h;
    int i;
    CharSequence j;
    int k;
    CharSequence l;
    ArrayList<String> m;
    ArrayList<String> n;
    ArrayList<Runnable> p;
    ArrayList<a> a = new ArrayList<>();
    boolean o = false;

    /* JADX INFO: compiled from: FragmentTransaction.java */
    static final class a {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Fragment f1384b;
        int c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1385e;
        int f;
        Lifecycle.State g;
        Lifecycle.State h;

        a() {
        }

        a(int i, Fragment fragment) {
            this.a = i;
            this.f1384b = fragment;
            Lifecycle.State state = Lifecycle.State.RESUMED;
            this.g = state;
            this.h = state;
        }

        a(int i, Fragment fragment, Lifecycle.State state) {
            this.a = i;
            this.f1384b = fragment;
            this.g = fragment.mMaxState;
            this.h = state;
        }
    }

    w(i iVar, ClassLoader classLoader) {
    }

    public w b(int i, Fragment fragment) {
        n(i, fragment, null, 1);
        return this;
    }

    public w c(int i, Fragment fragment, String str) {
        n(i, fragment, str, 1);
        return this;
    }

    w d(ViewGroup viewGroup, Fragment fragment, String str) {
        fragment.mContainer = viewGroup;
        c(viewGroup.getId(), fragment, str);
        return this;
    }

    public w e(Fragment fragment, String str) {
        n(0, fragment, str, 1);
        return this;
    }

    void f(a aVar) {
        this.a.add(aVar);
        aVar.c = this.f1382b;
        aVar.d = this.c;
        aVar.f1385e = this.d;
        aVar.f = this.f1383e;
    }

    public w g(Fragment fragment) {
        f(new a(7, fragment));
        return this;
    }

    public abstract int h();

    public abstract int i();

    public abstract void j();

    public abstract void k();

    public w l(Fragment fragment) {
        f(new a(6, fragment));
        return this;
    }

    public w m() {
        if (this.g) {
            throw new IllegalStateException("This transaction is already being added to the back stack");
        }
        return this;
    }

    void n(int i, Fragment fragment, String str, int i2) {
        Class<?> cls = fragment.getClass();
        int modifiers = cls.getModifiers();
        if (cls.isAnonymousClass() || !Modifier.isPublic(modifiers) || (cls.isMemberClass() && !Modifier.isStatic(modifiers))) {
            throw new IllegalStateException("Fragment " + cls.getCanonicalName() + " must be a public static class to be  properly recreated from instance state.");
        }
        if (str != null) {
            String str2 = fragment.mTag;
            if (str2 != null && !str.equals(str2)) {
                throw new IllegalStateException("Can't change tag of fragment " + fragment + ": was " + fragment.mTag + " now " + str);
            }
            fragment.mTag = str;
        }
        if (i != 0) {
            if (i == -1) {
                throw new IllegalArgumentException("Can't add fragment " + fragment + " with tag " + str + " to container view with no id");
            }
            int i3 = fragment.mFragmentId;
            if (i3 != 0 && i3 != i) {
                throw new IllegalStateException("Can't change container ID of fragment " + fragment + ": was " + fragment.mFragmentId + " now " + i);
            }
            fragment.mFragmentId = i;
            fragment.mContainerId = i;
        }
        f(new a(i2, fragment));
    }

    public w o(Fragment fragment) {
        f(new a(3, fragment));
        return this;
    }

    public w p(int i, Fragment fragment) {
        q(i, fragment, null);
        return this;
    }

    public w q(int i, Fragment fragment, String str) {
        if (i == 0) {
            throw new IllegalArgumentException("Must use non-zero containerViewId");
        }
        n(i, fragment, str, 2);
        return this;
    }

    public w r(Runnable runnable) {
        m();
        if (this.p == null) {
            this.p = new ArrayList<>();
        }
        this.p.add(runnable);
        return this;
    }

    public w s(int i, int i2) {
        t(i, i2, 0, 0);
        return this;
    }

    public w t(int i, int i2, int i3, int i4) {
        this.f1382b = i;
        this.c = i2;
        this.d = i3;
        this.f1383e = i4;
        return this;
    }

    public w u(Fragment fragment, Lifecycle.State state) {
        f(new a(10, fragment, state));
        return this;
    }

    public w v(boolean z) {
        this.o = z;
        return this;
    }
}
