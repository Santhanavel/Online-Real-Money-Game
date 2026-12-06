package com.google.firebase.l;

import com.google.firebase.components.z;

/* JADX INFO: compiled from: Event.java */
/* JADX INFO: loaded from: classes2.dex */
public class a<T> {
    private final Class<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final T f4744b;

    public a(Class<T> cls, T t2) {
        z.b(cls);
        this.a = cls;
        z.b(t2);
        this.f4744b = t2;
    }

    public T a() {
        return this.f4744b;
    }

    public Class<T> b() {
        return this.a;
    }

    public String toString() {
        return String.format("Event{type: %s, payload: %s}", this.a, this.f4744b);
    }
}
