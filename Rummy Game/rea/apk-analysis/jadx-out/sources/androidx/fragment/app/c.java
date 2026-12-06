package androidx.fragment.app;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
/* JADX INFO: loaded from: classes.dex */
class c extends SpecialEffectsController {

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[SpecialEffectsController.Operation.State.values().length];
            a = iArr;
            try {
                iArr[SpecialEffectsController.Operation.State.GONE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[SpecialEffectsController.Operation.State.INVISIBLE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[SpecialEffectsController.Operation.State.REMOVED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[SpecialEffectsController.Operation.State.VISIBLE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class b implements Runnable {
        final /* synthetic */ List a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f1340b;

        b(List list, SpecialEffectsController.Operation operation) {
            this.a = list;
            this.f1340b = operation;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.a.contains(this.f1340b)) {
                this.a.remove(this.f1340b);
                c.this.s(this.f1340b);
            }
        }
    }

    /* JADX INFO: renamed from: androidx.fragment.app.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class C0056c extends AnimatorListenerAdapter {
        final /* synthetic */ ViewGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1341b;
        final /* synthetic */ boolean c;
        final /* synthetic */ SpecialEffectsController.Operation d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ k f1342e;

        C0056c(c cVar, ViewGroup viewGroup, View view, boolean z, SpecialEffectsController.Operation operation, k kVar) {
            this.a = viewGroup;
            this.f1341b = view;
            this.c = z;
            this.d = operation;
            this.f1342e = kVar;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.endViewTransition(this.f1341b);
            if (this.c) {
                this.d.e().applyState(this.f1341b);
            }
            this.f1342e.a();
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class d implements androidx.core.os.b.a {
        final /* synthetic */ Animator a;

        d(c cVar, Animator animator) {
            this.a = animator;
        }

        @Override // androidx.core.os.b.a
        public void a() {
            this.a.end();
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class e implements Animation.AnimationListener {
        final /* synthetic */ ViewGroup a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1343b;
        final /* synthetic */ k c;

        /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                e eVar = e.this;
                eVar.a.endViewTransition(eVar.f1343b);
                e.this.c.a();
            }
        }

        e(c cVar, ViewGroup viewGroup, View view, k kVar) {
            this.a = viewGroup;
            this.f1343b = view;
            this.c = kVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.a.post(new a());
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class f implements androidx.core.os.b.a {
        final /* synthetic */ View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ ViewGroup f1344b;
        final /* synthetic */ k c;

        f(c cVar, View view, ViewGroup viewGroup, k kVar) {
            this.a = view;
            this.f1344b = viewGroup;
            this.c = kVar;
        }

        @Override // androidx.core.os.b.a
        public void a() {
            this.a.clearAnimation();
            this.f1344b.endViewTransition(this.a);
            this.c.a();
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class g implements Runnable {
        final /* synthetic */ SpecialEffectsController.Operation a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ SpecialEffectsController.Operation f1345b;
        final /* synthetic */ boolean c;
        final /* synthetic */ u.b.a d;

        g(c cVar, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z, u.b.a aVar) {
            this.a = operation;
            this.f1345b = operation2;
            this.c = z;
            this.d = aVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.f(this.a.f(), this.f1345b.f(), this.c, this.d, false);
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class h implements Runnable {
        final /* synthetic */ z a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ View f1346b;
        final /* synthetic */ Rect c;

        h(c cVar, z zVar, View view, Rect rect) {
            this.a = zVar;
            this.f1346b = view;
            this.c = rect;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.k(this.f1346b, this.c);
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class i implements Runnable {
        final /* synthetic */ ArrayList a;

        i(c cVar, ArrayList arrayList) {
            this.a = arrayList;
        }

        @Override // java.lang.Runnable
        public void run() {
            x.B(this.a, 4);
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    class j implements Runnable {
        final /* synthetic */ m a;

        j(c cVar, m mVar) {
            this.a = mVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.a();
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    private static class k extends l {
        private boolean c;
        private boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private androidx.fragment.app.e.d f1347e;

        k(SpecialEffectsController.Operation operation, androidx.core.os.b bVar, boolean z) {
            super(operation, bVar);
            this.d = false;
            this.c = z;
        }

        androidx.fragment.app.e.d e(Context context) {
            if (this.d) {
                return this.f1347e;
            }
            androidx.fragment.app.e.d dVarC = androidx.fragment.app.e.c(context, b().f(), b().e() == SpecialEffectsController.Operation.State.VISIBLE, this.c);
            this.f1347e = dVarC;
            this.d = true;
            return dVarC;
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    private static class l {
        private final SpecialEffectsController.Operation a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final androidx.core.os.b f1348b;

        l(SpecialEffectsController.Operation operation, androidx.core.os.b bVar) {
            this.a = operation;
            this.f1348b = bVar;
        }

        void a() {
            this.a.d(this.f1348b);
        }

        SpecialEffectsController.Operation b() {
            return this.a;
        }

        androidx.core.os.b c() {
            return this.f1348b;
        }

        boolean d() {
            SpecialEffectsController.Operation.State state;
            SpecialEffectsController.Operation.State stateFrom = SpecialEffectsController.Operation.State.from(this.a.f().mView);
            SpecialEffectsController.Operation.State stateE = this.a.e();
            return stateFrom == stateE || !(stateFrom == (state = SpecialEffectsController.Operation.State.VISIBLE) || stateE == state);
        }
    }

    /* JADX INFO: compiled from: DefaultSpecialEffectsController.java */
    private static class m extends l {
        private final Object c;
        private final boolean d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final Object f1349e;

        m(SpecialEffectsController.Operation operation, androidx.core.os.b bVar, boolean z, boolean z2) {
            super(operation, bVar);
            if (operation.e() == SpecialEffectsController.Operation.State.VISIBLE) {
                this.c = z ? operation.f().getReenterTransition() : operation.f().getEnterTransition();
                this.d = z ? operation.f().getAllowReturnTransitionOverlap() : operation.f().getAllowEnterTransitionOverlap();
            } else {
                this.c = z ? operation.f().getReturnTransition() : operation.f().getExitTransition();
                this.d = true;
            }
            if (!z2) {
                this.f1349e = null;
            } else if (z) {
                this.f1349e = operation.f().getSharedElementReturnTransition();
            } else {
                this.f1349e = operation.f().getSharedElementEnterTransition();
            }
        }

        private z f(Object obj) {
            if (obj == null) {
                return null;
            }
            z zVar = x.f1386b;
            if (zVar != null && zVar.e(obj)) {
                return x.f1386b;
            }
            z zVar2 = x.c;
            if (zVar2 != null && zVar2.e(obj)) {
                return x.c;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + b().f() + " is not a valid framework Transition or AndroidX Transition");
        }

        z e() {
            z zVarF = f(this.c);
            z zVarF2 = f(this.f1349e);
            if (zVarF == null || zVarF2 == null || zVarF == zVarF2) {
                return zVarF != null ? zVarF : zVarF2;
            }
            throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + b().f() + " returned Transition " + this.c + " which uses a different Transition  type than its shared element transition " + this.f1349e);
        }

        public Object g() {
            return this.f1349e;
        }

        Object h() {
            return this.c;
        }

        public boolean i() {
            return this.f1349e != null;
        }

        boolean j() {
            return this.d;
        }
    }

    c(ViewGroup viewGroup) {
        super(viewGroup);
    }

    private void w(List<k> list, List<SpecialEffectsController.Operation> list2, boolean z, Map<SpecialEffectsController.Operation, Boolean> map) {
        ViewGroup viewGroupM = m();
        Context context = viewGroupM.getContext();
        ArrayList<k> arrayList = new ArrayList();
        boolean z2 = false;
        for (k kVar : list) {
            if (kVar.d()) {
                kVar.a();
            } else {
                androidx.fragment.app.e.d dVarE = kVar.e(context);
                if (dVarE == null) {
                    kVar.a();
                } else {
                    Animator animator = dVarE.f1356b;
                    if (animator == null) {
                        arrayList.add(kVar);
                    } else {
                        SpecialEffectsController.Operation operationB = kVar.b();
                        Fragment fragmentF = operationB.f();
                        if (Boolean.TRUE.equals(map.get(operationB))) {
                            if (androidx.fragment.app.m.H0(2)) {
                                Log.v("FragmentManager", "Ignoring Animator set on " + fragmentF + " as this Fragment was involved in a Transition.");
                            }
                            kVar.a();
                        } else {
                            boolean z3 = operationB.e() == SpecialEffectsController.Operation.State.GONE;
                            if (z3) {
                                list2.remove(operationB);
                            }
                            View view = fragmentF.mView;
                            viewGroupM.startViewTransition(view);
                            animator.addListener(new C0056c(this, viewGroupM, view, z3, operationB, kVar));
                            animator.setTarget(view);
                            animator.start();
                            kVar.c().d(new d(this, animator));
                            z2 = true;
                        }
                    }
                }
            }
        }
        for (k kVar2 : arrayList) {
            SpecialEffectsController.Operation operationB2 = kVar2.b();
            Fragment fragmentF2 = operationB2.f();
            if (z) {
                if (androidx.fragment.app.m.H0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Transitions.");
                }
                kVar2.a();
            } else if (z2) {
                if (androidx.fragment.app.m.H0(2)) {
                    Log.v("FragmentManager", "Ignoring Animation set on " + fragmentF2 + " as Animations cannot run alongside Animators.");
                }
                kVar2.a();
            } else {
                View view2 = fragmentF2.mView;
                androidx.fragment.app.e.d dVarE2 = kVar2.e(context);
                androidx.core.util.g.e(dVarE2);
                Animation animation = dVarE2.a;
                androidx.core.util.g.e(animation);
                Animation animation2 = animation;
                if (operationB2.e() != SpecialEffectsController.Operation.State.REMOVED) {
                    view2.startAnimation(animation2);
                    kVar2.a();
                } else {
                    viewGroupM.startViewTransition(view2);
                    androidx.fragment.app.e.RunnableC0058e runnableC0058e = new androidx.fragment.app.e.RunnableC0058e(animation2, viewGroupM, view2);
                    runnableC0058e.setAnimationListener(new e(this, viewGroupM, view2, kVar2));
                    view2.startAnimation(runnableC0058e);
                }
                kVar2.c().d(new f(this, view2, viewGroupM, kVar2));
            }
        }
    }

    private Map<SpecialEffectsController.Operation, Boolean> x(List<m> list, List<SpecialEffectsController.Operation> list2, boolean z, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        Iterator<m> it;
        View view;
        Object obj;
        ArrayList<View> arrayList;
        Object obj2;
        ArrayList<View> arrayList2;
        SpecialEffectsController.Operation operation3;
        SpecialEffectsController.Operation operation4;
        View view2;
        Object objN;
        ArrayList<View> arrayList3;
        c cVar;
        SpecialEffectsController.Operation operation5;
        SpecialEffectsController.Operation operation6;
        View view3;
        androidx.core.app.o enterTransitionCallback;
        androidx.core.app.o exitTransitionCallback;
        ArrayList<String> arrayList4;
        View view4;
        String strQ;
        ArrayList<String> arrayList5;
        c cVar2 = this;
        SpecialEffectsController.Operation operation7 = operation;
        SpecialEffectsController.Operation operation8 = operation2;
        HashMap map = new HashMap();
        z zVar = null;
        for (m mVar : list) {
            if (!mVar.d()) {
                z zVarE = mVar.e();
                if (zVar == null) {
                    zVar = zVarE;
                } else if (zVarE != null && zVar != zVarE) {
                    throw new IllegalArgumentException("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + mVar.b().f() + " returned Transition " + mVar.h() + " which uses a different Transition  type than other Fragments.");
                }
            }
        }
        if (zVar == null) {
            for (m mVar2 : list) {
                map.put(mVar2.b(), Boolean.FALSE);
                mVar2.a();
            }
            return map;
        }
        View view5 = new View(m().getContext());
        Rect rect = new Rect();
        ArrayList<View> arrayList6 = new ArrayList<>();
        ArrayList<View> arrayList7 = new ArrayList<>();
        u.b.a aVar = new u.b.a();
        Object obj3 = null;
        View view6 = null;
        boolean z2 = false;
        for (m mVar3 : list) {
            if (!mVar3.i() || operation7 == null || operation8 == null) {
                arrayList3 = arrayList7;
                cVar = cVar2;
                operation5 = operation7;
                operation6 = operation8;
                view3 = view5;
                view6 = view6;
            } else {
                Object objB = zVar.B(zVar.g(mVar3.g()));
                ArrayList<String> sharedElementSourceNames = operation2.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementSourceNames2 = operation.f().getSharedElementSourceNames();
                ArrayList<String> sharedElementTargetNames = operation.f().getSharedElementTargetNames();
                View view7 = view6;
                int i2 = 0;
                while (i2 < sharedElementTargetNames.size()) {
                    int iIndexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i2));
                    ArrayList<String> arrayList8 = sharedElementTargetNames;
                    if (iIndexOf != -1) {
                        sharedElementSourceNames.set(iIndexOf, sharedElementSourceNames2.get(i2));
                    }
                    i2++;
                    sharedElementTargetNames = arrayList8;
                }
                ArrayList<String> sharedElementTargetNames2 = operation2.f().getSharedElementTargetNames();
                if (z == 0) {
                    enterTransitionCallback = operation.f().getExitTransitionCallback();
                    exitTransitionCallback = operation2.f().getEnterTransitionCallback();
                } else {
                    enterTransitionCallback = operation.f().getEnterTransitionCallback();
                    exitTransitionCallback = operation2.f().getExitTransitionCallback();
                }
                int i3 = 0;
                for (int size = sharedElementSourceNames.size(); i3 < size; size = size) {
                    aVar.put(sharedElementSourceNames.get(i3), sharedElementTargetNames2.get(i3));
                    i3++;
                }
                u.b.a<String, View> aVar2 = new u.b.a<>();
                cVar2.u(aVar2, operation.f().mView);
                aVar2.o(sharedElementSourceNames);
                if (enterTransitionCallback != null) {
                    enterTransitionCallback.c(sharedElementSourceNames, aVar2);
                    int size2 = sharedElementSourceNames.size() - 1;
                    while (size2 >= 0) {
                        String str = sharedElementSourceNames.get(size2);
                        View view8 = aVar2.get(str);
                        if (view8 == null) {
                            aVar.remove(str);
                            arrayList5 = sharedElementSourceNames;
                        } else {
                            arrayList5 = sharedElementSourceNames;
                            if (!str.equals(androidx.core.view.w.K(view8))) {
                                aVar.put(androidx.core.view.w.K(view8), (String) aVar.remove(str));
                            }
                        }
                        size2--;
                        sharedElementSourceNames = arrayList5;
                    }
                    arrayList4 = sharedElementSourceNames;
                } else {
                    arrayList4 = sharedElementSourceNames;
                    aVar.o(aVar2.keySet());
                }
                u.b.a<String, View> aVar3 = new u.b.a<>();
                cVar2.u(aVar3, operation2.f().mView);
                aVar3.o(sharedElementTargetNames2);
                aVar3.o(aVar.values());
                if (exitTransitionCallback != null) {
                    exitTransitionCallback.c(sharedElementTargetNames2, aVar3);
                    for (int size3 = sharedElementTargetNames2.size() - 1; size3 >= 0; size3--) {
                        String str2 = sharedElementTargetNames2.get(size3);
                        View view9 = aVar3.get(str2);
                        if (view9 == null) {
                            String strQ2 = x.q(aVar, str2);
                            if (strQ2 != null) {
                                aVar.remove(strQ2);
                            }
                        } else if (!str2.equals(androidx.core.view.w.K(view9)) && (strQ = x.q(aVar, str2)) != null) {
                            aVar.put(strQ, androidx.core.view.w.K(view9));
                        }
                    }
                } else {
                    x.y(aVar, aVar3);
                }
                cVar2.v(aVar2, aVar.keySet());
                cVar2.v(aVar3, aVar.values());
                if (aVar.isEmpty()) {
                    arrayList6.clear();
                    arrayList7.clear();
                    operation5 = operation;
                    arrayList3 = arrayList7;
                    cVar = cVar2;
                    view3 = view5;
                    view6 = view7;
                    obj3 = null;
                    operation6 = operation2;
                } else {
                    x.f(operation2.f(), operation.f(), z, aVar2, true);
                    ArrayList<String> arrayList9 = arrayList4;
                    HashMap map2 = map;
                    View view10 = view5;
                    ArrayList<View> arrayList10 = arrayList7;
                    androidx.core.view.t.a(m(), new g(this, operation2, operation, z, aVar3));
                    arrayList6.addAll(aVar2.values());
                    if (arrayList9.isEmpty()) {
                        view6 = view7;
                    } else {
                        View view11 = aVar2.get(arrayList9.get(0));
                        zVar.v(objB, view11);
                        view6 = view11;
                    }
                    arrayList3 = arrayList10;
                    arrayList3.addAll(aVar3.values());
                    if (sharedElementTargetNames2.isEmpty() || (view4 = aVar3.get(sharedElementTargetNames2.get(0))) == null) {
                        cVar = this;
                    } else {
                        cVar = this;
                        androidx.core.view.t.a(m(), new h(cVar, zVar, view4, rect));
                        z2 = true;
                    }
                    zVar.z(objB, view10, arrayList6);
                    view3 = view10;
                    zVar.t(objB, null, null, null, null, objB, arrayList3);
                    operation5 = operation;
                    map = map2;
                    map.put(operation5, Boolean.TRUE);
                    operation6 = operation2;
                    map.put(operation6, Boolean.TRUE);
                    obj3 = objB;
                }
            }
            arrayList6 = arrayList6;
            cVar2 = cVar;
            rect = rect;
            view5 = view3;
            operation8 = operation6;
            aVar = aVar;
            arrayList7 = arrayList3;
            operation7 = operation5;
            zVar = zVar;
        }
        View view12 = view6;
        u.b.a aVar4 = aVar;
        ArrayList<View> arrayList11 = arrayList7;
        c cVar3 = cVar2;
        SpecialEffectsController.Operation operation9 = operation7;
        ArrayList<View> arrayList12 = arrayList6;
        Rect rect2 = rect;
        z zVar2 = zVar;
        SpecialEffectsController.Operation operation10 = operation8;
        View view13 = view5;
        ArrayList arrayList13 = new ArrayList();
        Iterator<m> it2 = list.iterator();
        Object obj4 = null;
        Object objN2 = null;
        while (it2.hasNext()) {
            m next = it2.next();
            if (next.d()) {
                map.put(next.b(), Boolean.FALSE);
                next.a();
            } else {
                Object objG = zVar2.g(next.h());
                SpecialEffectsController.Operation operationB = next.b();
                boolean z3 = obj3 != null && (operationB == operation9 || operationB == operation10);
                if (objG == null) {
                    if (!z3) {
                        map.put(operationB, Boolean.FALSE);
                        next.a();
                    }
                    arrayList2 = arrayList11;
                    arrayList = arrayList12;
                    it = it2;
                    view = view13;
                    objN = obj4;
                    operation3 = operation10;
                    view2 = view12;
                } else {
                    it = it2;
                    ArrayList<View> arrayList14 = new ArrayList<>();
                    Object obj5 = obj4;
                    cVar3.t(arrayList14, operationB.f().mView);
                    if (z3) {
                        if (operationB == operation9) {
                            arrayList14.removeAll(arrayList12);
                        } else {
                            arrayList14.removeAll(arrayList11);
                        }
                    }
                    if (arrayList14.isEmpty()) {
                        zVar2.a(objG, view13);
                        arrayList2 = arrayList11;
                        arrayList = arrayList12;
                        view = view13;
                        operation4 = operationB;
                        obj2 = objN2;
                        operation3 = operation10;
                        obj = obj5;
                    } else {
                        zVar2.b(objG, arrayList14);
                        view = view13;
                        obj = obj5;
                        arrayList = arrayList12;
                        obj2 = objN2;
                        arrayList2 = arrayList11;
                        operation3 = operation10;
                        zVar2.t(objG, objG, arrayList14, null, null, null, null);
                        if (operationB.e() == SpecialEffectsController.Operation.State.GONE) {
                            operation4 = operationB;
                            list2.remove(operation4);
                            ArrayList<View> arrayList15 = new ArrayList<>(arrayList14);
                            arrayList15.remove(operation4.f().mView);
                            zVar2.r(objG, operation4.f().mView, arrayList15);
                            androidx.core.view.t.a(m(), new i(cVar3, arrayList14));
                        } else {
                            operation4 = operationB;
                        }
                    }
                    if (operation4.e() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList13.addAll(arrayList14);
                        if (z2) {
                            zVar2.u(objG, rect2);
                        }
                        view2 = view12;
                    } else {
                        view2 = view12;
                        zVar2.v(objG, view2);
                    }
                    map.put(operation4, Boolean.TRUE);
                    if (next.j()) {
                        objN2 = zVar2.n(obj2, objG, null);
                        objN = obj;
                    } else {
                        objN = zVar2.n(obj, objG, null);
                        objN2 = obj2;
                    }
                }
                operation10 = operation3;
                obj4 = objN;
                view12 = view2;
                view13 = view;
                arrayList12 = arrayList;
                arrayList11 = arrayList2;
                it2 = it;
            }
        }
        ArrayList<View> arrayList16 = arrayList11;
        ArrayList<View> arrayList17 = arrayList12;
        SpecialEffectsController.Operation operation11 = operation10;
        Object objM = zVar2.m(objN2, obj4, obj3);
        for (m mVar4 : list) {
            if (!mVar4.d()) {
                Object objH = mVar4.h();
                SpecialEffectsController.Operation operationB2 = mVar4.b();
                boolean z4 = obj3 != null && (operationB2 == operation9 || operationB2 == operation11);
                if (objH != null || z4) {
                    if (androidx.core.view.w.U(m())) {
                        zVar2.w(mVar4.b().f(), objM, mVar4.c(), new j(cVar3, mVar4));
                    } else {
                        if (androidx.fragment.app.m.H0(2)) {
                            Log.v("FragmentManager", "SpecialEffectsController: Container " + m() + " has not been laid out. Completing operation " + operationB2);
                        }
                        mVar4.a();
                    }
                }
            }
        }
        if (!androidx.core.view.w.U(m())) {
            return map;
        }
        x.B(arrayList13, 4);
        ArrayList<String> arrayListO = zVar2.o(arrayList16);
        zVar2.c(m(), objM);
        zVar2.y(m(), arrayList17, arrayList16, arrayListO, aVar4);
        x.B(arrayList13, 0);
        zVar2.A(obj3, arrayList17, arrayList16);
        return map;
    }

    /* JADX WARN: Code duplicated, block: B:29:0x0085  */
    @Override // androidx.fragment.app.SpecialEffectsController
    void f(List<SpecialEffectsController.Operation> list, boolean z) {
        SpecialEffectsController.Operation operation = null;
        SpecialEffectsController.Operation operation2 = null;
        for (SpecialEffectsController.Operation operation3 : list) {
            SpecialEffectsController.Operation.State stateFrom = SpecialEffectsController.Operation.State.from(operation3.f().mView);
            int i2 = a.a[operation3.e().ordinal()];
            if (i2 == 1 || i2 == 2 || i2 == 3) {
                if (stateFrom == SpecialEffectsController.Operation.State.VISIBLE && operation == null) {
                    operation = operation3;
                }
            } else if (i2 == 4 && stateFrom != SpecialEffectsController.Operation.State.VISIBLE) {
                operation2 = operation3;
            }
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList(list);
        for (SpecialEffectsController.Operation operation4 : list) {
            androidx.core.os.b bVar = new androidx.core.os.b();
            operation4.j(bVar);
            arrayList.add(new k(operation4, bVar, z));
            androidx.core.os.b bVar2 = new androidx.core.os.b();
            operation4.j(bVar2);
            boolean z2 = false;
            if (z) {
                if (operation4 == operation) {
                    z2 = true;
                }
            } else if (operation4 == operation2) {
                z2 = true;
            }
            arrayList2.add(new m(operation4, bVar2, z, z2));
            operation4.a(new b(arrayList3, operation4));
        }
        Map<SpecialEffectsController.Operation, Boolean> mapX = x(arrayList2, arrayList3, z, operation, operation2);
        w(arrayList, arrayList3, mapX.containsValue(Boolean.TRUE), mapX);
        Iterator<SpecialEffectsController.Operation> it = arrayList3.iterator();
        while (it.hasNext()) {
            s(it.next());
        }
        arrayList3.clear();
    }

    void s(SpecialEffectsController.Operation operation) {
        operation.e().applyState(operation.f().mView);
    }

    void t(ArrayList<View> arrayList, View view) {
        if (!(view instanceof ViewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(view);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) view;
        if (androidx.core.view.y.a(viewGroup)) {
            if (arrayList.contains(view)) {
                return;
            }
            arrayList.add(viewGroup);
            return;
        }
        int childCount = viewGroup.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = viewGroup.getChildAt(i2);
            if (childAt.getVisibility() == 0) {
                t(arrayList, childAt);
            }
        }
    }

    void u(Map<String, View> map, View view) {
        String strK = androidx.core.view.w.K(view);
        if (strK != null) {
            map.put(strK, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i2 = 0; i2 < childCount; i2++) {
                View childAt = viewGroup.getChildAt(i2);
                if (childAt.getVisibility() == 0) {
                    u(map, childAt);
                }
            }
        }
    }

    void v(u.b.a<String, View> aVar, Collection<String> collection) {
        Iterator<Map.Entry<String, View>> it = aVar.entrySet().iterator();
        while (it.hasNext()) {
            if (!collection.contains(androidx.core.view.w.K(it.next().getValue()))) {
                it.remove();
            }
        }
    }
}
