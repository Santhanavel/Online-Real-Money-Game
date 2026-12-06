package androidx.recyclerview.widget;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.PointF;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.accessibility.AccessibilityEvent;
import java.util.List;

/* JADX INFO: loaded from: classes.dex */
public class LinearLayoutManager extends RecyclerView.o implements RecyclerView.z.b {
    int A;
    int B;
    private boolean C;
    d D;
    final a E;
    private final b F;
    private int G;
    private int[] H;
    int s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private c f1475t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    j f1476u;
    private boolean v;
    private boolean w;
    boolean x;
    private boolean y;
    private boolean z;

    static class a {
        j a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1477b;
        int c;
        boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        boolean f1478e;

        a() {
            e();
        }

        void a() {
            this.c = this.d ? this.a.i() : this.a.m();
        }

        public void b(View view, int i) {
            if (this.d) {
                this.c = this.a.d(view) + this.a.o();
            } else {
                this.c = this.a.g(view);
            }
            this.f1477b = i;
        }

        public void c(View view, int i) {
            int iO = this.a.o();
            if (iO >= 0) {
                b(view, i);
                return;
            }
            this.f1477b = i;
            if (this.d) {
                int i2 = (this.a.i() - iO) - this.a.d(view);
                this.c = this.a.i() - i2;
                if (i2 > 0) {
                    int iE = this.c - this.a.e(view);
                    int iM = this.a.m();
                    int iMin = iE - (iM + Math.min(this.a.g(view) - iM, 0));
                    if (iMin < 0) {
                        this.c += Math.min(i2, -iMin);
                        return;
                    }
                    return;
                }
                return;
            }
            int iG = this.a.g(view);
            int iM2 = iG - this.a.m();
            this.c = iG;
            if (iM2 > 0) {
                int i3 = (this.a.i() - Math.min(0, (this.a.i() - iO) - this.a.d(view))) - (iG + this.a.e(view));
                if (i3 < 0) {
                    this.c -= Math.min(iM2, -i3);
                }
            }
        }

        boolean d(View view, RecyclerView.a0 a0Var) {
            RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
            return !pVar.c() && pVar.a() >= 0 && pVar.a() < a0Var.b();
        }

        void e() {
            this.f1477b = -1;
            this.c = RecyclerView.UNDEFINED_DURATION;
            this.d = false;
            this.f1478e = false;
        }

        public String toString() {
            return "AnchorInfo{mPosition=" + this.f1477b + ", mCoordinate=" + this.c + ", mLayoutFromEnd=" + this.d + ", mValid=" + this.f1478e + '}';
        }
    }

    protected static class b {
        public int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f1479b;
        public boolean c;
        public boolean d;

        protected b() {
        }

        void a() {
            this.a = 0;
            this.f1479b = false;
            this.c = false;
            this.d = false;
        }
    }

    static class c {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1480b;
        int c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f1481e;
        int f;
        int g;
        boolean j;
        int k;
        boolean m;
        boolean a = true;
        int h = 0;
        int i = 0;
        List<RecyclerView.d0> l = null;

        c() {
        }

        private View e() {
            int size = this.l.size();
            for (int i = 0; i < size; i++) {
                View view = this.l.get(i).a;
                RecyclerView.p pVar = (RecyclerView.p) view.getLayoutParams();
                if (!pVar.c() && this.d == pVar.a()) {
                    b(view);
                    return view;
                }
            }
            return null;
        }

        public void a() {
            b(null);
        }

        public void b(View view) {
            View viewF = f(view);
            if (viewF == null) {
                this.d = -1;
            } else {
                this.d = ((RecyclerView.p) viewF.getLayoutParams()).a();
            }
        }

        boolean c(RecyclerView.a0 a0Var) {
            int i = this.d;
            return i >= 0 && i < a0Var.b();
        }

        View d(RecyclerView.v vVar) {
            if (this.l != null) {
                return e();
            }
            View viewO = vVar.o(this.d);
            this.d += this.f1481e;
            return viewO;
        }

