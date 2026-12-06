package androidx.transition;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: TransitionManager.java */
/* JADX INFO: loaded from: classes.dex */
public class y {
    private static w a = new b();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static ThreadLocal<WeakReference<u.b.a<ViewGroup, ArrayList<w>>>> f1695b = new ThreadLocal<>();
    static ArrayList<ViewGroup> c = new ArrayList<>();

    /* JADX INFO: compiled from: TransitionManager.java */
    private static class a implements ViewTreeObserver.OnPreDrawListener, View.OnAttachStateChangeListener {
        w a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        ViewGroup f1696b;

        /* JADX INFO: renamed from: androidx.transition.y$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: TransitionManager.java */
        class C0081a extends x {
            final /* synthetic */ u.b.a a;

            C0081a(u.b.a aVar) {
                this.a = aVar;
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.transition.w.f
            public void c(w wVar) {
                ((ArrayList) this.a.get(a.this.f1696b)).remove(wVar);
                wVar.V(this);
            }
        }

        a(w wVar, ViewGroup viewGroup) {
            this.a = wVar;
            this.f1696b = viewGroup;
        }

        private void a() {
            this.f1696b.getViewTreeObserver().removeOnPreDrawListener(this);
            this.f1696b.removeOnAttachStateChangeListener(this);
        }

        @Override // android.view.ViewTreeObserver.OnPreDrawListener
        public boolean onPreDraw() {
            a();
            if (!y.c.remove(this.f1696b)) {
                return true;
            }
            u.b.a<ViewGroup, ArrayList<w>> aVarB = y.b();
            ArrayList<w> arrayList = aVarB.get(this.f1696b);
            ArrayList arrayList2 = null;
            if (arrayList == null) {
                arrayList = new ArrayList<>();
                aVarB.put(this.f1696b, arrayList);
            } else if (arrayList.size() > 0) {
                arrayList2 = new ArrayList(arrayList);
            }
            arrayList.add(this.a);
            this.a.a(new C0081a(aVarB));
            this.a.j(this.f1696b, false);
            if (arrayList2 != null) {
                Iterator it = arrayList2.iterator();
                while (it.hasNext()) {
                    ((w) it.next()).X(this.f1696b);
                }
            }
            this.a.U(this.f1696b);
            return true;
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            a();
            y.c.remove(this.f1696b);
            ArrayList<w> arrayList = y.b().get(this.f1696b);
            if (arrayList != null && arrayList.size() > 0) {
                Iterator<w> it = arrayList.iterator();
                while (it.hasNext()) {
                    it.next().X(this.f1696b);
                }
            }
            this.a.k(true);
        }
    }

    public static void a(ViewGroup viewGroup, w wVar) {
        if (c.contains(viewGroup) || !androidx.core.view.w.U(viewGroup)) {
            return;
        }
        c.add(viewGroup);
        if (wVar == null) {
            wVar = a;
        }
        w wVarClone = wVar.clone();
        d(viewGroup, wVarClone);
        t.c(viewGroup, null);
        c(viewGroup, wVarClone);
    }

    static u.b.a<ViewGroup, ArrayList<w>> b() {
        u.b.a<ViewGroup, ArrayList<w>> aVar;
        WeakReference<u.b.a<ViewGroup, ArrayList<w>>> weakReference = f1695b.get();
        if (weakReference != null && (aVar = weakReference.get()) != null) {
            return aVar;
        }
        u.b.a<ViewGroup, ArrayList<w>> aVar2 = new u.b.a<>();
        f1695b.set(new WeakReference<>(aVar2));
        return aVar2;
    }

    private static void c(ViewGroup viewGroup, w wVar) {
        if (wVar == null || viewGroup == null) {
            return;
        }
        a aVar = new a(wVar, viewGroup);
        viewGroup.addOnAttachStateChangeListener(aVar);
        viewGroup.getViewTreeObserver().addOnPreDrawListener(aVar);
    }

    private static void d(ViewGroup viewGroup, w wVar) {
        ArrayList<w> arrayList = b().get(viewGroup);
        if (arrayList != null && arrayList.size() > 0) {
            Iterator<w> it = arrayList.iterator();
            while (it.hasNext()) {
                it.next().S(viewGroup);
            }
        }
        if (wVar != null) {
            wVar.j(viewGroup, true);
        }
        t tVarB = t.b(viewGroup);
        if (tVarB != null) {
            tVarB.a();
        }
    }
}
