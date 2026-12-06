package com.nimbusds.jose.jwk;

import java.io.Serializable;
import java.security.spec.ECParameterSpec;

/* JADX INFO: compiled from: Curve.java */
/* JADX INFO: loaded from: classes2.dex */
public final class a implements Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5083b = new a("P-256", "secp256r1", "1.2.840.10045.3.1.7");
    public static final a c = new a("P-384", "secp384r1", "1.3.132.0.34");
    public static final a d = new a("P-521", "secp521r1", "1.3.132.0.35");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final a f5084e = new a("Ed25519", "Ed25519", null);
    public static final a f = new a("Ed448", "Ed448", null);
    public static final a g = new a("X25519", "X25519", null);
    public static final a h = new a("X448", "X448", null);
    private final String a;

    public a(String str) {
        this(str, null, null);
    }

    public static a b(String str) {
        if (str == null || str.trim().isEmpty()) {
            throw new IllegalArgumentException("The cryptographic curve string must not be null or empty");
        }
        if (str.equals(f5083b.a())) {
            return f5083b;
        }
        if (str.equals(c.a())) {
            return c;
        }
        if (str.equals(d.a())) {
            return d;
        }
        if (str.equals(f5084e.a())) {
            return f5084e;
        }
        if (str.equals(f.a())) {
            return f;
        }
        if (str.equals(g.a())) {
            return g;
        }
        return str.equals(h.a()) ? h : new a(str);
    }

    public String a() {
        return this.a;
    }

    public ECParameterSpec c() {
        return c.a(this);
    }

    public boolean equals(Object obj) {
        return (obj instanceof a) && toString().equals(obj.toString());
    }

    public String toString() {
        return a();
    }

    public a(String str, String str2, String str3) {
        if (str == null) {
            throw new IllegalArgumentException("The JOSE cryptographic curve name must not be null");
        }
        this.a = str;
    }
}
