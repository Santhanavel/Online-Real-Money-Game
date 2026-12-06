package androidx.fragment.app;

import android.util.Log;
import androidx.lifecycle.Lifecycle;
import java.io.PrintWriter;
import java.util.ArrayList;

/* JADX INFO: compiled from: BackStackRecord.java */
/* JADX INFO: loaded from: classes.dex */
final class a extends w implements m.o {
    final m q;
    boolean r;
    int s;

    a(m mVar) {
        super(mVar.s0(), mVar.v0() != null ? mVar.v0().f().getClassLoader() : null);
        this.s = -1;
        this.q = mVar;
    }

    private static boolean G(w.a aVar) {
        Fragment fragment = aVar.f1384b;
        return (fragment == null || !fragment.mAdded || fragment.mView == null || fragment.mDetached || fragment.mHidden || !fragment.isPostponed()) ? false : true;
    }

    void A() {
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            w.a aVar = this.a.get(i);
            Fragment fragment = aVar.f1384b;
            if (fragment != null) {
                fragment.setPopDirection(false);
                fragment.setNextTransition(this.f);
                fragment.setSharedElementNames(this.m, this.n);
            }
            switch (aVar.a) {
                case 1:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.n1(fragment, false);
                    this.q.g(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.f1(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.E0(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.n1(fragment, false);
                    this.q.r1(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.y(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.n1(fragment, false);
                    this.q.l(fragment);
                    break;
                case 8:
                    this.q.p1(fragment);
                    break;
                case 9:
                    this.q.p1(null);
                    break;
                case 10:
                    this.q.o1(fragment, aVar.h);
                    break;
            }
            if (!this.o && aVar.a != 1 && fragment != null && !m.P) {
                this.q.R0(fragment);
            }
        }
        if (this.o || m.P) {
            return;
        }
        m mVar = this.q;
        mVar.S0(mVar.q, true);
    }

    void B(boolean z) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            w.a aVar = this.a.get(size);
            Fragment fragment = aVar.f1384b;
            if (fragment != null) {
                fragment.setPopDirection(true);
                fragment.setNextTransition(m.k1(this.f));
                fragment.setSharedElementNames(this.n, this.m);
            }
            switch (aVar.a) {
                case 1:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.n1(fragment, true);
                    this.q.f1(fragment);
                    break;
                case 2:
                default:
                    throw new IllegalArgumentException("Unknown cmd: " + aVar.a);
                case 3:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.g(fragment);
                    break;
                case 4:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.r1(fragment);
                    break;
                case 5:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.n1(fragment, true);
                    this.q.E0(fragment);
                    break;
                case 6:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.l(fragment);
                    break;
                case 7:
                    fragment.setAnimations(aVar.c, aVar.d, aVar.f1385e, aVar.f);
                    this.q.n1(fragment, true);
                    this.q.y(fragment);
                    break;
                case 8:
                    this.q.p1(null);
                    break;
                case 9:
                    this.q.p1(fragment);
                    break;
                case 10:
                    this.q.o1(fragment, aVar.g);
                    break;
            }
            if (!this.o && aVar.a != 3 && fragment != null && !m.P) {
                this.q.R0(fragment);
            }
        }
        if (this.o || !z || m.P) {
            return;
        }
        m mVar = this.q;
        mVar.S0(mVar.q, true);
    }

    /* JADX WARN: Code duplicated, block: B:34:0x00b2  */
    Fragment C(ArrayList<Fragment> arrayList, Fragment fragment) {
        Fragment fragment2 = fragment;
        int i = 0;
        while (i < this.a.size()) {
            w.a aVar = this.a.get(i);
            int i2 = aVar.a;
            if (i2 == 1) {
                arrayList.add(aVar.f1384b);
            } else if (i2 == 2) {
                Fragment fragment3 = aVar.f1384b;
                int i3 = fragment3.mContainerId;
                boolean z = false;
                for (int size = arrayList.size() - 1; size >= 0; size--) {
                    Fragment fragment4 = arrayList.get(size);
                    if (fragment4.mContainerId == i3) {
                        if (fragment4 == fragment3) {
                            z = true;
                        } else {
                            if (fragment4 == fragment2) {
                                this.a.add(i, new w.a(9, fragment4));
                                i++;
                                fragment2 = null;
                            }
                            w.a aVar2 = new w.a(3, fragment4);
                            aVar2.c = aVar.c;
                            aVar2.f1385e = aVar.f1385e;
                            aVar2.d = aVar.d;
                            aVar2.f = aVar.f;
                            this.a.add(i, aVar2);
                            arrayList.remove(fragment4);
                            i++;
                        }
                    }
                }
                if (z) {
                    this.a.remove(i);
                    i--;
                } else {
                    aVar.a = 1;
                    arrayList.add(fragment3);
                }
            } else if (i2 == 3 || i2 == 6) {
                arrayList.remove(aVar.f1384b);
                Fragment fragment5 = aVar.f1384b;
                if (fragment5 == fragment2) {
                    this.a.add(i, new w.a(9, fragment5));
                    i++;
                    fragment2 = null;
                }
            } else if (i2 == 7) {
                arrayList.add(aVar.f1384b);
            } else if (i2 == 8) {
                this.a.add(i, new w.a(9, fragment2));
                i++;
                fragment2 = aVar.f1384b;
            }
            i++;
        }
        return fragment2;
    }

    public String D() {
        return this.h;
    }

    boolean E(int i) {
        int size = this.a.size();
        for (int i2 = 0; i2 < size; i2++) {
            Fragment fragment = this.a.get(i2).f1384b;
            int i3 = fragment != null ? fragment.mContainerId : 0;
            if (i3 != 0 && i3 == i) {
                return true;
            }
        }
        return false;
    }

    boolean F(ArrayList<a> arrayList, int i, int i2) {
        if (i2 == i) {
            return false;
        }
        int size = this.a.size();
        int i3 = -1;
        for (int i4 = 0; i4 < size; i4++) {
            Fragment fragment = this.a.get(i4).f1384b;
            int i5 = fragment != null ? fragment.mContainerId : 0;
            if (i5 != 0 && i5 != i3) {
                for (int i6 = i; i6 < i2; i6++) {
                    a aVar = arrayList.get(i6);
                    int size2 = aVar.a.size();
                    for (int i7 = 0; i7 < size2; i7++) {
                        Fragment fragment2 = aVar.a.get(i7).f1384b;
                        if ((fragment2 != null ? fragment2.mContainerId : 0) == i5) {
                            return true;
                        }
                    }
                }
                i3 = i5;
            }
        }
        return false;
    }

    boolean H() {
        for (int i = 0; i < this.a.size(); i++) {
            if (G(this.a.get(i))) {
                return true;
            }
        }
        return false;
    }

    public void I() {
        if (this.p != null) {
            for (int i = 0; i < this.p.size(); i++) {
                this.p.get(i).run();
            }
            this.p = null;
        }
    }

    void J(Fragment.k kVar) {
        for (int i = 0; i < this.a.size(); i++) {
            w.a aVar = this.a.get(i);
            if (G(aVar)) {
                aVar.f1384b.setOnStartEnterTransitionListener(kVar);
            }
        }
    }

    /* JADX WARN: Code duplicated, block: B:13:0x0027  */
    /* JADX WARN: Code duplicated, block: B:14:0x002d  */
    Fragment K(ArrayList<Fragment> arrayList, Fragment fragment) {
        for (int size = this.a.size() - 1; size >= 0; size--) {
            w.a aVar = this.a.get(size);
            int i = aVar.a;
            if (i == 1) {
                arrayList.remove(aVar.f1384b);
            } else if (i != 3) {
                switch (i) {
                    case 6:
                        arrayList.add(aVar.f1384b);
                        break;
                    case 7:
                        arrayList.remove(aVar.f1384b);
                        break;
                    case 8:
                        fragment = null;
                        break;
                    case 9:
                        fragment = aVar.f1384b;
                        break;
                    case 10:
                        aVar.h = aVar.g;
                        break;
                }
            } else {
                arrayList.add(aVar.f1384b);
            }
        }
        return fragment;
    }

    @Override // androidx.fragment.app.m.o
    public boolean a(ArrayList<a> arrayList, ArrayList<Boolean> arrayList2) {
        if (m.H0(2)) {
            Log.v("FragmentManager", "Run: " + this);
        }
        arrayList.add(this);
        arrayList2.add(Boolean.FALSE);
        if (!this.g) {
            return true;
        }
        this.q.e(this);
        return true;
    }

    @Override // androidx.fragment.app.w
    public int h() {
        return x(false);
    }

    @Override // androidx.fragment.app.w
    public int i() {
        return x(true);
    }

    @Override // androidx.fragment.app.w
    public void j() {
        m();
        this.q.c0(this, false);
    }

    @Override // androidx.fragment.app.w
    public void k() {
        m();
        this.q.c0(this, true);
    }

    @Override // androidx.fragment.app.w
    public w l(Fragment fragment) {
        m mVar = fragment.mFragmentManager;
        if (mVar == null || mVar == this.q) {
            super.l(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot detach Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    @Override // androidx.fragment.app.w
    void n(int i, Fragment fragment, String str, int i2) {
        super.n(i, fragment, str, i2);
        fragment.mFragmentManager = this.q;
    }

    @Override // androidx.fragment.app.w
    public w o(Fragment fragment) {
        m mVar = fragment.mFragmentManager;
        if (mVar == null || mVar == this.q) {
            super.o(fragment);
            return this;
        }
        throw new IllegalStateException("Cannot remove Fragment attached to a different FragmentManager. Fragment " + fragment.toString() + " is already attached to a FragmentManager.");
    }

    public String toString() {
        StringBuilder sb = new StringBuilder(128);
        sb.append("BackStackEntry{");
        sb.append(Integer.toHexString(System.identityHashCode(this)));
        if (this.s >= 0) {
            sb.append(" #");
            sb.append(this.s);
        }
        if (this.h != null) {
            sb.append(" ");
            sb.append(this.h);
        }
        sb.append("}");
        return sb.toString();
    }

    @Override // androidx.fragment.app.w
    public w u(Fragment fragment, Lifecycle.State state) {
        if (fragment.mFragmentManager != this.q) {
            throw new IllegalArgumentException("Cannot setMaxLifecycle for Fragment not attached to FragmentManager " + this.q);
        }
        if (state == Lifecycle.State.INITIALIZED && fragment.mState > -1) {
            throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + " after the Fragment has been created");
        }
        if (state != Lifecycle.State.DESTROYED) {
            super.u(fragment, state);
            return this;
        }
        throw new IllegalArgumentException("Cannot set maximum Lifecycle to " + state + ". Use remove() to remove the fragment from the FragmentManager and trigger its destruction.");
    }

    void w(int i) {
        if (this.g) {
            if (m.H0(2)) {
                Log.v("FragmentManager", "Bump nesting in " + this + " by " + i);
            }
            int size = this.a.size();
            for (int i2 = 0; i2 < size; i2++) {
                w.a aVar = this.a.get(i2);
                Fragment fragment = aVar.f1384b;
                if (fragment != null) {
                    fragment.mBackStackNesting += i;
                    if (m.H0(2)) {
                        Log.v("FragmentManager", "Bump nesting of " + aVar.f1384b + " to " + aVar.f1384b.mBackStackNesting);
                    }
                }
            }
        }
    }

    int x(boolean z) {
        if (this.r) {
            throw new IllegalStateException("commit already called");
        }
        if (m.H0(2)) {
            Log.v("FragmentManager", "Commit: " + this);
            PrintWriter printWriter = new PrintWriter(new b0("FragmentManager"));
            y("  ", printWriter);
            printWriter.close();
        }
        this.r = true;
        if (this.g) {
            this.s = this.q.j();
        } else {
            this.s = -1;
        }
        this.q.Z(this, z);
        return this.s;
    }

    public void y(String str, PrintWriter printWriter) {
        z(str, printWriter, true);
    }

    public void z(String str, PrintWriter printWriter, boolean z) {
        String str2;
        if (z) {
            printWriter.print(str);
            printWriter.print("mName=");
            printWriter.print(this.h);
            printWriter.print(" mIndex=");
            printWriter.print(this.s);
            printWriter.print(" mCommitted=");
            printWriter.println(this.r);
            if (this.f != 0) {
                printWriter.print(str);
                printWriter.print("mTransition=#");
                printWriter.print(Integer.toHexString(this.f));
            }
            if (this.f1382b != 0 || this.c != 0) {
                printWriter.print(str);
                printWriter.print("mEnterAnim=#");
                printWriter.print(Integer.toHexString(this.f1382b));
                printWriter.print(" mExitAnim=#");
                printWriter.println(Integer.toHexString(this.c));
            }
            if (this.d != 0 || this.f1383e != 0) {
                printWriter.print(str);
                printWriter.print("mPopEnterAnim=#");
                printWriter.print(Integer.toHexString(this.d));
                printWriter.print(" mPopExitAnim=#");
                printWriter.println(Integer.toHexString(this.f1383e));
            }
            if (this.i != 0 || this.j != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbTitleRes=#");
                printWriter.print(Integer.toHexString(this.i));
                printWriter.print(" mBreadCrumbTitleText=");
                printWriter.println(this.j);
            }
            if (this.k != 0 || this.l != null) {
                printWriter.print(str);
                printWriter.print("mBreadCrumbShortTitleRes=#");
                printWriter.print(Integer.toHexString(this.k));
                printWriter.print(" mBreadCrumbShortTitleText=");
                printWriter.println(this.l);
            }
        }
        if (this.a.isEmpty()) {
            return;
        }
        printWriter.print(str);
        printWriter.println("Operations:");
        int size = this.a.size();
        for (int i = 0; i < size; i++) {
            w.a aVar = this.a.get(i);
            switch (aVar.a) {
                case 0:
                    str2 = "NULL";
                    break;
                case 1:
                    str2 = "ADD";
                    break;
                case 2:
                    str2 = "REPLACE";
                    break;
                case 3:
                    str2 = "REMOVE";
                    break;
                case 4:
                    str2 = "HIDE";
                    break;
                case 5:
                    str2 = "SHOW";
                    break;
                case 6:
                    str2 = "DETACH";
                    break;
                case 7:
                    str2 = "ATTACH";
                    break;
                case 8:
                    str2 = "SET_PRIMARY_NAV";
                    break;
                case 9:
                    str2 = "UNSET_PRIMARY_NAV";
                    break;
                case 10:
                    str2 = "OP_SET_MAX_LIFECYCLE";
                    break;
                default:
                    str2 = "cmd=" + aVar.a;
                    break;
            }
            printWriter.print(str);
            printWriter.print("  Op #");
            printWriter.print(i);
            printWriter.print(": ");
            printWriter.print(str2);
            printWriter.print(" ");
            printWriter.println(aVar.f1384b);
            if (z) {
                if (aVar.c != 0 || aVar.d != 0) {
                    printWriter.print(str);
                    printWriter.print("enterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.c));
                    printWriter.print(" exitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.d));
                }
                if (aVar.f1385e != 0 || aVar.f != 0) {
                    printWriter.print(str);
                    printWriter.print("popEnterAnim=#");
                    printWriter.print(Integer.toHexString(aVar.f1385e));
                    printWriter.print(" popExitAnim=#");
                    printWriter.println(Integer.toHexString(aVar.f));
                }
            }
        }
    }
}
