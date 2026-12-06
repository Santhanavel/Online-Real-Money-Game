package com.th3rdwave.safeareacontext;

import android.annotation.SuppressLint;
import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.facebook.react.views.view.ReactViewGroup;

/* JADX INFO: loaded from: classes3.dex */
@SuppressLint({"ViewConstructor"})
public class SafeAreaProvider extends ReactViewGroup implements ViewTreeObserver.OnPreDrawListener {
    private a a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.th3rdwave.safeareacontext.a f5325b;
    private c c;

    public interface a {
        void a(SafeAreaProvider safeAreaProvider, com.th3rdwave.safeareacontext.a aVar, c cVar);
    }

    public SafeAreaProvider(Context context) {
        super(context);
    }

    private void a() {
        com.th3rdwave.safeareacontext.a aVarC = e.c(this);
        c cVarA = e.a((ViewGroup) getRootView(), this);
        if (aVarC == null || cVarA == null) {
            return;
        }
        com.th3rdwave.safeareacontext.a aVar = this.f5325b;
        if (aVar == null || this.c == null || !aVar.a(aVarC) || !this.c.a(cVarA)) {
            a aVar2 = this.a;
            com.facebook.infer.annotation.a.c(aVar2);
            aVar2.a(this, aVarC, cVarA);
            this.f5325b = aVarC;
            this.c = cVarA;
        }
    }

    @Override // com.facebook.react.views.view.ReactViewGroup, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        getViewTreeObserver().addOnPreDrawListener(this);
        a();
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewTreeObserver().removeOnPreDrawListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        a();
        return true;
    }

    public void setOnInsetsChangeListener(a aVar) {
        this.a = aVar;
    }
}
