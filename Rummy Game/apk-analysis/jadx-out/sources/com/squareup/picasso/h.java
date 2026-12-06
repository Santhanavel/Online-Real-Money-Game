package com.squareup.picasso;

import android.view.ViewTreeObserver;
import android.widget.ImageView;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: DeferredRequestCreator.java */
/* JADX INFO: loaded from: classes3.dex */
class h implements ViewTreeObserver.OnPreDrawListener {
    final s a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final WeakReference<ImageView> f5203b;
    e c;

    h(s sVar, ImageView imageView, e eVar) {
        this.a = sVar;
        this.f5203b = new WeakReference<>(imageView);
        this.c = eVar;
        imageView.getViewTreeObserver().addOnPreDrawListener(this);
    }

    void a() {
        this.c = null;
        ImageView imageView = this.f5203b.get();
        if (imageView == null) {
            return;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnPreDrawListener(this);
        }
    }

    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    public boolean onPreDraw() {
        ImageView imageView = this.f5203b.get();
        if (imageView == null) {
            return true;
        }
        ViewTreeObserver viewTreeObserver = imageView.getViewTreeObserver();
        if (!viewTreeObserver.isAlive()) {
            return true;
        }
        int width = imageView.getWidth();
        int height = imageView.getHeight();
        if (width > 0 && height > 0) {
            viewTreeObserver.removeOnPreDrawListener(this);
            s sVar = this.a;
            sVar.f();
            sVar.e(width, height);
            sVar.c(imageView, this.c);
        }
        return true;
    }
}
