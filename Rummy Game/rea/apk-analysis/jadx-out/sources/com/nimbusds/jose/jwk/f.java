package com.nimbusds.jose.jwk;

import com.nimbusds.jose.Requirement;
import java.io.Serializable;

/* JADX INFO: compiled from: KeyType.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f implements d2.a.b.b, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final f f5088b = new f("EC", Requirement.RECOMMENDED);
    public static final f c = new f("RSA", Requirement.REQUIRED);
    public static final f d = new f("oct", Requirement.OPTIONAL);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f5089e = new f("OKP", Requirement.OPTIONAL);
    private final String a;

    public f(String str, Requirement requirement) {
        if (str == null) {
            throw new IllegalArgumentException("The key type value must not be null");
        }
        this.a = str;
    }

    public static f b(String str) {
        if (str.equals(f5088b.a())) {
            return f5088b;
        }
        if (str.equals(c.a())) {
            return c;
        }
        if (str.equals(d.a())) {
            return d;
        }
        return str.equals(f5089e.a()) ? f5089e : new f(str, null);
    }

    public String a() {
        return this.a;
    }

    @Override // d2.a.b.b
    public String d() {
        return "\"" + d2.a.b.d.c(this.a) + '\"';
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof f) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
