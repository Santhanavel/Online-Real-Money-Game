package com.nimbusds.jose;

/* JADX INFO: compiled from: JWEAlgorithm.java */
/* JADX INFO: loaded from: classes2.dex */
public final class f extends a {

    @Deprecated
    public static final f c = new f("RSA1_5", Requirement.REQUIRED);

    @Deprecated
    public static final f d = new f("RSA-OAEP", Requirement.OPTIONAL);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final f f5079e = new f("RSA-OAEP-256", Requirement.OPTIONAL);
    public static final f f = new f("A128KW", Requirement.RECOMMENDED);
    public static final f g = new f("A192KW", Requirement.OPTIONAL);
    public static final f h = new f("A256KW", Requirement.RECOMMENDED);
    public static final f i = new f("dir", Requirement.RECOMMENDED);
    public static final f j = new f("ECDH-ES", Requirement.RECOMMENDED);
    public static final f k = new f("ECDH-ES+A128KW", Requirement.RECOMMENDED);
    public static final f l = new f("ECDH-ES+A192KW", Requirement.OPTIONAL);
    public static final f m = new f("ECDH-ES+A256KW", Requirement.RECOMMENDED);
    public static final f n = new f("A128GCMKW", Requirement.OPTIONAL);
    public static final f o = new f("A192GCMKW", Requirement.OPTIONAL);
    public static final f p = new f("A256GCMKW", Requirement.OPTIONAL);
    public static final f q = new f("PBES2-HS256+A128KW", Requirement.OPTIONAL);
    public static final f r = new f("PBES2-HS384+A192KW", Requirement.OPTIONAL);
    public static final f s = new f("PBES2-HS512+A256KW", Requirement.OPTIONAL);

    public f(String str, Requirement requirement) {
        super(str, requirement);
    }

    public static f b(String str) {
        if (str.equals(c.a())) {
            return c;
        }
        if (str.equals(d.a())) {
            return d;
        }
        if (str.equals(f5079e.a())) {
            return f5079e;
        }
        if (str.equals(f.a())) {
            return f;
        }
        if (str.equals(g.a())) {
            return g;
        }
        if (str.equals(h.a())) {
            return h;
        }
        if (str.equals(i.a())) {
            return i;
        }
        if (str.equals(j.a())) {
            return j;
        }
        if (str.equals(k.a())) {
            return k;
        }
        if (str.equals(l.a())) {
            return l;
        }
        if (str.equals(m.a())) {
            return m;
        }
        if (str.equals(n.a())) {
            return n;
        }
        if (str.equals(o.a())) {
            return o;
        }
        if (str.equals(p.a())) {
            return p;
        }
        if (str.equals(q.a())) {
            return q;
        }
        if (str.equals(r.a())) {
            return r;
        }
        return str.equals(s.a()) ? s : new f(str);
    }

    public f(String str) {
        super(str, null);
    }
}
