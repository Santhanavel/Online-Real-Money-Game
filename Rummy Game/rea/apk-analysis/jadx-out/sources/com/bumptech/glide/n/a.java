package com.bumptech.glide.n;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: EncoderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private final List<C0136a<?>> a = new ArrayList();

    /* JADX INFO: renamed from: com.bumptech.glide.n.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: EncoderRegistry.java */
    private static final class C0136a<T> {
        private final Class<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final com.bumptech.glide.load.a<T> f2387b;

        C0136a(Class<T> cls, com.bumptech.glide.load.a<T> aVar) {
            this.a = cls;
            this.f2387b = aVar;
        }

        boolean a(Class<?> cls) {
            return this.a.isAssignableFrom(cls);
        }
    }

    public synchronized <T> void a(Class<T> cls, com.bumptech.glide.load.a<T> aVar) {
        this.a.add(new C0136a<>(cls, aVar));
    }

    public synchronized <T> com.bumptech.glide.load.a<T> b(Class<T> cls) {
        for (C0136a<?> c0136a : this.a) {
            if (c0136a.a(cls)) {
                return (com.bumptech.glide.load.a<T>) c0136a.f2387b;
            }
        }
        return null;
    }
}
