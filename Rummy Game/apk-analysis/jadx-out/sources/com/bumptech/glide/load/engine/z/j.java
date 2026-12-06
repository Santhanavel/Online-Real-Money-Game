package com.bumptech.glide.load.engine.z;

import com.bumptech.glide.p.k;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

/* JADX INFO: compiled from: SafeKeyGenerator.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    private final com.bumptech.glide.p.g<com.bumptech.glide.load.c, String> a = new com.bumptech.glide.p.g<>(1000);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final androidx.core.util.e<b> f2311b = com.bumptech.glide.p.l.a.d(10, new a(this));

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    class a implements com.bumptech.glide.p.l.a.d<b> {
        a(j jVar) {
        }

        @Override // com.bumptech.glide.p.l.a.d
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public b create() {
            try {
                return new b(MessageDigest.getInstance("SHA-256"));
            } catch (NoSuchAlgorithmException e2) {
                throw new RuntimeException(e2);
            }
        }
    }

    /* JADX INFO: compiled from: SafeKeyGenerator.java */
    private static final class b implements com.bumptech.glide.p.l.a.f {
        final MessageDigest a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.bumptech.glide.p.l.c f2312b = com.bumptech.glide.p.l.c.a();

        b(MessageDigest messageDigest) {
            this.a = messageDigest;
        }

        @Override // com.bumptech.glide.p.l.a.f
        public com.bumptech.glide.p.l.c e() {
            return this.f2312b;
        }
    }

    private String a(com.bumptech.glide.load.c cVar) {
        b bVarB = this.f2311b.b();
        com.bumptech.glide.p.j.d(bVarB);
        b bVar = bVarB;
        try {
            cVar.a(bVar.a);
            return k.w(bVar.a.digest());
        } finally {
            this.f2311b.a(bVar);
        }
    }

    public String b(com.bumptech.glide.load.c cVar) {
        String strG;
        synchronized (this.a) {
            strG = this.a.g(cVar);
        }
        if (strG == null) {
            strG = a(cVar);
        }
        synchronized (this.a) {
            this.a.k(cVar, strG);
        }
        return strG;
    }
}
