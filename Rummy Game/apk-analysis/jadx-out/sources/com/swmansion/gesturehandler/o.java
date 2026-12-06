package com.swmansion.gesturehandler;

import android.os.SystemClock;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewConfiguration;
import android.view.ViewGroup;
import com.facebook.react.views.textinput.ReactEditText;

/* JADX INFO: compiled from: NativeViewGestureHandler.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class o extends GestureHandler<o> {
    public static final b O = new b(null);
    private static final a P = new a();
    private boolean L;
    private boolean M;
    private d N = P;

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    public static final class a implements d {
        a() {
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean a() {
            return d.a.d(this);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean b(GestureHandler<?> gestureHandler) {
            return d.a.e(this, gestureHandler);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean c() {
            return d.a.b(this);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean d() {
            return d.a.f(this);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public void e(MotionEvent motionEvent) {
            d.a.c(this, motionEvent);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public void f(MotionEvent motionEvent) {
            d.a.a(this, motionEvent);
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    public static final class b {
        private b() {
        }

        public /* synthetic */ b(kotlin.u.d.g gVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final boolean b(View view, MotionEvent motionEvent) {
            return (view instanceof ViewGroup) && ((ViewGroup) view).onInterceptTouchEvent(motionEvent);
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    private static final class c implements d {
        private final o a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final ReactEditText f5233b;
        private float c;
        private float d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f5234e;

        public c(o oVar, ReactEditText reactEditText) {
            kotlin.u.d.l.e(oVar, "handler");
            kotlin.u.d.l.e(reactEditText, "editText");
            this.a = oVar;
            this.f5233b = reactEditText;
            ViewConfiguration viewConfiguration = ViewConfiguration.get(reactEditText.getContext());
            this.f5234e = viewConfiguration.getScaledTouchSlop() * viewConfiguration.getScaledTouchSlop();
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean a() {
            return true;
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean b(GestureHandler<?> gestureHandler) {
            kotlin.u.d.l.e(gestureHandler, "handler");
            return gestureHandler.O() > 0 && !(gestureHandler instanceof o);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean c() {
            return d.a.b(this);
        }

        @Override // com.swmansion.gesturehandler.o.d
        public boolean d() {
            return true;
        }

        @Override // com.swmansion.gesturehandler.o.d
        public void e(MotionEvent motionEvent) {
            kotlin.u.d.l.e(motionEvent, "event");
            this.a.i();
            this.f5233b.onTouchEvent(motionEvent);
            this.c = motionEvent.getX();
            this.d = motionEvent.getY();
        }

        @Override // com.swmansion.gesturehandler.o.d
        public void f(MotionEvent motionEvent) {
            kotlin.u.d.l.e(motionEvent, "event");
            if (((motionEvent.getX() - this.c) * (motionEvent.getX() - this.c)) + ((motionEvent.getY() - this.d) * (motionEvent.getY() - this.d)) < this.f5234e) {
                this.f5233b.requestFocusFromJS();
            }
        }
    }

    /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
    public interface d {

        /* JADX INFO: compiled from: NativeViewGestureHandler.kt */
        public static final class a {
            public static void a(d dVar, MotionEvent motionEvent) {
                kotlin.u.d.l.e(dVar, "this");
                kotlin.u.d.l.e(motionEvent, "event");
            }

            public static boolean b(d dVar) {
                kotlin.u.d.l.e(dVar, "this");
                return true;
            }

            public static void c(d dVar, MotionEvent motionEvent) {
                kotlin.u.d.l.e(dVar, "this");
                kotlin.u.d.l.e(motionEvent, "event");
            }

            public static boolean d(d dVar) {
                kotlin.u.d.l.e(dVar, "this");
                return false;
            }

            public static boolean e(d dVar, GestureHandler<?> gestureHandler) {
                kotlin.u.d.l.e(dVar, "this");
                kotlin.u.d.l.e(gestureHandler, "handler");
                return false;
            }

            public static boolean f(d dVar) {
                kotlin.u.d.l.e(dVar, "this");
                return false;
            }
        }

        boolean a();

        boolean b(GestureHandler<?> gestureHandler);

        boolean c();

        boolean d();

        void e(MotionEvent motionEvent);

        void f(MotionEvent motionEvent);
    }

    public o() {
        y0(true);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public boolean B0(GestureHandler<?> gestureHandler) {
        kotlin.u.d.l.e(gestureHandler, "handler");
        return !this.M;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public boolean C0(GestureHandler<?> gestureHandler) {
        kotlin.u.d.l.e(gestureHandler, "handler");
        if (super.C0(gestureHandler) || this.N.b(gestureHandler)) {
            return true;
        }
        if ((gestureHandler instanceof o) && gestureHandler.N() == 4 && ((o) gestureHandler).M) {
            return false;
        }
        boolean z = !this.M;
        return !(N() == 4 && gestureHandler.N() == 4 && z) && N() == 4 && z && (!this.N.a() || gestureHandler.O() > 0);
    }

    public final o J0(boolean z) {
        this.M = z;
        return this;
    }

    public final o K0(boolean z) {
        this.L = z;
        return this;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void d0() {
        long jUptimeMillis = SystemClock.uptimeMillis();
        MotionEvent motionEventObtain = MotionEvent.obtain(jUptimeMillis, jUptimeMillis, 3, 0.0f, 0.0f, 0);
        motionEventObtain.setAction(3);
        View viewR = R();
        kotlin.u.d.l.c(viewR);
        viewR.onTouchEvent(motionEventObtain);
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void e0(MotionEvent motionEvent) {
        kotlin.u.d.l.e(motionEvent, "event");
        View viewR = R();
        kotlin.u.d.l.c(viewR);
        if (motionEvent.getActionMasked() == 1) {
            viewR.onTouchEvent(motionEvent);
            if ((N() == 0 || N() == 2) && viewR.isPressed()) {
                i();
            }
            z();
            this.N.f(motionEvent);
            return;
        }
        if (N() != 0 && N() != 2) {
            if (N() == 4) {
                viewR.onTouchEvent(motionEvent);
                return;
            }
            return;
        }
        if (this.L) {
            O.b(viewR, motionEvent);
            viewR.onTouchEvent(motionEvent);
            i();
        } else if (O.b(viewR, motionEvent)) {
            viewR.onTouchEvent(motionEvent);
            i();
        } else if (this.N.d()) {
            this.N.e(motionEvent);
        } else if (N() != 2) {
            if (this.N.c()) {
                n();
            } else {
                o();
            }
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void f0() {
        KeyEvent.Callback callbackR = R();
        if (callbackR instanceof d) {
            this.N = (d) callbackR;
        } else if (callbackR instanceof ReactEditText) {
            this.N = new c(this, (ReactEditText) callbackR);
        }
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    protected void g0() {
        this.N = P;
    }

    @Override // com.swmansion.gesturehandler.GestureHandler
    public void k0() {
        super.k0();
        this.L = false;
        this.M = false;
    }
}
