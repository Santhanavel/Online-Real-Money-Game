package com.facebook.drawee.d;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.MotionEvent;
import com.facebook.drawee.c.b;
import com.facebook.drawee.components.DraweeEventTracker;
import com.facebook.drawee.drawable.s;
import com.facebook.drawee.drawable.t;
import p1.b.d.c.j;
import p1.b.d.c.k;

/* JADX INFO: compiled from: DraweeHolder.java */
/* JADX INFO: loaded from: classes.dex */
public class b<DH extends com.facebook.drawee.c.b> implements t {
    private DH d;
    private boolean a = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f2735b = false;
    private boolean c = true;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.facebook.drawee.c.a f2736e = null;
    private final DraweeEventTracker f = DraweeEventTracker.a();

    public b(DH dh) {
        if (dh != null) {
            q(dh);
        }
    }

    private void c() {
        if (this.a) {
            return;
        }
        this.f.b(DraweeEventTracker.Event.ON_ATTACH_CONTROLLER);
        this.a = true;
        com.facebook.drawee.c.a aVar = this.f2736e;
        if (aVar == null || aVar.c() == null) {
            return;
        }
        this.f2736e.e();
    }

    private void d() {
        if (this.f2735b && this.c) {
            c();
        } else {
            f();
        }
    }

    public static <DH extends com.facebook.drawee.c.b> b<DH> e(DH dh, Context context) {
        b<DH> bVar = new b<>(dh);
        bVar.o(context);
        return bVar;
    }

    private void f() {
        if (this.a) {
            this.f.b(DraweeEventTracker.Event.ON_DETACH_CONTROLLER);
            this.a = false;
            if (k()) {
                this.f2736e.b();
            }
        }
    }

    private void r(t tVar) {
        Object objI = i();
        if (objI instanceof s) {
            ((s) objI).g(tVar);
        }
    }

    @Override // com.facebook.drawee.drawable.t
    public void a() {
        if (this.a) {
            return;
        }
        p1.b.d.d.a.D(DraweeEventTracker.class, "%x: Draw requested for a non-attached controller %x. %s", Integer.valueOf(System.identityHashCode(this)), Integer.valueOf(System.identityHashCode(this.f2736e)), toString());
        this.f2735b = true;
        this.c = true;
        d();
    }

    @Override // com.facebook.drawee.drawable.t
    public void b(boolean z) {
        if (this.c == z) {
            return;
        }
        this.f.b(z ? DraweeEventTracker.Event.ON_DRAWABLE_SHOW : DraweeEventTracker.Event.ON_DRAWABLE_HIDE);
        this.c = z;
        d();
    }

    public com.facebook.drawee.c.a g() {
        return this.f2736e;
    }

    public DH h() {
        DH dh = this.d;
        k.g(dh);
        return dh;
    }

    public Drawable i() {
        DH dh = this.d;
        if (dh == null) {
            return null;
        }
        return dh.f();
    }

    public boolean j() {
        return this.d != null;
    }

    public boolean k() {
        com.facebook.drawee.c.a aVar = this.f2736e;
        return aVar != null && aVar.c() == this.d;
    }

    public void l() {
        this.f.b(DraweeEventTracker.Event.ON_HOLDER_ATTACH);
        this.f2735b = true;
        d();
    }

    public void m() {
        this.f.b(DraweeEventTracker.Event.ON_HOLDER_DETACH);
        this.f2735b = false;
        d();
    }

    public boolean n(MotionEvent motionEvent) {
        if (k()) {
            return this.f2736e.a(motionEvent);
        }
        return false;
    }

    public void o(Context context) {
    }

    public void p(com.facebook.drawee.c.a aVar) {
        boolean z = this.a;
        if (z) {
            f();
        }
        if (k()) {
            this.f.b(DraweeEventTracker.Event.ON_CLEAR_OLD_CONTROLLER);
            this.f2736e.f(null);
        }
        this.f2736e = aVar;
        if (aVar != null) {
            this.f.b(DraweeEventTracker.Event.ON_SET_CONTROLLER);
            this.f2736e.f(this.d);
        } else {
            this.f.b(DraweeEventTracker.Event.ON_CLEAR_CONTROLLER);
        }
        if (z) {
            c();
        }
    }

    public void q(DH dh) {
        this.f.b(DraweeEventTracker.Event.ON_SET_HIERARCHY);
        boolean zK = k();
        r(null);
        k.g(dh);
        DH dh2 = dh;
        this.d = dh2;
        Drawable drawableF = dh2.f();
        b(drawableF == null || drawableF.isVisible());
        r(this);
        if (zK) {
            this.f2736e.f(dh);
        }
    }

    public String toString() {
        j.b bVarC = j.c(this);
        bVarC.c("controllerAttached", this.a);
        bVarC.c("holderAttached", this.f2735b);
        bVarC.c("drawableVisible", this.c);
        bVarC.b("events", this.f.toString());
        return bVarC.toString();
    }
}
