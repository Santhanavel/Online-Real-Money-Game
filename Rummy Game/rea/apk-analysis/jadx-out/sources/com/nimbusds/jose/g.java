package com.nimbusds.jose;

/* JADX INFO: compiled from: JWSAlgorithm.java */
/* JADX INFO: loaded from: classes2.dex */
public final class g extends a {
    public static final g c = new g("HS256", Requirement.REQUIRED);
    public static final g d = new g("HS384", Requirement.OPTIONAL);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static final g f5080e = new g("HS512", Requirement.OPTIONAL);
    public static final g f = new g("RS256", Requirement.RECOMMENDED);
    public static final g g = new g("RS384", Requirement.OPTIONAL);
    public static final g h = new g("RS512", Requirement.OPTIONAL);
    public static final g i = new g("ES256", Requirement.RECOMMENDED);
    public static final g j = new g("ES384", Requirement.OPTIONAL);
    public static final g k = new g("ES512", Requirement.OPTIONAL);
    public static final g l = new g("PS256", Requirement.OPTIONAL);
    public static final g m = new g("PS384", Requirement.OPTIONAL);
    public static final g n = new g("PS512", Requirement.OPTIONAL);
    public static final g o = new g("EdDSA", Requirement.OPTIONAL);

    public g(String str, Requirement requirement) {
        super(str, requirement);
    }

    public static g b(String str) {
        if (str.equals(c.a())) {
            return c;
        }
        if (str.equals(d.a())) {
            return d;
        }
        if (str.equals(f5080e.a())) {
            return f5080e;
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
        return str.equals(o.a()) ? o : new g(str);
    }

    public g(String str) {
        super(str, null);
    }
}
