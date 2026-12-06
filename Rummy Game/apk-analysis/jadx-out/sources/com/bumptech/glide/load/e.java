package com.bumptech.glide.load;

import com.bumptech.glide.p.j;
import java.security.MessageDigest;

/* JADX INFO: compiled from: Option.java */
/* JADX INFO: loaded from: classes.dex */
public final class e<T> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final b<Object> f2230e = new a();
    private final T a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b<T> f2231b;
    private final String c;
    private volatile byte[] d;

    /* JADX INFO: compiled from: Option.java */
    class a implements b<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.e.b
        public void a(byte[] bArr, Object obj, MessageDigest messageDigest) {
        }
    }

    /* JADX INFO: compiled from: Option.java */
    public interface b<T> {
        void a(byte[] bArr, T t2, MessageDigest messageDigest);
    }

    private e(String str, T t2, b<T> bVar) {
        j.b(str);
        this.c = str;
        this.a = t2;
        j.d(bVar);
        this.f2231b = bVar;
    }

    public static <T> e<T> a(String str, T t2, b<T> bVar) {
        return new e<>(str, t2, bVar);
    }

    private static <T> b<T> b() {
        return (b<T>) f2230e;
    }

    private byte[] d() {
        if (this.d == null) {
            this.d = this.c.getBytes(c.a);
        }
        return this.d;
    }

    public static <T> e<T> e(String str) {
        return new e<>(str, null, b());
    }

    public static <T> e<T> f(String str, T t2) {
        return new e<>(str, t2, b());
    }

    public T c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj instanceof e) {
            return this.c.equals(((e) obj).c);
        }
        return false;
    }

    public void g(T t2, MessageDigest messageDigest) {
        this.f2231b.a(d(), t2, messageDigest);
    }

    public int hashCode() {
        return this.c.hashCode();
    }

    public String toString() {
        return "Option{key='" + this.c + "'}";
    }
}
