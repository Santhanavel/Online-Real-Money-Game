package com.bumptech.glide.load.engine;

import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class d implements com.bumptech.glide.load.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.bumptech.glide.load.c f2253b;
    private final com.bumptech.glide.load.c c;

    d(com.bumptech.glide.load.c cVar, com.bumptech.glide.load.c cVar2) {
        this.f2253b = cVar;
        this.c = cVar2;
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        this.f2253b.a(messageDigest);
        this.c.a(messageDigest);
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        return this.f2253b.equals(dVar.f2253b) && this.c.equals(dVar.c);
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return (this.f2253b.hashCode() * 31) + this.c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f2253b + ", signature=" + this.c + '}';
    }
}
