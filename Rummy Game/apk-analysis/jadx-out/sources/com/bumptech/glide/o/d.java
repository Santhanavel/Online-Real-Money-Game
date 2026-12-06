package com.bumptech.glide.o;

import com.bumptech.glide.p.j;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ObjectKey.java */
/* JADX INFO: loaded from: classes.dex */
public final class d implements com.bumptech.glide.load.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f2395b;

    public d(Object obj) {
        j.d(obj);
        this.f2395b = obj;
    }

    @Override // com.bumptech.glide.load.c
    public void a(MessageDigest messageDigest) {
        messageDigest.update(this.f2395b.toString().getBytes(com.bumptech.glide.load.c.a));
    }

    @Override // com.bumptech.glide.load.c
    public boolean equals(Object obj) {
        if (obj instanceof d) {
            return this.f2395b.equals(((d) obj).f2395b);
        }
        return false;
    }

    @Override // com.bumptech.glide.load.c
    public int hashCode() {
        return this.f2395b.hashCode();
    }

    public String toString() {
        return "ObjectKey{object=" + this.f2395b + '}';
    }
}
