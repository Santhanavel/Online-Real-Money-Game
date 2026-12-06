package com.th3rdwave.safeareacontext;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.Log;
import android.view.View;
import android.view.ViewParent;
import android.view.ViewTreeObserver;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.uimanager.UIManagerModule;
import com.facebook.react.views.view.ReactViewGroup;
import java.util.EnumSet;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: SafeAreaView.java */
/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class f extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {
    private SafeAreaViewMode a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.th3rdwave.safeareacontext.a f5329b;
    private EnumSet<SafeAreaViewEdges> c;
    private View d;

    /* JADX INFO: compiled from: SafeAreaView.java */
    class a implements Runnable {
        final /* synthetic */ AtomicBoolean a;

        a(AtomicBoolean atomicBoolean) {
            this.a = atomicBoolean;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this.a) {
                if (this.a.compareAndSet(false, true)) {
                    this.a.notify();
                }
            }
        }
    }

    public f(Context context) {
        super(context);
        this.a = SafeAreaViewMode.PADDING;
    }

    /* JADX WARN: Multi-variable type inference failed */
    private View a() {
        for (ViewParent parent = getParent(); parent != 0; parent = parent.getParent()) {
            if (parent instanceof SafeAreaProvider) {
                return (View) parent;
            }
        }
        return this;
    }

    private static ReactContext b(View view) {
        Context context = view.getContext();
        if (!(context instanceof ReactContext) && (context instanceof ContextWrapper)) {
            context = ((ContextWrapper) context).getBaseContext();
        }
        return (ReactContext) context;
    }

    private boolean c() {
        com.th3rdwave.safeareacontext.a aVarC;
        com.th3rdwave.safeareacontext.a aVar;
        View view = this.d;
        if (view == null || (aVarC = e.c(view)) == null || ((aVar = this.f5329b) != null && aVar.a(aVarC))) {
            return false;
        }
        this.f5329b = aVarC;
        d();
        return true;
    }

    private void d() {
        if (this.f5329b != null) {
            EnumSet<SafeAreaViewEdges> enumSetAllOf = this.c;
            if (enumSetAllOf == null) {
                enumSetAllOf = EnumSet.allOf(SafeAreaViewEdges.class);
            }
            g gVar = new g(this.f5329b, this.a, enumSetAllOf);
            UIManagerModule uIManagerModule = (UIManagerModule) b(this).getNativeModule(UIManagerModule.class);
            if (uIManagerModule != null) {
                uIManagerModule.setViewLocalData(getId(), gVar);
                e();
            }
        }
    }

    private void e() {
        AtomicBoolean atomicBoolean = new AtomicBoolean(false);
        long jNanoTime = System.nanoTime();
        b(this).runOnNativeModulesQueueThread(new a(atomicBoolean));
        synchronized (atomicBoolean) {
            long jNanoTime2 = 0;
            while (!atomicBoolean.get() && jNanoTime2 < 500000000) {
                try {
                    atomicBoolean.wait(500L);
                } catch (InterruptedException unused) {
                    atomicBoolean.set(true);
                }
                jNanoTime2 += System.nanoTime() - jNanoTime;
            }
            if (jNanoTime2 >= 500000000) {
                Log.w("SafeAreaView", "Timed out waiting for layout.");
            }
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        View viewA = a();
        this.d = viewA;
        viewA.getViewTreeObserver().addOnPreDrawListener(this);
        c();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        View view = this.d;
        if (view != null) {
            view.getViewTreeObserver().removeOnPreDrawListener(this);
        }
        this.d = null;
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        boolean zC = c();
        if (zC) {
            requestLayout();
        }
        return !zC;
    }

    public void setEdges(EnumSet<SafeAreaViewEdges> enumSet) {
        this.c = enumSet;
        d();
    }

    public void setMode(SafeAreaViewMode safeAreaViewMode) {
        this.a = safeAreaViewMode;
        d();
    }
}
