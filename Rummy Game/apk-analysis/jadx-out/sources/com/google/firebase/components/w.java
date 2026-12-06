package com.google.firebase.components;

/* JADX INFO: compiled from: Lazy.java */
/* JADX INFO: loaded from: classes2.dex */
public class w<T> implements com.google.firebase.m.b<T> {
    private static final Object c = new Object();
    private volatile Object a = c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.m.b<T> f4462b;

    public w(com.google.firebase.m.b<T> bVar) {
        this.f4462b = bVar;
    }

    @Override // com.google.firebase.m.b
    public T get() {
        T t2 = (T) this.a;
        if (t2 == c) {
            synchronized (this) {
                t2 = (T) this.a;
                if (t2 == c) {
                    t2 = this.f4462b.get();
                    this.a = t2;
                    this.f4462b = null;
                }
            }
        }
        return t2;
    }
}