        public View f(View view) {
            int iA;
            int size = this.l.size();
            View view2 = null;
            int i = Integer.MAX_VALUE;
            for (int i2 = 0; i2 < size; i2++) {
                View view3 = this.l.get(i2).a;
                RecyclerView.p pVar = (RecyclerView.p) view3.getLayoutParams();
                if (view3 != view && !pVar.c() && (iA = (pVar.a() - this.d) * this.f1481e) >= 0 && iA < i) {
                    view2 = view3;
                    if (iA == 0) {
                        break;
                    }
                    i = iA;
                }
            }
            return view2;
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class d implements Parcelable {
        public static final Parcelable.Creator<d> CREATOR = new a();
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f1482b;
        boolean c;

        class a implements Parcelable.Creator<d> {
            a() {
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public d createFromParcel(Parcel parcel) {
                return new d(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
            public d[] newArray(int i) {
                return new d[i];
            }
        }

        public d() {
        }

        boolean a() {
            return this.a >= 0;
        }

        void b() {
            this.a = -1;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.f1482b);
            parcel.writeInt(this.c ? 1 : 0);
        }

        d(Parcel parcel) {
            this.a = parcel.readInt();
            this.f1482b = parcel.readInt();
            this.c = parcel.readInt() == 1;
        }

        public d(d dVar) {
            this.a = dVar.a;
            this.f1482b = dVar.f1482b;
            this.c = dVar.c;
        }
    }

    public LinearLayoutManager(Context context) {
        this(context, 1, false);
    }

    private boolean B2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        View viewF2;
        boolean z = false;
        if (J() == 0) {
            return false;
        }
        View viewV = V();
        if (viewV != null && aVar.d(viewV, a0Var)) {
            aVar.c(viewV, h0(viewV));
            return true;
        }
        boolean z2 = this.v;
        boolean z3 = this.y;
        if (z2 != z3 || (viewF2 = f2(vVar, a0Var, aVar.d, z3)) == null) {
            return false;
        }
        aVar.b(viewF2, h0(viewF2));
        if (!a0Var.e() && L1()) {
            int iG = this.f1476u.g(viewF2);
            int iD = this.f1476u.d(viewF2);
            int iM = this.f1476u.m();
            int i = this.f1476u.i();
            boolean z4 = iD <= iM && iG < iM;
            if (iG >= i && iD > i) {
                z = true;
            }
            if (z4 || z) {
                if (aVar.d) {
                    iM = i;
                }
                aVar.c = iM;
            }
        }
        return true;
    }

    private boolean C2(RecyclerView.a0 a0Var, a aVar) {
        int i;
        if (!a0Var.e() && (i = this.A) != -1) {
            if (i >= 0 && i < a0Var.b()) {
                aVar.f1477b = this.A;
                d dVar = this.D;
                if (dVar != null && dVar.a()) {
                    boolean z = this.D.c;
                    aVar.d = z;
                    if (z) {
                        aVar.c = this.f1476u.i() - this.D.f1482b;
                    } else {
                        aVar.c = this.f1476u.m() + this.D.f1482b;
                    }
                    return true;
                }
                if (this.B != Integer.MIN_VALUE) {
                    boolean z2 = this.x;
                    aVar.d = z2;
                    if (z2) {
                        aVar.c = this.f1476u.i() - this.B;
                    } else {
                        aVar.c = this.f1476u.m() + this.B;
                    }
                    return true;
                }
                View viewC = C(this.A);
                if (viewC == null) {
                    if (J() > 0) {
                        aVar.d = (this.A < h0(I(0))) == this.x;
                    }
                    aVar.a();
                } else {
                    if (this.f1476u.e(viewC) > this.f1476u.n()) {
                        aVar.a();
                        return true;
                    }
                    if (this.f1476u.g(viewC) - this.f1476u.m() < 0) {
                        aVar.c = this.f1476u.m();
                        aVar.d = false;
                        return true;
                    }
                    if (this.f1476u.i() - this.f1476u.d(viewC) < 0) {
                        aVar.c = this.f1476u.i();
                        aVar.d = true;
                        return true;
                    }
                    aVar.c = aVar.d ? this.f1476u.d(viewC) + this.f1476u.o() : this.f1476u.g(viewC);
                }
                return true;
            }
            this.A = -1;
            this.B = RecyclerView.UNDEFINED_DURATION;
        }
        return false;
    }

    private void D2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar) {
        if (C2(a0Var, aVar) || B2(vVar, a0Var, aVar)) {
            return;
        }
        aVar.a();
        aVar.f1477b = this.y ? a0Var.b() - 1 : 0;
    }

    private void E2(int i, int i2, boolean z, RecyclerView.a0 a0Var) {
        int iM;
        this.f1475t.m = v2();
        this.f1475t.f = i;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        M1(a0Var, iArr);
        int iMax = Math.max(0, this.H[0]);
        int iMax2 = Math.max(0, this.H[1]);
        boolean z2 = i == 1;
        this.f1475t.h = z2 ? iMax2 : iMax;
        c cVar = this.f1475t;
        if (!z2) {
            iMax = iMax2;
        }
        cVar.i = iMax;
        if (z2) {
            this.f1475t.h += this.f1476u.j();
            View viewI2 = i2();
            this.f1475t.f1481e = this.x ? -1 : 1;
            c cVar2 = this.f1475t;
            int iH0 = h0(viewI2);
            c cVar3 = this.f1475t;
            cVar2.d = iH0 + cVar3.f1481e;
            cVar3.f1480b = this.f1476u.d(viewI2);
            iM = this.f1476u.d(viewI2) - this.f1476u.i();
        } else {
            View viewJ2 = j2();
            this.f1475t.h += this.f1476u.m();
            this.f1475t.f1481e = this.x ? 1 : -1;
            c cVar4 = this.f1475t;
            int iH1 = h0(viewJ2);
            c cVar5 = this.f1475t;
            cVar4.d = iH1 + cVar5.f1481e;
            cVar5.f1480b = this.f1476u.g(viewJ2);
            iM = (-this.f1476u.g(viewJ2)) + this.f1476u.m();
        }
        c cVar6 = this.f1475t;
        cVar6.c = i2;
        if (z) {
            cVar6.c = i2 - iM;
        }
        this.f1475t.g = iM;
    }

    private void F2(int i, int i2) {
        this.f1475t.c = this.f1476u.i() - i2;
        this.f1475t.f1481e = this.x ? -1 : 1;
        c cVar = this.f1475t;
        cVar.d = i;
        cVar.f = 1;
        cVar.f1480b = i2;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
    }

    private void G2(a aVar) {
        F2(aVar.f1477b, aVar.c);
    }

    private void H2(int i, int i2) {
        this.f1475t.c = i2 - this.f1476u.m();
        c cVar = this.f1475t;
        cVar.d = i;
        cVar.f1481e = this.x ? 1 : -1;
        c cVar2 = this.f1475t;
        cVar2.f = -1;
        cVar2.f1480b = i2;
        cVar2.g = RecyclerView.UNDEFINED_DURATION;
    }

    private void I2(a aVar) {
        H2(aVar.f1477b, aVar.c);
    }

    private int O1(RecyclerView.a0 a0Var) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return m.a(a0Var, this.f1476u, X1(!this.z, true), W1(!this.z, true), this, this.z);
    }

