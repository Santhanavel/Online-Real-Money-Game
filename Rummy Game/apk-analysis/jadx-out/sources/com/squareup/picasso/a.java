package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import java.lang.ref.ReferenceQueue;
import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: Action.java */
/* JADX INFO: loaded from: classes3.dex */
abstract class a<T> {
    final Picasso a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final r f5193b;
    final WeakReference<T> c;
    final boolean d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final int f5194e;
    final int f;
    final int g;
    final Drawable h;
    final String i;
    final Object j;
    boolean k;
    boolean l;

    /* JADX INFO: renamed from: com.squareup.picasso.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Action.java */
    static class C0301a<M> extends WeakReference<M> {
        final a a;

        public C0301a(a aVar, M m, ReferenceQueue<? super M> referenceQueue) {
            super(m, referenceQueue);
            this.a = aVar;
        }
    }

    a(Picasso picasso, T t2, r rVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, boolean z) {
        this.a = picasso;
        this.f5193b = rVar;
        this.c = t2 == null ? null : new C0301a(this, t2, picasso.k);
        this.f5194e = i;
        this.f = i2;
        this.d = z;
        this.g = i3;
        this.h = drawable;
        this.i = str;
        this.j = obj == null ? this : obj;
    }

    void a() {
        this.l = true;
    }

    abstract void b(Bitmap bitmap, Picasso.LoadedFrom loadedFrom);

    abstract void c();

    String d() {
        return this.i;
    }

    int e() {
        return this.f5194e;
    }

    int f() {
        return this.f;
    }

    Picasso g() {
        return this.a;
    }

    Picasso.Priority h() {
        return this.f5193b.r;
    }

    r i() {
        return this.f5193b;
    }

    Object j() {
        return this.j;
    }

    T k() {
        WeakReference<T> weakReference = this.c;
        if (weakReference == null) {
            return null;
        }
        return weakReference.get();
    }

    boolean l() {
        return this.l;
    }

    boolean m() {
        return this.k;
    }
}
