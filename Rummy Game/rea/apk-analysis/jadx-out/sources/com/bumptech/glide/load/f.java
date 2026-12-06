package com.bumptech.glide.load;

import java.security.MessageDigest;

/* JADX INFO: compiled from: Options.java */
/* JADX INFO: loaded from: classes.dex */
public final class f implements c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u.b.a<e<?>, Object> f2313b = new com.bumptech.glide.p.b();

    /* JADX WARN: Multi-variable type inference failed */
    private static <T> void f(e<T> eVar, Object obj, MessageDigest messageDigest) {
        eVar.g(obj, messageDigest);
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        for (int i = 0; i < this.f2313b.size(); i++) {
            f(this.f2313b.i(i), this.f2313b.m(i), messageDigest);
        }
    }

    public <T> T c(e<T> eVar) {
        return this.f2313b.containsKey(eVar) ? (T) this.f2313b.get(eVar) : eVar.c();
    }

    public void d(f fVar) {
        this.f2313b.j(fVar.f2313b);
    }

    public <T> f e(e<T> eVar, T t2) {
        this.f2313b.put(eVar, t2);
        return this;
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof f) {
            return this.f2313b.equals(((f) obj).f2313b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f2313b.hashCode();
    }

    public String toString() {
        return "Options{values=" + this.f2313b + '}';
    }
}