    private int P1(RecyclerView.a0 a0Var) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return m.b(a0Var, this.f1476u, X1(!this.z, true), W1(!this.z, true), this, this.z, this.x);
    }

    private int Q1(RecyclerView.a0 a0Var) {
        if (J() == 0) {
            return 0;
        }
        T1();
        return m.c(a0Var, this.f1476u, X1(!this.z, true), W1(!this.z, true), this, this.z);
    }

    private View V1() {
        return b2(0, J());
    }

    private View Z1() {
        return b2(J() - 1, -1);
    }

    private View d2() {
        return this.x ? V1() : Z1();
    }

    private View e2() {
        return this.x ? Z1() : V1();
    }

    private int g2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int i2;
        int i3 = this.f1476u.i() - i;
        if (i3 <= 0) {
            return 0;
        }
        int i4 = -x2(-i3, vVar, a0Var);
        int i5 = i + i4;
        if (!z || (i2 = this.f1476u.i() - i5) <= 0) {
            return i4;
        }
        this.f1476u.r(i2);
        return i2 + i4;
    }

    private int h2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z) {
        int iM;
        int iM2 = i - this.f1476u.m();
        if (iM2 <= 0) {
            return 0;
        }
        int i2 = -x2(iM2, vVar, a0Var);
        int i3 = i + i2;
        if (!z || (iM = i3 - this.f1476u.m()) <= 0) {
            return i2;
        }
        this.f1476u.r(-iM);
        return i2 - iM;
    }

    private View i2() {
        return I(this.x ? 0 : J() - 1);
    }

    private View j2() {
        return I(this.x ? J() - 1 : 0);
    }

    private void p2(RecyclerView.v vVar, RecyclerView.a0 a0Var, int i, int i2) {
        if (!a0Var.g() || J() == 0 || a0Var.e() || !L1()) {
            return;
        }
        List<RecyclerView.d0> listK = vVar.k();
        int size = listK.size();
        int iH0 = h0(I(0));
        int iE = 0;
        int iE2 = 0;
        for (int i3 = 0; i3 < size; i3++) {
            RecyclerView.d0 d0Var = listK.get(i3);
            if (!d0Var.v()) {
                if (((d0Var.m() < iH0) != this.x ? (byte) -1 : (byte) 1) == -1) {
                    iE += this.f1476u.e(d0Var.a);
                } else {
                    iE2 += this.f1476u.e(d0Var.a);
                }
            }
        }
        this.f1475t.l = listK;
        if (iE > 0) {
            H2(h0(j2()), i);
            c cVar = this.f1475t;
            cVar.h = iE;
            cVar.c = 0;
            cVar.a();
            U1(vVar, this.f1475t, a0Var, false);
        }
        if (iE2 > 0) {
            F2(h0(i2()), i2);
            c cVar2 = this.f1475t;
            cVar2.h = iE2;
            cVar2.c = 0;
            cVar2.a();
            U1(vVar, this.f1475t, a0Var, false);
        }
        this.f1475t.l = null;
    }

    private void r2(RecyclerView.v vVar, c cVar) {
        if (!cVar.a || cVar.m) {
            return;
        }
        int i = cVar.g;
        int i2 = cVar.i;
        if (cVar.f == -1) {
            t2(vVar, i, i2);
        } else {
            u2(vVar, i, i2);
        }
    }

    private void s2(RecyclerView.v vVar, int i, int i2) {
        if (i == i2) {
            return;
        }
        if (i2 <= i) {
            while (i > i2) {
                n1(i, vVar);
                i--;
            }
        } else {
            for (int i3 = i2 - 1; i3 >= i; i3--) {
                n1(i3, vVar);
            }
        }
    }

    private void t2(RecyclerView.v vVar, int i, int i2) {
        int iJ = J();
        if (i < 0) {
            return;
        }
        int iH = (this.f1476u.h() - i) + i2;
        if (this.x) {
            for (int i3 = 0; i3 < iJ; i3++) {
                View viewI = I(i3);
                if (this.f1476u.g(viewI) < iH || this.f1476u.q(viewI) < iH) {
                    s2(vVar, 0, i3);
                    return;
                }
            }
            return;
        }
        int i4 = iJ - 1;
        for (int i5 = i4; i5 >= 0; i5--) {
            View viewI2 = I(i5);
            if (this.f1476u.g(viewI2) < iH || this.f1476u.q(viewI2) < iH) {
                s2(vVar, i4, i5);
                return;
            }
        }
    }

    private void u2(RecyclerView.v vVar, int i, int i2) {
        if (i < 0) {
            return;
        }
        int i3 = i - i2;
        int iJ = J();
        if (!this.x) {
            for (int i4 = 0; i4 < iJ; i4++) {
                View viewI = I(i4);
                if (this.f1476u.d(viewI) > i3 || this.f1476u.p(viewI) > i3) {
                    s2(vVar, 0, i4);
                    return;
                }
            }
            return;
        }
        int i5 = iJ - 1;
        for (int i6 = i5; i6 >= 0; i6--) {
            View viewI2 = I(i6);
            if (this.f1476u.d(viewI2) > i3 || this.f1476u.p(viewI2) > i3) {
                s2(vVar, i5, i6);
                return;
            }
        }
    }

    private void w2() {
        if (this.s == 1 || !m2()) {
            this.x = this.w;
        } else {
            this.x = !this.w;
        }
    }

    public void A2(boolean z) {
        g(null);
        if (this.y == z) {
            return;
        }
        this.y = z;
        t1();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View C(int i) {
        int iJ = J();
        if (iJ == 0) {
            return null;
        }
        int iH0 = i - h0(I(0));
        if (iH0 >= 0 && iH0 < iJ) {
            View viewI = I(iH0);
            if (h0(viewI) == i) {
                return viewI;
            }
        }
        return super.C(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public RecyclerView.p D() {
        return new RecyclerView.p(-2, -2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    boolean G1() {
        return (X() == 1073741824 || p0() == 1073741824 || !q0()) ? false : true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I0(RecyclerView recyclerView, RecyclerView.v vVar) {
        super.I0(recyclerView, vVar);
        if (this.C) {
            k1(vVar);
            vVar.c();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void I1(RecyclerView recyclerView, RecyclerView.a0 a0Var, int i) {
        g gVar = new g(recyclerView.getContext());
        gVar.p(i);
        J1(gVar);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public View J0(View view, int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int iR1;
        w2();
        if (J() == 0 || (iR1 = R1(i)) == Integer.MIN_VALUE) {
            return null;
        }
        T1();
        E2(iR1, (int) (this.f1476u.n() * 0.33333334f), false, a0Var);
        c cVar = this.f1475t;
        cVar.g = RecyclerView.UNDEFINED_DURATION;
        cVar.a = false;
        U1(vVar, cVar, a0Var, true);
        View viewE2 = iR1 == -1 ? e2() : d2();
        View viewJ2 = iR1 == -1 ? j2() : i2();
        if (!viewJ2.hasFocusable()) {
            return viewE2;
        }
        if (viewE2 == null) {
            return null;
        }
        return viewJ2;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void K0(AccessibilityEvent accessibilityEvent) {
        super.K0(accessibilityEvent);
        if (J() > 0) {
            accessibilityEvent.setFromIndex(Y1());
            accessibilityEvent.setToIndex(a2());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean L1() {
        return this.D == null && this.v == this.y;
    }

    protected void M1(RecyclerView.a0 a0Var, int[] iArr) {
        int i;
        int iK2 = k2(a0Var);
        if (this.f1475t.f == -1) {
            i = 0;
        } else {
            i = iK2;
            iK2 = 0;
        }
        iArr[0] = iK2;
        iArr[1] = i;
    }

    void N1(RecyclerView.a0 a0Var, c cVar, RecyclerView.o.c cVar2) {
        int i = cVar.d;
        if (i < 0 || i >= a0Var.b()) {
            return;
        }
        cVar2.a(i, Math.max(0, cVar.g));
    }

    int R1(int i) {
        if (i == 1) {
            return (this.s != 1 && m2()) ? 1 : -1;
        }
        if (i == 2) {
            return (this.s != 1 && m2()) ? -1 : 1;
        }
        if (i == 17) {
            if (this.s == 0) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 33) {
            if (this.s == 1) {
                return -1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 66) {
            if (this.s == 0) {
                return 1;
            }
            return RecyclerView.UNDEFINED_DURATION;
        }
        if (i == 130 && this.s == 1) {
            return 1;
        }
        return RecyclerView.UNDEFINED_DURATION;
    }

    c S1() {
        return new c();
    }

    void T1() {
        if (this.f1475t == null) {
            this.f1475t = S1();
        }
    }

    int U1(RecyclerView.v vVar, c cVar, RecyclerView.a0 a0Var, boolean z) {
        int i = cVar.c;
        int i2 = cVar.g;
        if (i2 != Integer.MIN_VALUE) {
            if (i < 0) {
                cVar.g = i2 + i;
            }
            r2(vVar, cVar);
        }
        int i3 = cVar.c + cVar.h;
        b bVar = this.F;
        while (true) {
            if ((!cVar.m && i3 <= 0) || !cVar.c(a0Var)) {
                break;
            }
            bVar.a();
            o2(vVar, a0Var, cVar, bVar);
            if (!bVar.f1479b) {
                cVar.f1480b += bVar.a * cVar.f;
                if (!bVar.c || cVar.l != null || !a0Var.e()) {
                    int i4 = cVar.c;
                    int i5 = bVar.a;
                    cVar.c = i4 - i5;
                    i3 -= i5;
                }
                int i6 = cVar.g;
                if (i6 != Integer.MIN_VALUE) {
                    int i7 = i6 + bVar.a;
                    cVar.g = i7;
                    int i8 = cVar.c;
                    if (i8 < 0) {
                        cVar.g = i7 + i8;
                    }
                    r2(vVar, cVar);
                }
                if (z && bVar.d) {
                    break;
                }
            } else {
                break;
            }
        }
        return i - cVar.c;
    }

    View W1(boolean z, boolean z2) {
        return this.x ? c2(0, J(), z, z2) : c2(J() - 1, -1, z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void X0(RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        int i;
        int i2;
        int i3;
        int i4;
        int iG2;
        int i5;
        View viewC;
        int iG;
        int i6;
        int i7 = -1;
        if (!(this.D == null && this.A == -1) && a0Var.b() == 0) {
            k1(vVar);
            return;
        }
        d dVar = this.D;
        if (dVar != null && dVar.a()) {
            this.A = this.D.a;
        }
        T1();
        this.f1475t.a = false;
        w2();
        View viewV = V();
        if (!this.E.f1478e || this.A != -1 || this.D != null) {
            this.E.e();
            a aVar = this.E;
            aVar.d = this.x ^ this.y;
            D2(vVar, a0Var, aVar);
            this.E.f1478e = true;
        } else if (viewV != null && (this.f1476u.g(viewV) >= this.f1476u.i() || this.f1476u.d(viewV) <= this.f1476u.m())) {
            this.E.c(viewV, h0(viewV));
        }
        c cVar = this.f1475t;
        cVar.f = cVar.k >= 0 ? 1 : -1;
        int[] iArr = this.H;
        iArr[0] = 0;
        iArr[1] = 0;
        M1(a0Var, iArr);
        int iMax = Math.max(0, this.H[0]) + this.f1476u.m();
        int iMax2 = Math.max(0, this.H[1]) + this.f1476u.j();
        if (a0Var.e() && (i5 = this.A) != -1 && this.B != Integer.MIN_VALUE && (viewC = C(i5)) != null) {
            if (this.x) {
                i6 = this.f1476u.i() - this.f1476u.d(viewC);
                iG = this.B;
            } else {
                iG = this.f1476u.g(viewC) - this.f1476u.m();
                i6 = this.B;
            }
            int i8 = i6 - iG;
            if (i8 > 0) {
                iMax += i8;
            } else {
                iMax2 -= i8;
            }
        }
        if (!this.E.d ? !this.x : this.x) {
            i7 = 1;
        }
        q2(vVar, a0Var, this.E, i7);
        w(vVar);
        this.f1475t.m = v2();
        this.f1475t.j = a0Var.e();
        this.f1475t.i = 0;
        a aVar2 = this.E;
        if (aVar2.d) {
            I2(aVar2);
            c cVar2 = this.f1475t;
            cVar2.h = iMax;
            U1(vVar, cVar2, a0Var, false);
            c cVar3 = this.f1475t;
            i2 = cVar3.f1480b;
            int i9 = cVar3.d;
            int i10 = cVar3.c;
            if (i10 > 0) {
                iMax2 += i10;
            }
            G2(this.E);
            c cVar4 = this.f1475t;
            cVar4.h = iMax2;
            cVar4.d += cVar4.f1481e;
            U1(vVar, cVar4, a0Var, false);
            c cVar5 = this.f1475t;
            i = cVar5.f1480b;
            int i11 = cVar5.c;
            if (i11 > 0) {
                H2(i9, i2);
                c cVar6 = this.f1475t;
                cVar6.h = i11;
                U1(vVar, cVar6, a0Var, false);
                i2 = this.f1475t.f1480b;
            }
        } else {
            G2(aVar2);
            c cVar7 = this.f1475t;
            cVar7.h = iMax2;
            U1(vVar, cVar7, a0Var, false);
            c cVar8 = this.f1475t;
            i = cVar8.f1480b;
            int i12 = cVar8.d;
            int i13 = cVar8.c;
            if (i13 > 0) {
                iMax += i13;
            }
            I2(this.E);
            c cVar9 = this.f1475t;
            cVar9.h = iMax;
            cVar9.d += cVar9.f1481e;
            U1(vVar, cVar9, a0Var, false);
            c cVar10 = this.f1475t;
            i2 = cVar10.f1480b;
            int i14 = cVar10.c;
            if (i14 > 0) {
                F2(i12, i);
                c cVar11 = this.f1475t;
                cVar11.h = i14;
                U1(vVar, cVar11, a0Var, false);
                i = this.f1475t.f1480b;
            }
        }
        if (J() > 0) {
            if (this.x ^ this.y) {
                int iG3 = g2(i, vVar, a0Var, true);
                i3 = i2 + iG3;
                i4 = i + iG3;
                iG2 = h2(i3, vVar, a0Var, false);
            } else {
                int iH2 = h2(i2, vVar, a0Var, true);
                i3 = i2 + iH2;
                i4 = i + iH2;
                iG2 = g2(i4, vVar, a0Var, false);
            }
            i2 = i3 + iG2;
            i = i4 + iG2;
        }
        p2(vVar, a0Var, i2, i);
        if (a0Var.e()) {
            this.E.e();
        } else {
            this.f1476u.s();
        }
        this.v = this.y;
    }

    View X1(boolean z, boolean z2) {
        return this.x ? c2(J() - 1, -1, z, z2) : c2(0, J(), z, z2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void Y0(RecyclerView.a0 a0Var) {
        super.Y0(a0Var);
        this.D = null;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.E.e();
    }

    public int Y1() {
        View viewC2 = c2(0, J(), false, true);
        if (viewC2 == null) {
            return -1;
        }
        return h0(viewC2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.z.b
    public PointF a(int i) {
        if (J() == 0) {
            return null;
        }
        int i2 = (i < h0(I(0))) != this.x ? -1 : 1;
        return this.s == 0 ? new PointF(i2, 0.0f) : new PointF(0.0f, i2);
    }

    public int a2() {
        View viewC2 = c2(J() - 1, -1, false, true);
        if (viewC2 == null) {
            return -1;
        }
        return h0(viewC2);
    }

    View b2(int i, int i2) {
        byte b2;
        int i3;
        int i4;
        T1();
        if (i2 > i) {
            b2 = 1;
        } else {
            b2 = i2 < i ? (byte) -1 : (byte) 0;
        }
        if (b2 == 0) {
            return I(i);
        }
        if (this.f1476u.g(I(i)) < this.f1476u.m()) {
            i3 = 16644;
            i4 = 16388;
        } else {
            i3 = 4161;
            i4 = 4097;
        }
        return this.s == 0 ? this.f1495e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void c1(Parcelable parcelable) {
        if (parcelable instanceof d) {
            d dVar = (d) parcelable;
            this.D = dVar;
            if (this.A != -1) {
                dVar.b();
            }
            t1();
        }
    }

    View c2(int i, int i2, boolean z, boolean z2) {
        T1();
        int i3 = z ? 24579 : 320;
        int i4 = z2 ? 320 : 0;
        return this.s == 0 ? this.f1495e.a(i, i2, i3, i4) : this.f.a(i, i2, i3, i4);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public Parcelable d1() {
        if (this.D != null) {
            return new d(this.D);
        }
        d dVar = new d();
        if (J() > 0) {
            T1();
            boolean z = this.v ^ this.x;
            dVar.c = z;
            if (z) {
                View viewI2 = i2();
                dVar.f1482b = this.f1476u.i() - this.f1476u.d(viewI2);
                dVar.a = h0(viewI2);
            } else {
                View viewJ2 = j2();
                dVar.a = h0(viewJ2);
                dVar.f1482b = this.f1476u.g(viewJ2) - this.f1476u.m();
            }
        } else {
            dVar.b();
        }
        return dVar;
    }

    /* JADX WARN: Code duplicated, block: B:33:0x0073  */
    /* JADX WARN: Code duplicated, block: B:35:0x0077  */
    View f2(RecyclerView.v vVar, RecyclerView.a0 a0Var, boolean z, boolean z2) {
        int iJ;
        int i;
        T1();
        int iJ2 = J();
        int i2 = -1;
        if (z2) {
            iJ = J() - 1;
            i = -1;
        } else {
            i2 = iJ2;
            iJ = 0;
            i = 1;
        }
        int iB = a0Var.b();
        int iM = this.f1476u.m();
        int i3 = this.f1476u.i();
        View view = null;
        View view2 = null;
        View view3 = null;
        while (iJ != i2) {
            View viewI = I(iJ);
            int iH0 = h0(viewI);
            int iG = this.f1476u.g(viewI);
            int iD = this.f1476u.d(viewI);
            if (iH0 >= 0 && iH0 < iB) {
                if (!((RecyclerView.p) viewI.getLayoutParams()).c()) {
                    boolean z3 = iD <= iM && iG < iM;
                    boolean z4 = iG >= i3 && iD > i3;
                    if (!z3 && !z4) {
                        return viewI;
                    }
                    if (z) {
                        if (z4) {
                            view2 = viewI;
                        } else if (view == null) {
                            view = viewI;
                        }
                    } else if (z3) {
                        view2 = viewI;
                    } else if (view == null) {
                        view = viewI;
                    }
                } else if (view3 == null) {
                    view3 = viewI;
                }
            }
            iJ += i;
        }
        if (view != null) {
            return view;
        }
        return view2 != null ? view2 : view3;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void g(String str) {
        if (this.D == null) {
            super.g(str);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean k() {
        return this.s == 0;
    }

    @Deprecated
    protected int k2(RecyclerView.a0 a0Var) {
        if (a0Var.d()) {
            return this.f1476u.n();
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean l() {
        return this.s == 1;
    }

    public int l2() {
        return this.s;
    }

    protected boolean m2() {
        return Z() == 1;
    }

    public boolean n2() {
        return this.z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void o(int i, int i2, RecyclerView.a0 a0Var, RecyclerView.o.c cVar) {
        if (this.s != 0) {
            i = i2;
        }
        if (J() == 0 || i == 0) {
            return;
        }
        T1();
        E2(i > 0 ? 1 : -1, Math.abs(i), true, a0Var);
        N1(a0Var, this.f1475t, cVar);
    }

    void o2(RecyclerView.v vVar, RecyclerView.a0 a0Var, c cVar, b bVar) {
        int i;
        int i2;
        int i3;
        int iE0;
        int iF;
        View viewD = cVar.d(vVar);
        if (viewD == null) {
            bVar.f1479b = true;
            return;
        }
        RecyclerView.p pVar = (RecyclerView.p) viewD.getLayoutParams();
        if (cVar.l == null) {
            if (this.x == (cVar.f == -1)) {
                d(viewD);
            } else {
                e(viewD, 0);
            }
        } else {
            if (this.x == (cVar.f == -1)) {
                b(viewD);
            } else {
                c(viewD, 0);
            }
        }
        A0(viewD, 0, 0);
        bVar.a = this.f1476u.e(viewD);
        if (this.s == 1) {
            if (m2()) {
                iF = o0() - f0();
                iE0 = iF - this.f1476u.f(viewD);
            } else {
                iE0 = e0();
                iF = this.f1476u.f(viewD) + iE0;
            }
            if (cVar.f == -1) {
                int i4 = cVar.f1480b;
                i3 = i4;
                i2 = iF;
                i = i4 - bVar.a;
            } else {
                int i5 = cVar.f1480b;
                i = i5;
                i2 = iF;
                i3 = bVar.a + i5;
            }
        } else {
            int iG0 = g0();
            int iF2 = this.f1476u.f(viewD) + iG0;
            if (cVar.f == -1) {
                int i6 = cVar.f1480b;
                i2 = i6;
                i = iG0;
                i3 = iF2;
                iE0 = i6 - bVar.a;
            } else {
                int i7 = cVar.f1480b;
                i = iG0;
                i2 = bVar.a + i7;
                i3 = iF2;
                iE0 = i7;
            }
        }
        z0(viewD, iE0, i, i2, i3);
        if (pVar.c() || pVar.b()) {
            bVar.c = true;
        }
        bVar.d = viewD.hasFocusable();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void p(int i, RecyclerView.o.c cVar) {
        boolean z;
        int i2;
        d dVar = this.D;
        if (dVar == null || !dVar.a()) {
            w2();
            z = this.x;
            i2 = this.A;
            if (i2 == -1) {
                i2 = z ? i - 1 : 0;
            }
        } else {
            d dVar2 = this.D;
            z = dVar2.c;
            i2 = dVar2.a;
        }
        int i3 = z ? -1 : 1;
        for (int i4 = 0; i4 < this.G && i2 >= 0 && i2 < i; i4++) {
            cVar.a(i2, 0);
            i2 += i3;
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int q(RecyclerView.a0 a0Var) {
        return O1(a0Var);
    }

    void q2(RecyclerView.v vVar, RecyclerView.a0 a0Var, a aVar, int i) {
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int r(RecyclerView.a0 a0Var) {
        return P1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int s(RecyclerView.a0 a0Var) {
        return Q1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public boolean s0() {
        return true;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int t(RecyclerView.a0 a0Var) {
        return O1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int u(RecyclerView.a0 a0Var) {
        return P1(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int v(RecyclerView.a0 a0Var) {
        return Q1(a0Var);
    }

    boolean v2() {
        return this.f1476u.k() == 0 && this.f1476u.h() == 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int w1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 1) {
            return 0;
        }
        return x2(i, vVar, a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public void x1(int i) {
        this.A = i;
        this.B = RecyclerView.UNDEFINED_DURATION;
        d dVar = this.D;
        if (dVar != null) {
            dVar.b();
        }
        t1();
    }

    int x2(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (J() == 0 || i == 0) {
            return 0;
        }
        T1();
        this.f1475t.a = true;
        int i2 = i > 0 ? 1 : -1;
        int iAbs = Math.abs(i);
        E2(i2, iAbs, true, a0Var);
        c cVar = this.f1475t;
        int iU1 = cVar.g + U1(vVar, cVar, a0Var, false);
        if (iU1 < 0) {
            return 0;
        }
        if (iAbs > iU1) {
            i = i2 * iU1;
        }
        this.f1476u.r(-i);
        this.f1475t.k = i;
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.o
    public int y1(int i, RecyclerView.v vVar, RecyclerView.a0 a0Var) {
        if (this.s == 0) {
            return 0;
        }
        return x2(i, vVar, a0Var);
    }

    public void y2(int i) {
        if (i != 0 && i != 1) {
            throw new IllegalArgumentException("invalid orientation:" + i);
        }
        g(null);
        if (i != this.s || this.f1476u == null) {
            j jVarB = j.b(this, i);
            this.f1476u = jVarB;
            this.E.a = jVarB;
            this.s = i;
            t1();
        }
    }

    public void z2(boolean z) {
        g(null);
        if (z == this.w) {
            return;
        }
        this.w = z;
        t1();
    }

    public LinearLayoutManager(Context context, int i, boolean z) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        y2(i);
        z2(z);
    }

    public LinearLayoutManager(Context context, AttributeSet attributeSet, int i, int i2) {
        this.s = 1;
        this.w = false;
        this.x = false;
        this.y = false;
        this.z = true;
        this.A = -1;
        this.B = RecyclerView.UNDEFINED_DURATION;
        this.D = null;
        this.E = new a();
        this.F = new b();
        this.G = 2;
        this.H = new int[2];
        RecyclerView.o.d dVarI0 = RecyclerView.o.i0(context, attributeSet, i, i2);
        y2(dVarI0.a);
        z2(dVarI0.c);
        A2(dVarI0.d);
    }
}
