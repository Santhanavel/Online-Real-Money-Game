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

/* JADX INFO: compiled from: ViewTarget.java */
/* JADX INFO: loaded from: classes.dex */
@Deprecated
public abstract class k<T extends View, Z> extends com.bumptech.glide.request.j.a<Z> {
    private static int f = R$id.glide_custom_view_target_tag;
    protected final T a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2422b;
    private View.OnAttachStateChangeListener c;
    private boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f2423e;

    /* JADX INFO: compiled from: ViewTarget.java */
    static final class a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        static Integer f2424e;
        private final View a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final List<i> f2425b = new ArrayList();
        boolean c;
        private ViewTreeObserverOnPreDrawListenerC0140a d;

        /* JADX INFO: renamed from: com.bumptech.glide.request.j.k$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: ViewTarget.java */
        private static final class ViewTreeObserverOnPreDrawListenerC0140a implements ViewTreeObserver.OnPreDrawListener {
            private final WeakReference<a> a;

            ViewTreeObserverOnPreDrawListenerC0140a(a aVar) {
                this.a = new WeakReference<>(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("ViewTarget", 2)) {
                    Log.v("ViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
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
            if (f2424e == null) {
                WindowManager windowManager = (WindowManager) context.getSystemService("window");
                com.bumptech.glide.p.j.d(windowManager);
                Display defaultDisplay = windowManager.getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                f2424e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return f2424e.intValue();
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
            if (Log.isLoggable("ViewTarget", 4)) {
                Log.i("ViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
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
            Iterator it = new ArrayList(this.f2425b).iterator();
            while (it.hasNext()) {
                ((i) it.next()).f(i, i2);
            }
        }

        void a() {
            if (this.f2425b.isEmpty()) {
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
            this.f2425b.clear();
        }

        void d(i iVar) {
            int iG = g();
            int iF = f();
            if (i(iG, iF)) {
                iVar.f(iG, iF);
                return;
            }
            if (!this.f2425b.contains(iVar)) {
                this.f2425b.add(iVar);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserverOnPreDrawListenerC0140a viewTreeObserverOnPreDrawListenerC0140a = new ViewTreeObserverOnPreDrawListenerC0140a(this);
                this.d = viewTreeObserverOnPreDrawListenerC0140a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserverOnPreDrawListenerC0140a);
            }
        }

        void k(i iVar) {
            this.f2425b.remove(iVar);
        }
    }

    public k(T t2) {
        com.bumptech.glide.p.j.d(t2);
        this.a = t2;
        this.f2422b = new a(t2);
    }

    private Object e() {
        return this.a.getTag(f);
    }

    private void j() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || this.f2423e) {
            return;
        }
        this.a.addOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f2423e = true;
    }

    private void k() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener == null || !this.f2423e) {
            return;
        }
        this.a.removeOnAttachStateChangeListener(onAttachStateChangeListener);
        this.f2423e = false;
    }

    private void l(Object obj) {
        this.a.setTag(f, obj);
    }

    @Override // com.bumptech.glide.request.j.j
    public void a(i iVar) {
        this.f2422b.k(iVar);
    }

    @Override // com.bumptech.glide.request.j.j
    public void c(com.bumptech.glide.request.d dVar) {
        l(dVar);
    }

    @Override // com.bumptech.glide.request.j.a, com.bumptech.glide.request.j.j
    public void f(Drawable drawable) {
        super.f(drawable);
        j();
    }

    @Override // com.bumptech.glide.request.j.a, com.bumptech.glide.request.j.j
    public void g(Drawable drawable) {
        super.g(drawable);
        this.f2422b.b();
        if (this.d) {
            return;
        }
        k();
    }

    @Override // com.bumptech.glide.request.j.j
    public com.bumptech.glide.request.d getRequest() {
        Object objE = e();
        if (objE == null) {
            return null;
        }
        if (objE instanceof com.bumptech.glide.request.d) {
            return (com.bumptech.glide.request.d) objE;
        }
        throw new IllegalArgumentException("You must not call setTag() on a view Glide is targeting");
    }

    @Override // com.bumptech.glide.request.j.j
    public void h(i iVar) {
        this.f2422b.d(iVar);
    }

    public T i() {
        return this.a;
    }

    public String toString() {
        return "Target for: " + this.a;
    }
}
