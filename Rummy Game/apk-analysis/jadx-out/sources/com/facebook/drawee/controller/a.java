package com.facebook.drawee.controller;

import android.graphics.PointF;
import android.graphics.Rect;
import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.MotionEvent;
import com.facebook.drawee.components.DraweeEventTracker;
import com.facebook.drawee.drawable.f;
import java.util.Map;
import java.util.concurrent.Executor;
import p1.b.d.c.g;
import p1.b.d.c.j;
import p1.b.d.c.k;

/* JADX INFO: compiled from: AbstractDraweeController.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class a<T, INFO> implements com.facebook.drawee.c.a, com.facebook.drawee.components.a.InterfaceC0165a, com.facebook.drawee.b.a.InterfaceC0163a {
    private static final Map<String, Object> v = g.of("component_tag", "drawee");
    private static final Map<String, Object> w = g.of("origin", "memory_bitmap", "origin_sub", "shortcut");
    private static final Class<?> x = a.class;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.drawee.components.a f2729b;
    private final Executor c;
    private com.facebook.drawee.components.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.drawee.b.a f2730e;
    protected com.facebook.drawee.controller.c<INFO> f;
    protected com.facebook.fresco.ui.common.e h;
    private com.facebook.drawee.c.c i;
    private Drawable j;
    private String k;
    private Object l;
    private boolean m;
    private boolean n;
    private boolean o;
    private boolean p;
    private String q;
    private com.facebook.datasource.b<T> r;
    private T s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    protected Drawable f2732u;
    private final DraweeEventTracker a = DraweeEventTracker.a();
    protected com.facebook.fresco.ui.common.d<INFO> g = new com.facebook.fresco.ui.common.d<>();

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private boolean f2731t = true;

    /* JADX INFO: renamed from: com.facebook.drawee.controller.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractDraweeController.java */
    class C0166a implements f.a {
        C0166a() {
        }

        @Override // com.facebook.drawee.drawable.f.a
        public void a() {
            a aVar = a.this;
            com.facebook.fresco.ui.common.e eVar = aVar.h;
            if (eVar != null) {
                eVar.b(aVar.k);
            }
        }

        @Override // com.facebook.drawee.drawable.f.a
        public void b() {
        }

        @Override // com.facebook.drawee.drawable.f.a
        public void c() {
            a aVar = a.this;
            com.facebook.fresco.ui.common.e eVar = aVar.h;
            if (eVar != null) {
                eVar.a(aVar.k);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractDraweeController.java */
    class b extends com.facebook.datasource.a<T> {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ boolean f2733b;

        b(String str, boolean z) {
            this.a = str;
            this.f2733b = z;
        }

        @Override // com.facebook.datasource.a, com.facebook.datasource.d
        public void d(com.facebook.datasource.b<T> bVar) {
            boolean zIsFinished = bVar.isFinished();
            a.this.N(this.a, bVar, bVar.c(), zIsFinished);
        }

        @Override // com.facebook.datasource.a
        public void e(com.facebook.datasource.b<T> bVar) {
            a.this.K(this.a, bVar, bVar.b(), true);
        }

        @Override // com.facebook.datasource.a
        public void f(com.facebook.datasource.b<T> bVar) {
            boolean zIsFinished = bVar.isFinished();
            boolean zD = bVar.d();
            float fC = bVar.c();
            T tE = bVar.e();
            if (tE != null) {
                a.this.M(this.a, bVar, tE, fC, zIsFinished, this.f2733b, zD);
            } else if (zIsFinished) {
                a.this.K(this.a, bVar, new NullPointerException(), true);
            }
        }
    }

    /* JADX INFO: compiled from: AbstractDraweeController.java */
    private static class c<INFO> extends e<INFO> {
        private c() {
        }

        public static <INFO> c<INFO> d(com.facebook.drawee.controller.c<? super INFO> cVar, com.facebook.drawee.controller.c<? super INFO> cVar2) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("AbstractDraweeController#createInternal");
            }
            c<INFO> cVar3 = new c<>();
            cVar3.a(cVar);
            cVar3.a(cVar2);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            return cVar3;
        }
    }

    public a(com.facebook.drawee.components.a aVar, Executor executor, String str, Object obj) {
        this.f2729b = aVar;
        this.c = executor;
        C(str, obj);
    }

    private synchronized void C(String str, Object obj) {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractDraweeController#init");
        }
        this.a.b(DraweeEventTracker.Event.ON_INIT_CONTROLLER);
        if (!this.f2731t && this.f2729b != null) {
            this.f2729b.a(this);
        }
        this.m = false;
        P();
        this.p = false;
        if (this.d != null) {
            this.d.a();
        }
        if (this.f2730e != null) {
            this.f2730e.a();
            this.f2730e.f(this);
        }
        if (this.f instanceof c) {
            ((c) this.f).b();
        } else {
            this.f = null;
        }
        if (this.i != null) {
            this.i.reset();
            this.i.b(null);
            this.i = null;
        }
        this.j = null;
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.x(x, "controller %x %s -> %s: initialize", Integer.valueOf(System.identityHashCode(this)), this.k, str);
        }
        this.k = str;
        this.l = obj;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        if (this.h != null) {
            d0();
        }
    }

    private boolean E(String str, com.facebook.datasource.b<T> bVar) {
        if (bVar == null && this.r == null) {
            return true;
        }
        return str.equals(this.k) && bVar == this.r && this.n;
    }

    private void F(String str, Throwable th) {
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.y(x, "controller %x %s: %s: failure: %s", Integer.valueOf(System.identityHashCode(this)), this.k, str, th);
        }
    }

    private void G(String str, T t2) {
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.z(x, "controller %x %s: %s: image: %s %x", Integer.valueOf(System.identityHashCode(this)), this.k, str, x(t2), Integer.valueOf(y(t2)));
        }
    }

    private com.facebook.fresco.ui.common.b.a H(com.facebook.datasource.b<T> bVar, INFO info, Uri uri) {
        return I(bVar == null ? null : bVar.getExtras(), J(info), uri);
    }

    private com.facebook.fresco.ui.common.b.a I(Map<String, Object> map, Map<String, Object> map2, Uri uri) {
        String str;
        PointF pointFM;
        com.facebook.drawee.c.c cVar = this.i;
        if (cVar instanceof com.facebook.drawee.generic.a) {
            String strValueOf = String.valueOf(((com.facebook.drawee.generic.a) cVar).n());
            pointFM = ((com.facebook.drawee.generic.a) this.i).m();
            str = strValueOf;
        } else {
            str = null;
            pointFM = null;
        }
        return p1.b.g.a.a.a(v, w, map, u(), str, pointFM, map2, p(), uri);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K(String str, com.facebook.datasource.b<T> bVar, Throwable th, boolean z) {
        Drawable drawable;
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractDraweeController#onFailureInternal");
        }
        if (!E(str, bVar)) {
            F("ignore_old_datasource @ onFailure", th);
            bVar.close();
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
                return;
            }
            return;
        }
        this.a.b(z ? DraweeEventTracker.Event.ON_DATASOURCE_FAILURE : DraweeEventTracker.Event.ON_DATASOURCE_FAILURE_INT);
        if (z) {
            F("final_failed @ onFailure", th);
            this.r = null;
            this.o = true;
            if (this.p && (drawable = this.f2732u) != null) {
                this.i.g(drawable, 1.0f, true);
            } else if (f0()) {
                this.i.c(th);
            } else {
                this.i.d(th);
            }
            S(th, bVar);
        } else {
            F("intermediate_failed @ onFailure", th);
            T(th);
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M(String str, com.facebook.datasource.b<T> bVar, T t2, float f, boolean z, boolean z2, boolean z3) {
        try {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("AbstractDraweeController#onNewResultInternal");
            }
            if (!E(str, bVar)) {
                G("ignore_old_datasource @ onNewResult", t2);
                Q(t2);
                bVar.close();
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                    return;
                }
                return;
            }
            this.a.b(z ? DraweeEventTracker.Event.ON_DATASOURCE_RESULT : DraweeEventTracker.Event.ON_DATASOURCE_RESULT_INT);
            try {
                Drawable drawableM = m(t2);
                T t3 = this.s;
                Drawable drawable = this.f2732u;
                this.s = t2;
                this.f2732u = drawableM;
                try {
                    if (z) {
                        G("set_final_result @ onNewResult", t2);
                        this.r = null;
                        this.i.g(drawableM, 1.0f, z2);
                        X(str, t2, bVar);
                    } else if (z3) {
                        G("set_temporary_result @ onNewResult", t2);
                        this.i.g(drawableM, 1.0f, z2);
                        X(str, t2, bVar);
                    } else {
                        G("set_intermediate_result @ onNewResult", t2);
                        this.i.g(drawableM, f, z2);
                        U(str, t2);
                    }
                    if (drawable != null && drawable != drawableM) {
                        O(drawable);
                    }
                    if (t3 != null && t3 != t2) {
                        G("release_previous_result @ onNewResult", t3);
                        Q(t3);
                    }
                    if (com.facebook.imagepipeline.j.b.d()) {
                        com.facebook.imagepipeline.j.b.b();
                    }
                } catch (Throwable th) {
                    if (drawable != null && drawable != drawableM) {
                        O(drawable);
                    }
                    if (t3 != null && t3 != t2) {
                        G("release_previous_result @ onNewResult", t3);
                        Q(t3);
                    }
                    throw th;
                }
            } catch (Exception e2) {
                G("drawable_failed @ onNewResult", t2);
                Q(t2);
                K(str, bVar, e2, z);
                if (com.facebook.imagepipeline.j.b.d()) {
                    com.facebook.imagepipeline.j.b.b();
                }
            }
        } catch (Throwable th2) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            throw th2;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N(String str, com.facebook.datasource.b<T> bVar, float f, boolean z) {
        if (!E(str, bVar)) {
            F("ignore_old_datasource @ onProgress", null);
            bVar.close();
        } else {
            if (z) {
                return;
            }
            this.i.e(f, false);
        }
    }

    private void P() {
        Map<String, Object> extras;
        boolean z = this.n;
        this.n = false;
        this.o = false;
        com.facebook.datasource.b<T> bVar = this.r;
        Map<String, Object> map = null;
        if (bVar != null) {
            extras = bVar.getExtras();
            this.r.close();
            this.r = null;
        } else {
            extras = null;
        }
        Drawable drawable = this.f2732u;
        if (drawable != null) {
            O(drawable);
        }
        if (this.q != null) {
            this.q = null;
        }
        this.f2732u = null;
        T t2 = this.s;
        if (t2 != null) {
            Map<String, Object> mapJ = J(z(t2));
            G("release", this.s);
            Q(this.s);
            this.s = null;
            map = mapJ;
        }
        if (z) {
            V(extras, map);
        }
    }

    private void S(Throwable th, com.facebook.datasource.b<T> bVar) {
        com.facebook.fresco.ui.common.b.a aVarH = H(bVar, null, null);
        q().onFailure(this.k, th);
        r().c(this.k, th, aVarH);
    }

    private void T(Throwable th) {
        q().onIntermediateImageFailed(this.k, th);
        r().b(this.k);
    }

    private void U(String str, T t2) {
        INFO infoZ = z(t2);
        q().onIntermediateImageSet(str, infoZ);
        r().onIntermediateImageSet(str, infoZ);
    }

    private void V(Map<String, Object> map, Map<String, Object> map2) {
        q().onRelease(this.k);
        r().f(this.k, I(map, map2, null));
    }

    private void X(String str, T t2, com.facebook.datasource.b<T> bVar) {
        INFO infoZ = z(t2);
        q().onFinalImageSet(str, infoZ, n());
        r().g(str, infoZ, H(bVar, infoZ, null));
    }

    private void d0() {
        com.facebook.drawee.c.c cVar = this.i;
        if (cVar instanceof com.facebook.drawee.generic.a) {
            ((com.facebook.drawee.generic.a) cVar).y(new C0166a());
        }
    }

    private boolean f0() {
        com.facebook.drawee.components.c cVar;
        return this.o && (cVar = this.d) != null && cVar.e();
    }

    private Rect u() {
        com.facebook.drawee.c.c cVar = this.i;
        if (cVar == null) {
            return null;
        }
        return cVar.a();
    }

    protected Uri A() {
        return null;
    }

    protected com.facebook.drawee.components.c B() {
        if (this.d == null) {
            this.d = new com.facebook.drawee.components.c();
        }
        return this.d;
    }

    protected void D(String str, Object obj) {
        C(str, obj);
        this.f2731t = false;
    }

    public abstract Map<String, Object> J(INFO info);

    protected void L(String str, T t2) {
    }

    protected abstract void O(Drawable drawable);

    protected abstract void Q(T t2);

    public void R(com.facebook.fresco.ui.common.b<INFO> bVar) {
        this.g.p(bVar);
    }

    protected void W(com.facebook.datasource.b<T> bVar, INFO info) {
        q().onSubmit(this.k, this.l);
        r().a(this.k, this.l, H(bVar, info, A()));
    }

    public void Y(String str) {
        this.q = str;
    }

    protected void Z(Drawable drawable) {
        this.j = drawable;
        com.facebook.drawee.c.c cVar = this.i;
        if (cVar != null) {
            cVar.b(drawable);
        }
    }

    @Override // com.facebook.drawee.c.a
    public boolean a(MotionEvent motionEvent) {
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.x(x, "controller %x %s: onTouchEvent %s", Integer.valueOf(System.identityHashCode(this)), this.k, motionEvent);
        }
        com.facebook.drawee.b.a aVar = this.f2730e;
        if (aVar == null) {
            return false;
        }
        if (!aVar.b() && !e0()) {
            return false;
        }
        this.f2730e.d(motionEvent);
        return true;
    }

    public void a0(d dVar) {
    }

    @Override // com.facebook.drawee.c.a
    public void b() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractDraweeController#onDetach");
        }
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.w(x, "controller %x %s: onDetach", Integer.valueOf(System.identityHashCode(this)), this.k);
        }
        this.a.b(DraweeEventTracker.Event.ON_DETACH_CONTROLLER);
        this.m = false;
        this.f2729b.d(this);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    protected void b0(com.facebook.drawee.b.a aVar) {
        this.f2730e = aVar;
        if (aVar != null) {
            aVar.f(this);
        }
    }

    @Override // com.facebook.drawee.c.a
    public com.facebook.drawee.c.b c() {
        return this.i;
    }

    protected void c0(boolean z) {
        this.p = z;
    }

    @Override // com.facebook.drawee.b.a.InterfaceC0163a
    public boolean d() {
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.w(x, "controller %x %s: onClick", Integer.valueOf(System.identityHashCode(this)), this.k);
        }
        if (!f0()) {
            return false;
        }
        this.d.b();
        this.i.reset();
        g0();
        return true;
    }

    @Override // com.facebook.drawee.c.a
    public void e() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractDraweeController#onAttach");
        }
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.x(x, "controller %x %s: onAttach: %s", Integer.valueOf(System.identityHashCode(this)), this.k, this.n ? "request already submitted" : "request needs submit");
        }
        this.a.b(DraweeEventTracker.Event.ON_ATTACH_CONTROLLER);
        k.g(this.i);
        this.f2729b.a(this);
        this.m = true;
        if (!this.n) {
            g0();
        }
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    protected boolean e0() {
        return f0();
    }

    @Override // com.facebook.drawee.c.a
    public void f(com.facebook.drawee.c.b bVar) {
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.x(x, "controller %x %s: setHierarchy: %s", Integer.valueOf(System.identityHashCode(this)), this.k, bVar);
        }
        this.a.b(bVar != null ? DraweeEventTracker.Event.ON_SET_HIERARCHY : DraweeEventTracker.Event.ON_CLEAR_HIERARCHY);
        if (this.n) {
            this.f2729b.a(this);
            release();
        }
        com.facebook.drawee.c.c cVar = this.i;
        if (cVar != null) {
            cVar.b(null);
            this.i = null;
        }
        if (bVar != null) {
            k.b(Boolean.valueOf(bVar instanceof com.facebook.drawee.c.c));
            com.facebook.drawee.c.c cVar2 = (com.facebook.drawee.c.c) bVar;
            this.i = cVar2;
            cVar2.b(this.j);
        }
        if (this.h != null) {
            d0();
        }
    }

    protected void g0() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractDraweeController#submitRequest");
        }
        T tO = o();
        if (tO != null) {
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.a("AbstractDraweeController#submitRequest->cache");
            }
            this.r = null;
            this.n = true;
            this.o = false;
            this.a.b(DraweeEventTracker.Event.ON_SUBMIT_CACHE_HIT);
            W(this.r, z(tO));
            L(this.k, tO);
            M(this.k, this.r, tO, 1.0f, true, true, true);
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
            }
            if (com.facebook.imagepipeline.j.b.d()) {
                com.facebook.imagepipeline.j.b.b();
                return;
            }
            return;
        }
        this.a.b(DraweeEventTracker.Event.ON_DATASOURCE_SUBMIT);
        this.i.e(0.0f, true);
        this.n = true;
        this.o = false;
        com.facebook.datasource.b<T> bVarT = t();
        this.r = bVarT;
        W(bVarT, null);
        if (p1.b.d.d.a.t(2)) {
            p1.b.d.d.a.x(x, "controller %x %s: submitRequest: dataSource: %x", Integer.valueOf(System.identityHashCode(this)), this.k, Integer.valueOf(System.identityHashCode(this.r)));
        }
        this.r.f(new b(this.k, this.r.a()), this.c);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k(com.facebook.drawee.controller.c<? super INFO> cVar) {
        k.g(cVar);
        com.facebook.drawee.controller.c<INFO> cVar2 = this.f;
        if (cVar2 instanceof c) {
            ((c) cVar2).a(cVar);
        } else if (cVar2 != null) {
            this.f = c.d(cVar2, cVar);
        } else {
            this.f = cVar;
        }
    }

    public void l(com.facebook.fresco.ui.common.b<INFO> bVar) {
        this.g.l(bVar);
    }

    protected abstract Drawable m(T t2);

    public Animatable n() {
        Object obj = this.f2732u;
        if (obj instanceof Animatable) {
            return (Animatable) obj;
        }
        return null;
    }

    protected T o() {
        return null;
    }

    public Object p() {
        return this.l;
    }

    protected com.facebook.drawee.controller.c<INFO> q() {
        com.facebook.drawee.controller.c<INFO> cVar = this.f;
        return cVar == null ? com.facebook.drawee.controller.b.a() : cVar;
    }

    protected com.facebook.fresco.ui.common.b<INFO> r() {
        return this.g;
    }

    @Override // com.facebook.drawee.components.a.InterfaceC0165a
    public void release() {
        this.a.b(DraweeEventTracker.Event.ON_RELEASE_CONTROLLER);
        com.facebook.drawee.components.c cVar = this.d;
        if (cVar != null) {
            cVar.c();
        }
        com.facebook.drawee.b.a aVar = this.f2730e;
        if (aVar != null) {
            aVar.e();
        }
        com.facebook.drawee.c.c cVar2 = this.i;
        if (cVar2 != null) {
            cVar2.reset();
        }
        P();
    }

    protected Drawable s() {
        return this.j;
    }

    protected abstract com.facebook.datasource.b<T> t();

    public String toString() {
        j.b bVarC = j.c(this);
        bVarC.c("isAttached", this.m);
        bVarC.c("isRequestSubmitted", this.n);
        bVarC.c("hasFetchFailed", this.o);
        bVarC.a("fetchedImage", y(this.s));
        bVarC.b("events", this.a.toString());
        return bVarC.toString();
    }

    protected com.facebook.drawee.b.a v() {
        return this.f2730e;
    }

    public String w() {
        return this.k;
    }

    protected String x(T t2) {
        return t2 != null ? t2.getClass().getSimpleName() : "<null>";
    }

    protected int y(T t2) {
        return System.identityHashCode(t2);
    }

    protected abstract INFO z(T t2);
}
