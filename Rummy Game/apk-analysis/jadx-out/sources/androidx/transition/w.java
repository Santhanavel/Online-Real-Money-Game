package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.animation.TimeInterpolator;
import android.graphics.Path;
import android.graphics.Rect;
import android.util.SparseArray;
import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: Transition.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class w implements Cloneable {
    private static final int[] V = {2, 1, 3, 4};
    private static final p W = new a();
    private static ThreadLocal<u.b.a<Animator, d>> X = new ThreadLocal<>();
    z C;
    private e S;
    private u.b.a<String, String> T;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private ArrayList<c0> f1690t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private ArrayList<c0> f1691u;
    private String a = getClass().getName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f1688b = -1;
    long c = -1;
    private TimeInterpolator d = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    ArrayList<Integer> f1689e = new ArrayList<>();
    ArrayList<View> f = new ArrayList<>();
    private ArrayList<String> g = null;
    private ArrayList<Class<?>> h = null;
    private ArrayList<Integer> i = null;
    private ArrayList<View> j = null;
    private ArrayList<Class<?>> k = null;
    private ArrayList<String> l = null;
    private ArrayList<Integer> m = null;
    private ArrayList<View> n = null;
    private ArrayList<Class<?>> o = null;
    private d0 p = new d0();
    private d0 q = new d0();
    a0 r = null;
    private int[] s = V;
    boolean v = false;
    ArrayList<Animator> w = new ArrayList<>();
    private int x = 0;
    private boolean y = false;
    private boolean z = false;
    private ArrayList<f> A = null;
    private ArrayList<Animator> B = new ArrayList<>();
    private p U = W;

    /* JADX INFO: compiled from: Transition.java */
    static class a extends p {
        a() {
        }

        @Override // androidx.transition.p
        public Path a(float f, float f3, float f4, float f5) {
            Path path = new Path();
            path.moveTo(f, f3);
            path.lineTo(f4, f5);
            return path;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class b extends AnimatorListenerAdapter {
        final /* synthetic */ u.b.a a;

        b(u.b.a aVar) {
            this.a = aVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.remove(animator);
            w.this.w.remove(animator);
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationStart(Animator animator) {
            w.this.w.add(animator);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    class c extends AnimatorListenerAdapter {
        c() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            w.this.o();
            animator.removeListener(this);
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    private static class d {
        View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        String f1693b;
        c0 c;
        y0 d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        w f1694e;

        d(View view, String str, w wVar, y0 y0Var, c0 c0Var) {
            this.a = view;
            this.f1693b = str;
            this.c = c0Var;
            this.d = y0Var;
            this.f1694e = wVar;
        }
    }

    /* JADX INFO: compiled from: Transition.java */
    public static abstract class e {
        public abstract Rect a(w wVar);
    }

    /* JADX INFO: compiled from: Transition.java */
    public interface f {
        void a(w wVar);

        void b(w wVar);

        void c(w wVar);

        void d(w wVar);

        void e(w wVar);
    }

    private static boolean M(c0 c0Var, c0 c0Var2, String str) {
        Object obj = c0Var.a.get(str);
        Object obj2 = c0Var2.a.get(str);
        if (obj == null && obj2 == null) {
            return false;
        }
        if (obj == null || obj2 == null) {
            return true;
        }
        return true ^ obj.equals(obj2);
    }

    private void N(u.b.a<View, c0> aVar, u.b.a<View, c0> aVar2, SparseArray<View> sparseArray, SparseArray<View> sparseArray2) {
        View view;
        int size = sparseArray.size();
        for (int i = 0; i < size; i++) {
            View viewValueAt = sparseArray.valueAt(i);
            if (viewValueAt != null && K(viewValueAt) && (view = sparseArray2.get(sparseArray.keyAt(i))) != null && K(view)) {
                c0 c0Var = aVar.get(viewValueAt);
                c0 c0Var2 = aVar2.get(view);
                if (c0Var != null && c0Var2 != null) {
                    this.f1690t.add(c0Var);
                    this.f1691u.add(c0Var2);
                    aVar.remove(viewValueAt);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void O(u.b.a<View, c0> aVar, u.b.a<View, c0> aVar2) {
        c0 c0VarRemove;
        for (int size = aVar.size() - 1; size >= 0; size--) {
            View viewI = aVar.i(size);
            if (viewI != null && K(viewI) && (c0VarRemove = aVar2.remove(viewI)) != null && K(c0VarRemove.f1642b)) {
                this.f1690t.add(aVar.k(size));
                this.f1691u.add(c0VarRemove);
            }
        }
    }

    private void P(u.b.a<View, c0> aVar, u.b.a<View, c0> aVar2, u.b.d<View> dVar, u.b.d<View> dVar2) {
        View viewF;
        int iM = dVar.m();
        for (int i = 0; i < iM; i++) {
            View viewN = dVar.n(i);
            if (viewN != null && K(viewN) && (viewF = dVar2.f(dVar.i(i))) != null && K(viewF)) {
                c0 c0Var = aVar.get(viewN);
                c0 c0Var2 = aVar2.get(viewF);
                if (c0Var != null && c0Var2 != null) {
                    this.f1690t.add(c0Var);
                    this.f1691u.add(c0Var2);
                    aVar.remove(viewN);
                    aVar2.remove(viewF);
                }
            }
        }
    }

    private void Q(u.b.a<View, c0> aVar, u.b.a<View, c0> aVar2, u.b.a<String, View> aVar3, u.b.a<String, View> aVar4) {
        View view;
        int size = aVar3.size();
        for (int i = 0; i < size; i++) {
            View viewM = aVar3.m(i);
            if (viewM != null && K(viewM) && (view = aVar4.get(aVar3.i(i))) != null && K(view)) {
                c0 c0Var = aVar.get(viewM);
                c0 c0Var2 = aVar2.get(view);
                if (c0Var != null && c0Var2 != null) {
                    this.f1690t.add(c0Var);
                    this.f1691u.add(c0Var2);
                    aVar.remove(viewM);
                    aVar2.remove(view);
                }
            }
        }
    }

    private void R(d0 d0Var, d0 d0Var2) {
        u.b.a<View, c0> aVar = new u.b.a<>(d0Var.a);
        u.b.a<View, c0> aVar2 = new u.b.a<>(d0Var2.a);
        int i = 0;
        while (true) {
            int[] iArr = this.s;
            if (i >= iArr.length) {
                c(aVar, aVar2);
                return;
            }
            int i2 = iArr[i];
            if (i2 == 1) {
                O(aVar, aVar2);
            } else if (i2 == 2) {
                Q(aVar, aVar2, d0Var.d, d0Var2.d);
            } else if (i2 == 3) {
                N(aVar, aVar2, d0Var.f1651b, d0Var2.f1651b);
            } else if (i2 == 4) {
                P(aVar, aVar2, d0Var.c, d0Var2.c);
            }
            i++;
        }
    }

    private void Y(Animator animator, u.b.a<Animator, d> aVar) {
        if (animator != null) {
            animator.addListener(new b(aVar));
            e(animator);
        }
    }

    private void c(u.b.a<View, c0> aVar, u.b.a<View, c0> aVar2) {
        for (int i = 0; i < aVar.size(); i++) {
            c0 c0VarM = aVar.m(i);
            if (K(c0VarM.f1642b)) {
                this.f1690t.add(c0VarM);
                this.f1691u.add(null);
            }
        }
        for (int i2 = 0; i2 < aVar2.size(); i2++) {
            c0 c0VarM2 = aVar2.m(i2);
            if (K(c0VarM2.f1642b)) {
                this.f1691u.add(c0VarM2);
                this.f1690t.add(null);
            }
        }
    }

    private static void d(d0 d0Var, View view, c0 c0Var) {
        d0Var.a.put(view, c0Var);
        int id = view.getId();
        if (id >= 0) {
            if (d0Var.f1651b.indexOfKey(id) >= 0) {
                d0Var.f1651b.put(id, null);
            } else {
                d0Var.f1651b.put(id, view);
            }
        }
        String strK = androidx.core.view.w.K(view);
        if (strK != null) {
            if (d0Var.d.containsKey(strK)) {
                d0Var.d.put(strK, null);
            } else {
                d0Var.d.put(strK, view);
            }
        }
        if (view.getParent() instanceof ListView) {
            ListView listView = (ListView) view.getParent();
            if (listView.getAdapter().hasStableIds()) {
                long itemIdAtPosition = listView.getItemIdAtPosition(listView.getPositionForView(view));
                if (d0Var.c.h(itemIdAtPosition) < 0) {
                    androidx.core.view.w.x0(view, true);
                    d0Var.c.j(itemIdAtPosition, view);
                    return;
                }
                View viewF = d0Var.c.f(itemIdAtPosition);
                if (viewF != null) {
                    androidx.core.view.w.x0(viewF, false);
                    d0Var.c.j(itemIdAtPosition, null);
                }
            }
        }
    }

    private void g(View view, boolean z) {
        if (view == null) {
            return;
        }
        int id = view.getId();
        ArrayList<Integer> arrayList = this.i;
        if (arrayList == null || !arrayList.contains(Integer.valueOf(id))) {
            ArrayList<View> arrayList2 = this.j;
            if (arrayList2 == null || !arrayList2.contains(view)) {
                ArrayList<Class<?>> arrayList3 = this.k;
                if (arrayList3 != null) {
                    int size = arrayList3.size();
                    for (int i = 0; i < size; i++) {
                        if (this.k.get(i).isInstance(view)) {
                            return;
                        }
                    }
                }
                if (view.getParent() instanceof ViewGroup) {
                    c0 c0Var = new c0(view);
                    if (z) {
                        i(c0Var);
                    } else {
                        f(c0Var);
                    }
                    c0Var.c.add(this);
                    h(c0Var);
                    if (z) {
                        d(this.p, view, c0Var);
                    } else {
                        d(this.q, view, c0Var);
                    }
                }
                if (view instanceof ViewGroup) {
                    ArrayList<Integer> arrayList4 = this.m;
                    if (arrayList4 == null || !arrayList4.contains(Integer.valueOf(id))) {
                        ArrayList<View> arrayList5 = this.n;
                        if (arrayList5 == null || !arrayList5.contains(view)) {
                            ArrayList<Class<?>> arrayList6 = this.o;
                            if (arrayList6 != null) {
                                int size2 = arrayList6.size();
                                for (int i2 = 0; i2 < size2; i2++) {
                                    if (this.o.get(i2).isInstance(view)) {
                                        return;
                                    }
                                }
                            }
                            ViewGroup viewGroup = (ViewGroup) view;
                            for (int i3 = 0; i3 < viewGroup.getChildCount(); i3++) {
                                g(viewGroup.getChildAt(i3), z);
                            }
                        }
                    }
                }
            }
        }
    }

    private static u.b.a<Animator, d> y() {
        u.b.a<Animator, d> aVar = X.get();
        if (aVar != null) {
            return aVar;
        }
        u.b.a<Animator, d> aVar2 = new u.b.a<>();
        X.set(aVar2);
        return aVar2;
    }

    public List<Integer> A() {
        return this.f1689e;
    }

    public List<String> B() {
        return this.g;
    }

    public List<Class<?>> C() {
        return this.h;
    }

    public List<View> D() {
        return this.f;
    }

    public String[] E() {
        return null;
    }

    public c0 I(View view, boolean z) {
        a0 a0Var = this.r;
        if (a0Var != null) {
            return a0Var.I(view, z);
        }
        return (z ? this.p : this.q).a.get(view);
    }

    public boolean J(c0 c0Var, c0 c0Var2) {
        if (c0Var == null || c0Var2 == null) {
            return false;
        }
        String[] strArrE = E();
        if (strArrE == null) {
            Iterator<String> it = c0Var.a.keySet().iterator();
            while (it.hasNext()) {
                if (M(c0Var, c0Var2, it.next())) {
                }
            }
            return false;
        }
        for (String str : strArrE) {
            if (!M(c0Var, c0Var2, str)) {
            }
        }
        return false;
        return true;
    }

    boolean K(View view) {
        ArrayList<Class<?>> arrayList;
        ArrayList<String> arrayList2;
        int id = view.getId();
        ArrayList<Integer> arrayList3 = this.i;
        if (arrayList3 != null && arrayList3.contains(Integer.valueOf(id))) {
            return false;
        }
        ArrayList<View> arrayList4 = this.j;
        if (arrayList4 != null && arrayList4.contains(view)) {
            return false;
        }
        ArrayList<Class<?>> arrayList5 = this.k;
        if (arrayList5 != null) {
            int size = arrayList5.size();
            for (int i = 0; i < size; i++) {
                if (this.k.get(i).isInstance(view)) {
                    return false;
                }
            }
        }
        if (this.l != null && androidx.core.view.w.K(view) != null && this.l.contains(androidx.core.view.w.K(view))) {
            return false;
        }
        if ((this.f1689e.size() == 0 && this.f.size() == 0 && (((arrayList = this.h) == null || arrayList.isEmpty()) && ((arrayList2 = this.g) == null || arrayList2.isEmpty()))) || this.f1689e.contains(Integer.valueOf(id)) || this.f.contains(view)) {
            return true;
        }
        ArrayList<String> arrayList6 = this.g;
        if (arrayList6 != null && arrayList6.contains(androidx.core.view.w.K(view))) {
            return true;
        }
        if (this.h != null) {
            for (int i2 = 0; i2 < this.h.size(); i2++) {
                if (this.h.get(i2).isInstance(view)) {
                    return true;
                }
            }
        }
        return false;
    }

    public void S(View view) {
        if (this.z) {
            return;
        }
        u.b.a<Animator, d> aVarY = y();
        int size = aVarY.size();
        y0 y0VarD = n0.d(view);
        for (int i = size - 1; i >= 0; i--) {
            d dVarM = aVarY.m(i);
            if (dVarM.a != null && y0VarD.equals(dVarM.d)) {
                androidx.transition.a.b(aVarY.i(i));
            }
        }
        ArrayList<f> arrayList = this.A;
        if (arrayList != null && arrayList.size() > 0) {
            ArrayList arrayList2 = (ArrayList) this.A.clone();
            int size2 = arrayList2.size();
            for (int i2 = 0; i2 < size2; i2++) {
                ((f) arrayList2.get(i2)).b(this);
            }
        }
        this.y = true;
    }

    void U(ViewGroup viewGroup) {
        d dVar;
        this.f1690t = new ArrayList<>();
        this.f1691u = new ArrayList<>();
        R(this.p, this.q);
        u.b.a<Animator, d> aVarY = y();
        int size = aVarY.size();
        y0 y0VarD = n0.d(viewGroup);
        for (int i = size - 1; i >= 0; i--) {
            Animator animatorI = aVarY.i(i);
            if (animatorI != null && (dVar = aVarY.get(animatorI)) != null && dVar.a != null && y0VarD.equals(dVar.d)) {
                c0 c0Var = dVar.c;
                View view = dVar.a;
                c0 c0VarI = I(view, true);
                c0 c0VarT = t(view, true);
                if (c0VarI == null && c0VarT == null) {
                    c0VarT = this.q.a.get(view);
                }
                if (!(c0VarI == null && c0VarT == null) && dVar.f1694e.J(c0Var, c0VarT)) {
                    if (animatorI.isRunning() || animatorI.isStarted()) {
                        animatorI.cancel();
                    } else {
                        aVarY.remove(animatorI);
                    }
                }
            }
        }
        n(viewGroup, this.p, this.q, this.f1690t, this.f1691u);
        Z();
    }

    public w V(f fVar) {
        ArrayList<f> arrayList = this.A;
        if (arrayList == null) {
            return this;
        }
        arrayList.remove(fVar);
        if (this.A.size() == 0) {
            this.A = null;
        }
        return this;
    }

    public w W(View view) {
        this.f.remove(view);
        return this;
    }

    public void X(View view) {
        if (this.y) {
            if (!this.z) {
                u.b.a<Animator, d> aVarY = y();
                int size = aVarY.size();
                y0 y0VarD = n0.d(view);
                for (int i = size - 1; i >= 0; i--) {
                    d dVarM = aVarY.m(i);
                    if (dVarM.a != null && y0VarD.equals(dVarM.d)) {
                        androidx.transition.a.c(aVarY.i(i));
                    }
                }
                ArrayList<f> arrayList = this.A;
                if (arrayList != null && arrayList.size() > 0) {
                    ArrayList arrayList2 = (ArrayList) this.A.clone();
                    int size2 = arrayList2.size();
                    for (int i2 = 0; i2 < size2; i2++) {
                        ((f) arrayList2.get(i2)).e(this);
                    }
                }
            }
            this.y = false;
        }
    }

    protected void Z() {
        h0();
        u.b.a<Animator, d> aVarY = y();
        for (Animator animator : this.B) {
            if (aVarY.containsKey(animator)) {
                h0();
                Y(animator, aVarY);
            }
        }
        this.B.clear();
        o();
    }

    public w a(f fVar) {
        if (this.A == null) {
            this.A = new ArrayList<>();
        }
        this.A.add(fVar);
        return this;
    }

    public w b(View view) {
        this.f.add(view);
        return this;
    }

    public w b0(long j) {
        this.c = j;
        return this;
    }

    public void c0(e eVar) {
        this.S = eVar;
    }

    protected void cancel() {
        for (int size = this.w.size() - 1; size >= 0; size--) {
            this.w.get(size).cancel();
        }
        ArrayList<f> arrayList = this.A;
        if (arrayList == null || arrayList.size() <= 0) {
            return;
        }
        ArrayList arrayList2 = (ArrayList) this.A.clone();
        int size2 = arrayList2.size();
        for (int i = 0; i < size2; i++) {
            ((f) arrayList2.get(i)).d(this);
        }
    }

    public w d0(TimeInterpolator timeInterpolator) {
        this.d = timeInterpolator;
        return this;
    }

    protected void e(Animator animator) {
        if (animator == null) {
            o();
            return;
        }
        if (p() >= 0) {
            animator.setDuration(p());
        }
        if (z() >= 0) {
            animator.setStartDelay(z() + animator.getStartDelay());
        }
        if (s() != null) {
            animator.setInterpolator(s());
        }
        animator.addListener(new c());
        animator.start();
    }

    public void e0(p pVar) {
        if (pVar == null) {
            this.U = W;
        } else {
            this.U = pVar;
        }
    }

    public abstract void f(c0 c0Var);

    public void f0(z zVar) {
        this.C = zVar;
    }

    public w g0(long j) {
        this.f1688b = j;
        return this;
    }

    void h(c0 c0Var) {
        String[] strArrB;
        if (this.C == null || c0Var.a.isEmpty() || (strArrB = this.C.b()) == null) {
            return;
        }
        boolean z = false;
        int i = 0;
        while (true) {
            if (i >= strArrB.length) {
                z = true;
                break;
            } else if (!c0Var.a.containsKey(strArrB[i])) {
                break;
            } else {
                i++;
            }
        }
        if (z) {
            return;
        }
        this.C.a(c0Var);
    }

    protected void h0() {
        if (this.x == 0) {
            ArrayList<f> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i = 0; i < size; i++) {
                    ((f) arrayList2.get(i)).a(this);
                }
            }
            this.z = false;
        }
        this.x++;
    }

    public abstract void i(c0 c0Var);

    void j(ViewGroup viewGroup, boolean z) {
        ArrayList<String> arrayList;
        ArrayList<Class<?>> arrayList2;
        u.b.a<String, String> aVar;
        k(z);
        if ((this.f1689e.size() > 0 || this.f.size() > 0) && (((arrayList = this.g) == null || arrayList.isEmpty()) && ((arrayList2 = this.h) == null || arrayList2.isEmpty()))) {
            for (int i = 0; i < this.f1689e.size(); i++) {
                View viewFindViewById = viewGroup.findViewById(this.f1689e.get(i).intValue());
                if (viewFindViewById != null) {
                    c0 c0Var = new c0(viewFindViewById);
                    if (z) {
                        i(c0Var);
                    } else {
                        f(c0Var);
                    }
                    c0Var.c.add(this);
                    h(c0Var);
                    if (z) {
                        d(this.p, viewFindViewById, c0Var);
                    } else {
                        d(this.q, viewFindViewById, c0Var);
                    }
                }
            }
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                View view = this.f.get(i2);
                c0 c0Var2 = new c0(view);
                if (z) {
                    i(c0Var2);
                } else {
                    f(c0Var2);
                }
                c0Var2.c.add(this);
                h(c0Var2);
                if (z) {
                    d(this.p, view, c0Var2);
                } else {
                    d(this.q, view, c0Var2);
                }
            }
        } else {
            g(viewGroup, z);
        }
        if (z || (aVar = this.T) == null) {
            return;
        }
        int size = aVar.size();
        ArrayList arrayList3 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            arrayList3.add(this.p.d.remove(this.T.i(i3)));
        }
        for (int i4 = 0; i4 < size; i4++) {
            View view2 = (View) arrayList3.get(i4);
            if (view2 != null) {
                this.p.d.put(this.T.m(i4), view2);
            }
        }
    }

    void k(boolean z) {
        if (z) {
            this.p.a.clear();
            this.p.f1651b.clear();
            this.p.c.b();
        } else {
            this.q.a.clear();
            this.q.f1651b.clear();
            this.q.c.b();
        }
    }

    String k0(String str) {
        String str2 = str + getClass().getSimpleName() + "@" + Integer.toHexString(hashCode()) + ": ";
        if (this.c != -1) {
            str2 = str2 + "dur(" + this.c + ") ";
        }
        if (this.f1688b != -1) {
            str2 = str2 + "dly(" + this.f1688b + ") ";
        }
        if (this.d != null) {
            str2 = str2 + "interp(" + this.d + ") ";
        }
        if (this.f1689e.size() <= 0 && this.f.size() <= 0) {
            return str2;
        }
        String str3 = str2 + "tgts(";
        if (this.f1689e.size() > 0) {
            for (int i = 0; i < this.f1689e.size(); i++) {
                if (i > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f1689e.get(i);
            }
        }
        if (this.f.size() > 0) {
            for (int i2 = 0; i2 < this.f.size(); i2++) {
                if (i2 > 0) {
                    str3 = str3 + ", ";
                }
                str3 = str3 + this.f.get(i2);
            }
        }
        return str3 + ")";
    }

    @Override // 
    /* JADX INFO: renamed from: l, reason: merged with bridge method [inline-methods] */
    public w clone() {
        try {
            w wVar = (w) super.clone();
            wVar.B = new ArrayList<>();
            wVar.p = new d0();
            wVar.q = new d0();
            wVar.f1690t = null;
            wVar.f1691u = null;
            return wVar;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public Animator m(ViewGroup viewGroup, c0 c0Var, c0 c0Var2) {
        return null;
    }

    /* JADX WARN: Code duplicated, block: B:15:0x0043  */
    protected void n(ViewGroup viewGroup, d0 d0Var, d0 d0Var2, ArrayList<c0> arrayList, ArrayList<c0> arrayList2) {
        Animator animatorM;
        int i;
        int i2;
        View view;
        Animator animator;
        c0 c0Var;
        Animator animator2;
        c0 c0Var2;
        u.b.a<Animator, d> aVarY = y();
        SparseIntArray sparseIntArray = new SparseIntArray();
        int size = arrayList.size();
        long jMin = Long.MAX_VALUE;
        int i3 = 0;
        while (i3 < size) {
            c0 c0Var3 = arrayList.get(i3);
            c0 c0Var4 = arrayList2.get(i3);
            if (c0Var3 != null && !c0Var3.c.contains(this)) {
                c0Var3 = null;
            }
            if (c0Var4 != null && !c0Var4.c.contains(this)) {
                c0Var4 = null;
            }
            if (c0Var3 == null && c0Var4 == null) {
                i = size;
                i2 = i3;
            } else if (!(c0Var3 == null || c0Var4 == null || J(c0Var3, c0Var4)) || (animatorM = m(viewGroup, c0Var3, c0Var4)) == null) {
                i = size;
                i2 = i3;
            } else {
                if (c0Var4 != null) {
                    view = c0Var4.f1642b;
                    String[] strArrE = E();
                    if (strArrE != null && strArrE.length > 0) {
                        c0Var2 = new c0(view);
                        i = size;
                        c0 c0Var5 = d0Var2.a.get(view);
                        if (c0Var5 != null) {
                            int i4 = 0;
                            while (i4 < strArrE.length) {
                                c0Var2.a.put(strArrE[i4], c0Var5.a.get(strArrE[i4]));
                                i4++;
                                i3 = i3;
                                c0Var5 = c0Var5;
                            }
                        }
                        i2 = i3;
                        int size2 = aVarY.size();
                        int i5 = 0;
                        while (true) {
                            if (i5 >= size2) {
                                animator2 = animatorM;
                                break;
                            }
                            d dVar = aVarY.get(aVarY.i(i5));
                            if (dVar.c != null && dVar.a == view && dVar.f1693b.equals(u()) && dVar.c.equals(c0Var2)) {
                                animator2 = null;
                                break;
                            }
                            i5++;
                        }
                    } else {
                        i = size;
                        i2 = i3;
                        animator2 = animatorM;
                        c0Var2 = null;
                    }
                    animator = animator2;
                    c0Var = c0Var2;
                } else {
                    i = size;
                    i2 = i3;
                    view = c0Var3.f1642b;
                    animator = animatorM;
                    c0Var = null;
                }
                if (animator != null) {
                    z zVar = this.C;
                    if (zVar != null) {
                        long jC = zVar.c(viewGroup, this, c0Var3, c0Var4);
                        sparseIntArray.put(this.B.size(), (int) jC);
                        jMin = Math.min(jC, jMin);
                    }
                    aVarY.put(animator, new d(view, u(), this, n0.d(viewGroup), c0Var));
                    this.B.add(animator);
                    jMin = jMin;
                }
            }
            i3 = i2 + 1;
            size = i;
        }
        if (sparseIntArray.size() != 0) {
            for (int i6 = 0; i6 < sparseIntArray.size(); i6++) {
                Animator animator3 = this.B.get(sparseIntArray.keyAt(i6));
                animator3.setStartDelay((((long) sparseIntArray.valueAt(i6)) - jMin) + animator3.getStartDelay());
            }
        }
    }

    protected void o() {
        int i = this.x - 1;
        this.x = i;
        if (i == 0) {
            ArrayList<f> arrayList = this.A;
            if (arrayList != null && arrayList.size() > 0) {
                ArrayList arrayList2 = (ArrayList) this.A.clone();
                int size = arrayList2.size();
                for (int i2 = 0; i2 < size; i2++) {
                    ((f) arrayList2.get(i2)).c(this);
                }
            }
            for (int i3 = 0; i3 < this.p.c.m(); i3++) {
                View viewN = this.p.c.n(i3);
                if (viewN != null) {
                    androidx.core.view.w.x0(viewN, false);
                }
            }
            for (int i4 = 0; i4 < this.q.c.m(); i4++) {
                View viewN2 = this.q.c.n(i4);
                if (viewN2 != null) {
                    androidx.core.view.w.x0(viewN2, false);
                }
            }
            this.z = true;
        }
    }

    public long p() {
        return this.c;
    }

    public Rect q() {
        e eVar = this.S;
        if (eVar == null) {
            return null;
        }
        return eVar.a(this);
    }

    public e r() {
        return this.S;
    }

    public TimeInterpolator s() {
        return this.d;
    }

    c0 t(View view, boolean z) {
        a0 a0Var = this.r;
        if (a0Var != null) {
            return a0Var.t(view, z);
        }
        ArrayList<c0> arrayList = z ? this.f1690t : this.f1691u;
        if (arrayList == null) {
            return null;
        }
        int size = arrayList.size();
        int i = -1;
        for (int i2 = 0; i2 < size; i2++) {
            c0 c0Var = arrayList.get(i2);
            if (c0Var == null) {
                return null;
            }
            if (c0Var.f1642b == view) {
                i = i2;
                break;
            }
        }
        if (i >= 0) {
            return (z ? this.f1691u : this.f1690t).get(i);
        }
        return null;
    }

    public String toString() {
        return k0("");
    }

    public String u() {
        return this.a;
    }

    public p v() {
        return this.U;
    }

    public z x() {
        return this.C;
    }

    public long z() {
        return this.f1688b;
    }
}
