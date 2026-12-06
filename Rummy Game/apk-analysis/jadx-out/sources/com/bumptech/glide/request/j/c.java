package com.bumptech.glide.request.j;

import android.graphics.drawable.Drawable;
import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: CustomTarget.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class c<T> implements j<T> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f2416b;
    private com.bumptech.glide.request.d c;

    public c() {
        this(RecyclerView.UNDEFINED_DURATION, RecyclerView.UNDEFINED_DURATION);
    }

    @Override // com.bumptech.glide.request.j.j
    public final void a(i iVar) {
    }

    @Override // com.bumptech.glide.request.j.j
    public final void c(com.bumptech.glide.request.d dVar) {
        this.c = dVar;
    }

    @Override // com.bumptech.glide.request.j.j
    public void d(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.j.j
    public void f(Drawable drawable) {
    }

    @Override // com.bumptech.glide.request.j.j
    public final com.bumptech.glide.request.d getRequest() {
        return this.c;
    }

    @Override // com.bumptech.glide.request.j.j
    public final void h(i iVar) {
        iVar.f(this.a, this.f2416b);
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

    public c(int i, int i2) {
        if (com.bumptech.glide.p.k.t(i, i2)) {
            this.a = i;
            this.f2416b = i2;
            return;
        }
        throw new IllegalArgumentException("Width and height must both be > 0 or Target#SIZE_ORIGINAL, but given width: " + i + " and height: " + i2);
    }
}
