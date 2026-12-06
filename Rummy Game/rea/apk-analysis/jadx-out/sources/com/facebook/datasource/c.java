package com.facebook.datasource;

import p1.b.d.c.n;

/* JADX INFO: compiled from: DataSources.java */
/* JADX INFO: loaded from: classes.dex */
public class c {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: DataSources.java */
    static class a<T> implements n<b<T>> {
        final /* synthetic */ Throwable a;

        a(Throwable th) {
            this.a = th;
        }

        @Override // p1.b.d.c.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b<T> get() {
            return c.b(this.a);
        }
    }

    public static <T> n<b<T>> a(Throwable th) {
        return new a(th);
    }

    public static <T> b<T> b(Throwable th) {
        g gVarW = g.w();
        gVarW.o(th);
        return gVarW;
    }
}
