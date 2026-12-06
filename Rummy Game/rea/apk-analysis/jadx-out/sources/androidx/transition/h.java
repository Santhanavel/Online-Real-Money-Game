package androidx.transition;

import android.annotation.SuppressLint;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: FragmentTransitionSupport.java */
/* JADX INFO: loaded from: classes.dex */
@SuppressLint({"RestrictedApi"})
public class h extends androidx.fragment.app.z {

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class a extends w.e {
        final /* synthetic */ Rect a;

        a(h hVar, Rect rect) {
            this.a = rect;
        }

        @Override // androidx.transition.w.e
        public Rect a(w wVar) {
            return this.a;
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class b implements w.f {
        final /* synthetic */ View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f1663b;

        b(h hVar, View view, ArrayList arrayList) {
            this.a = view;
            this.f1663b = arrayList;
        }

        @Override // androidx.transition.w.f
        public void a(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void b(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            wVar.V(this);
            this.a.setVisibility(8);
            int size = this.f1663b.size();
            for (int i = 0; i < size; i++) {
                ((View) this.f1663b.get(i)).setVisibility(0);
            }
        }

        @Override // androidx.transition.w.f
        public void d(w wVar) {
        }

        @Override // androidx.transition.w.f
        public void e(w wVar) {
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class c extends x {
        final /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ArrayList f1664b;
        final /* synthetic */ Object c;
        final /* synthetic */ ArrayList d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ Object f1665e;
        final /* synthetic */ ArrayList f;

        c(Object obj, ArrayList arrayList, Object obj2, ArrayList arrayList2, Object obj3, ArrayList arrayList3) {
            this.a = obj;
            this.f1664b = arrayList;
            this.c = obj2;
            this.d = arrayList2;
            this.f1665e = obj3;
            this.f = arrayList3;
        }

        @Override // androidx.transition.x, androidx.transition.w.f
        public void a(w wVar) {
            Object obj = this.a;
            if (obj != null) {
                h.this.q(obj, this.f1664b, null);
            }
            Object obj2 = this.c;
            if (obj2 != null) {
                h.this.q(obj2, this.d, null);
            }
            Object obj3 = this.f1665e;
            if (obj3 != null) {
                h.this.q(obj3, this.f, null);
            }
        }

        @Override // androidx.transition.w.f
        public void c(w wVar) {
            wVar.V(this);
        }
    }

    /* JADX INFO: compiled from: FragmentTransitionSupport.java */
    class d extends w.e {
        final /* synthetic */ Rect a;

        d(h hVar, Rect rect) {
            this.a = rect;
        }

        @Override // androidx.transition.w.e
        public Rect a(w wVar) {
            Rect rect = this.a;
            if (rect == null || rect.isEmpty()) {
                return null;
            }
            return this.a;
        }
    }

    private static boolean C(w wVar) {
        return (androidx.fragment.app.z.l(wVar.A()) && androidx.fragment.app.z.l(wVar.B()) && androidx.fragment.app.z.l(wVar.C())) ? false : true;
    }

    @Override // androidx.fragment.app.z
    public void A(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        a0 a0Var = (a0) obj;
        if (a0Var != null) {
            a0Var.D().clear();
            a0Var.D().addAll(arrayList2);
            q(a0Var, arrayList, arrayList2);
        }
    }

    @Override // androidx.fragment.app.z
    public Object B(Object obj) {
        if (obj == null) {
            return null;
        }
        a0 a0Var = new a0();
        a0Var.o0((w) obj);
        return a0Var;
    }

    @Override // androidx.fragment.app.z
    public void a(Object obj, View view) {
        if (obj != null) {
            ((w) obj).b(view);
        }
    }

    @Override // androidx.fragment.app.z
    public void b(Object obj, ArrayList<View> arrayList) {
        w wVar = (w) obj;
        if (wVar == null) {
            return;
        }
        int i = 0;
        if (wVar instanceof a0) {
            a0 a0Var = (a0) wVar;
            int iR0 = a0Var.r0();
            while (i < iR0) {
                b(a0Var.q0(i), arrayList);
                i++;
            }
            return;
        }
        if (C(wVar) || !androidx.fragment.app.z.l(wVar.D())) {
            return;
        }
        int size = arrayList.size();
        while (i < size) {
            wVar.b(arrayList.get(i));
            i++;
        }
    }

    @Override // androidx.fragment.app.z
    public void c(ViewGroup viewGroup, Object obj) {
        y.a(viewGroup, (w) obj);
    }

    @Override // androidx.fragment.app.z
    public boolean e(Object obj) {
        return obj instanceof w;
    }

    @Override // androidx.fragment.app.z
    public Object g(Object obj) {
        if (obj != null) {
            return ((w) obj).clone();
        }
        return null;
    }

    @Override // androidx.fragment.app.z
    public Object m(Object obj, Object obj2, Object obj3) {
        w wVar = (w) obj;
        w wVar2 = (w) obj2;
        w wVar3 = (w) obj3;
        if (wVar != null && wVar2 != null) {
            a0 a0Var = new a0();
            a0Var.o0(wVar);
            a0Var.o0(wVar2);
            a0Var.w0(1);
            wVar = a0Var;
        } else if (wVar == null) {
            wVar = wVar2 != null ? wVar2 : null;
        }
        if (wVar3 == null) {
            return wVar;
        }
        a0 a0Var2 = new a0();
        if (wVar != null) {
            a0Var2.o0(wVar);
        }
        a0Var2.o0(wVar3);
        return a0Var2;
    }

    @Override // androidx.fragment.app.z
    public Object n(Object obj, Object obj2, Object obj3) {
        a0 a0Var = new a0();
        if (obj != null) {
            a0Var.o0((w) obj);
        }
        if (obj2 != null) {
            a0Var.o0((w) obj2);
        }
        if (obj3 != null) {
            a0Var.o0((w) obj3);
        }
        return a0Var;
    }

    @Override // androidx.fragment.app.z
    public void p(Object obj, View view) {
        if (obj != null) {
            ((w) obj).W(view);
        }
    }

    @Override // androidx.fragment.app.z
    public void q(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2) {
        w wVar = (w) obj;
        int i = 0;
        if (wVar instanceof a0) {
            a0 a0Var = (a0) wVar;
            int iR0 = a0Var.r0();
            while (i < iR0) {
                q(a0Var.q0(i), arrayList, arrayList2);
                i++;
            }
            return;
        }
        if (C(wVar)) {
            return;
        }
        List<View> listD = wVar.D();
        if (listD.size() == arrayList.size() && listD.containsAll(arrayList)) {
            int size = arrayList2 == null ? 0 : arrayList2.size();
            while (i < size) {
                wVar.b(arrayList2.get(i));
                i++;
            }
            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                wVar.W(arrayList.get(size2));
            }
        }
    }

    @Override // androidx.fragment.app.z
    public void r(Object obj, View view, ArrayList<View> arrayList) {
        ((w) obj).a(new b(this, view, arrayList));
    }

    @Override // androidx.fragment.app.z
    public void t(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3) {
        ((w) obj).a(new c(obj2, arrayList, obj3, arrayList2, obj4, arrayList3));
    }

    @Override // androidx.fragment.app.z
    public void u(Object obj, Rect rect) {
        if (obj != null) {
            ((w) obj).c0(new d(this, rect));
        }
    }

    @Override // androidx.fragment.app.z
    public void v(Object obj, View view) {
        if (view != null) {
            Rect rect = new Rect();
            k(view, rect);
            ((w) obj).c0(new a(this, rect));
        }
    }

    @Override // androidx.fragment.app.z
    public void z(Object obj, View view, ArrayList<View> arrayList) {
        a0 a0Var = (a0) obj;
        List<View> listD = a0Var.D();
        listD.clear();
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            androidx.fragment.app.z.d(listD, arrayList.get(i));
        }
        listD.add(view);
        arrayList.add(view);
        b(a0Var, arrayList);
    }
}
