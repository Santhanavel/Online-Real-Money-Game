package com.bumptech.glide.request.k;

import com.bumptech.glide.load.DataSource;

/* JADX INFO: compiled from: NoTransition.java */
/* JADX INFO: loaded from: classes.dex */
public class a<R> implements b<R> {
    static final a<?> a = new a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final c<?> f2426b = new C0141a();

    /* JADX INFO: renamed from: com.bumptech.glide.request.k.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NoTransition.java */
    public static class C0141a<R> implements c<R> {
        @Override // com.bumptech.glide.request.k.c
        public b<R> a(DataSource dataSource, boolean z) {
            return a.a;
        }
    }

    public static <R> c<R> b() {
        return (c<R>) f2426b;
    }

    @Override // com.bumptech.glide.request.k.b
    public boolean a(Object obj, b.a aVar) {
        return false;
    }
}
