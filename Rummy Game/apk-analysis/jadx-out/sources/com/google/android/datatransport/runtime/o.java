package com.google.android.datatransport.runtime;

import com.google.auto.value.AutoValue;

/* JADX INFO: compiled from: SendRequest.java */
/* JADX INFO: loaded from: classes2.dex */
@AutoValue
abstract class o {

    /* JADX INFO: compiled from: SendRequest.java */
    @AutoValue.Builder
    public static abstract class a {
        public abstract o a();

        abstract a b(com.google.android.datatransport.b bVar);

        abstract a c(com.google.android.datatransport.c<?> cVar);

        abstract a d(com.google.android.datatransport.d<?, byte[]> dVar);

        public abstract a e(p pVar);

        public abstract a f(String str);
    }

    o() {
    }

    public static a a() {
        return new d.b();
    }

    public abstract com.google.android.datatransport.b b();

    abstract com.google.android.datatransport.c<?> c();

    public byte[] d() {
        return e().apply(c().b());
    }

    abstract com.google.android.datatransport.d<?, byte[]> e();

    public abstract p f();

    public abstract String g();
}
