package com.bumptech.glide.load.k;

import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.p.j;

/* JADX INFO: compiled from: SimpleResource.java */
/* JADX INFO: loaded from: classes.dex */
public class b<T> implements t<T> {
    protected final T a;

    public b(T t2) {
        j.d(t2);
        this.a = t2;
    }

    @Override // com.bumptech.glide.load.engine.t
    public final int b() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<T> c() {
        return (Class<T>) this.a.getClass();
    }

    @Override // com.bumptech.glide.load.engine.t
    public final T get() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
    }
}
