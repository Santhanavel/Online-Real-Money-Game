package com.bumptech.glide.request.j;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: compiled from: CustomViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class d<T extends View, Z> implements j<Z> {
    private static final int f = R$id.glide_custom_view_target_tag;
    private final a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final T f2417b;
    private View.OnAttachStateChangeListener c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2418e;

    /* JADX INFO: compiled from: CustomViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f2419e;
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f2420b = new ArrayList();
        boolean c;
        private ViewTreeObserverOnPreDrawListenerC0139a d;

        /* JADX INFO: renamed from: com.bumptech.glide.request.j.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CustomViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0139a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<a> a;

            ViewTreeObserverOnPreDrawListenerC0139a(a aVar) {
                this.a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = this.a.get();
                if (aVar == null) {
                    return true;
                }
                aVar.a();
                return true;
            }
        }

        a(View view) {
            this.a = view;
        }

        private static int c(Context context) {
            if (f2419e == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                com.bumptech.glide.p.j.d(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f2419e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f2419e.intValue();
        }

        private int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.a.getContext());
        }

        private int f() {
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getHeight(), layoutParams != null ? layoutParams.height : 0, paddingTop);
        }

        private int g() {
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            return e(this.a.getWidth(), layoutParams != null ? layoutParams.width : 0, paddingLeft);
        }

        private boolean h(int i) {
            return i > 0 || i == Integer.MIN_VALUE;
        }

        private boolean i(int i, int i2) {
            return h(i) && h(i2);
        }

        private void j(int i, int i2) {
            Iterator it = new ArrayList(this.f2420b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).f(i, i2);
            }
        }

        void a() {
            if (this.f2420b.isEmpty()) {
                return;
            }
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                j(iG, iF);
                b();
            }
        }

        void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.f2420b.clear();
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.f(iG, iF);
                return;
            }
            if (!this.f2420b.contains(iVar)) {
                this.f2420b.add(iVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0139a viewTreeObserverOnPreDrawListenerC0139a = new ViewTreeObserverOnPreDrawListenerC0139a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0139a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0139a);
            }
        }

        void k(i iVar) {
            this.f2420b.remove(iVar);
        }
    }

    public d(T t2) {
        com.bumptech.glide.p.j.d(t2);
        this.f2417b = t2;
        this.a = new a(t2);
    }

    private Object e() {
        return this.f2417b.getTag(f);
    }

    private void i() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || this.f2418e) {
            return;
        }
        this.f2417b.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f2418e = true;
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || !this.f2418e) {
            return;
        }
        this.f2417b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f2418e = false;
    }

    private void m(Object obj) {
        this.f2417b.setTag(f, obj);
    }

    @Override // com.bumptech.glide.request.j.j
    public final void a(i iVar) {
        this.a.k(iVar);
    }

    @Override // com.bumptech.glide.request.j.j
    public final void c(com.bumptech.glide.request.d dVar) {
        m(dVar);
    }

    @Override // com.bumptech.glide.request.j.j
    public final void f(Drawable drawable) {
        i();
        l(drawable);
    }

    @Override // com.bumptech.glide.request.j.j
    public final void g(Drawable drawable) {
        this.a.b();
        k(drawable);
        if (this.d) {
            return;
        }
        j();
    }

    @Override // com.bumptech.glide.request.j.j
    public final com.bumptech.glide.request.d getRequest() {
        Object objE = e();
        if (objE == null) {
            return null;
        }
        if (objE instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objE;
        }
        throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
    }

    @Override // com.bumptech.glide.request.j.j
    public final void h(i iVar) {
        this.a.d(iVar);
    }

    protected abstract void k(Drawable drawable);

    protected void l(Drawable drawable) {
    }

    @Override // com.bumptech.glide.l.m
    public void onDestroy() {
    }

    @Override // com.bumptech.glide.l.m
    public void onStart() {
    }

    @Override // com.bumptech.glide.l.m
    public void onStop() {
    }

    public String toString() {
        return "Target for: " + this.f2417b;
    }
}
