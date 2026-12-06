package com.facebook.react.uimanager.layoutanimation;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import com.facebook.react.bridge.Callback;
import com.facebook.react.bridge.ReadableMap;
import com.facebook.react.bridge.UiThreadUtil;

/* JADX INFO: compiled from: LayoutAnimationController.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {
    private static Handler h;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3158e;
    private Runnable g;
    private final com.facebook.react.uimanager.layoutanimation.a a = new e();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.react.uimanager.layoutanimation.a f3157b = new h();
    private final com.facebook.react.uimanager.layoutanimation.a c = new f();
    private final SparseArray<g> d = new SparseArray<>(0);
    private long f = -1;

    /* JADX INFO: compiled from: LayoutAnimationController.java */
    class a implements Runnable {
        final /* synthetic */ Callback a;

        a(c cVar, Callback callback) {
            this.a = callback;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.invoke(Boolean.TRUE);
        }
    }

    /* JADX INFO: compiled from: LayoutAnimationController.java */
    class b implements Animation.AnimationListener {
        final /* synthetic */ int a;

        b(int i) {
            this.a = i;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            c.this.d.remove(this.a);
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            c.this.d.put(this.a, (g) animation);
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.uimanager.layoutanimation.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: LayoutAnimationController.java */
    class AnimationAnimationListenerC0200c implements Animation.AnimationListener {
        final /* synthetic */ d a;

        AnimationAnimationListenerC0200c(c cVar, d dVar) {
            this.a = dVar;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            this.a.a();
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    private void d(View view) {
        view.setClickable(false);
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                d(viewGroup.getChildAt(i));
            }
        }
    }

    private void g(long j) {
        if (h == null) {
            h = new Handler(Looper.getMainLooper());
        }
        Runnable runnable = this.g;
        if (runnable != null) {
            h.removeCallbacks(runnable);
            h.postDelayed(this.g, j);
        }
    }

    public void b(View view, int i, int i2, int i3, int i4) {
        UiThreadUtil.assertOnUiThread();
        int id = view.getId();
        g gVar = this.d.get(id);
        if (gVar != null) {
            gVar.a(i, i2, i3, i4);
            return;
        }
        Animation animationA = ((view.getWidth() == 0 || view.getHeight() == 0) ? this.a : this.f3157b).a(view, i, i2, i3, i4);
        if (animationA instanceof g) {
            animationA.setAnimationListener(new b(id));
        } else {
            view.layout(i, i2, i3 + i, i4 + i2);
        }
        if (animationA != null) {
            long duration = animationA.getDuration();
            if (duration > this.f) {
                this.f = duration;
                g(duration);
            }
            view.startAnimation(animationA);
        }
    }

    public void c(View view, d dVar) {
        UiThreadUtil.assertOnUiThread();
        Animation animationA = this.c.a(view, view.getLeft(), view.getTop(), view.getWidth(), view.getHeight());
        if (animationA == null) {
            dVar.a();
            return;
        }
        d(view);
        animationA.setAnimationListener(new AnimationAnimationListenerC0200c(this, dVar));
        long duration = animationA.getDuration();
        if (duration > this.f) {
            g(duration);
            this.f = duration;
        }
        view.startAnimation(animationA);
    }

    public void e(ReadableMap readableMap, Callback callback) {
        if (readableMap == null) {
            f();
            return;
        }
        this.f3158e = false;
        int i = readableMap.hasKey("duration") ? readableMap.getInt("duration") : 0;
        if (readableMap.hasKey(LayoutAnimationType.toString(LayoutAnimationType.CREATE))) {
            this.a.d(readableMap.getMap(LayoutAnimationType.toString(LayoutAnimationType.CREATE)), i);
            this.f3158e = true;
        }
        if (readableMap.hasKey(LayoutAnimationType.toString(LayoutAnimationType.UPDATE))) {
            this.f3157b.d(readableMap.getMap(LayoutAnimationType.toString(LayoutAnimationType.UPDATE)), i);
            this.f3158e = true;
        }
        if (readableMap.hasKey(LayoutAnimationType.toString(LayoutAnimationType.DELETE))) {
            this.c.d(readableMap.getMap(LayoutAnimationType.toString(LayoutAnimationType.DELETE)), i);
            this.f3158e = true;
        }
        if (!this.f3158e || callback == null) {
            return;
        }
        this.g = new a(this, callback);
    }

    public void f() {
        this.a.f();
        this.f3157b.f();
        this.c.f();
        this.g = null;
        this.f3158e = false;
        this.f = -1L;
    }

    public boolean h(View view) {
        if (view == null) {
            return false;
        }
        return (this.f3158e && view.getParent() != null) || this.d.get(view.getId()) != null;
    }
}
