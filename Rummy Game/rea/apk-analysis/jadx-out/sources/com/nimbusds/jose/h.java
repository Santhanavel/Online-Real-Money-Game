package com.nimbusds.jose;

import java.net.URI;
import java.text.ParseException;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: JWSHeader.java */
/* JADX INFO: loaded from: classes2.dex */
public final class h extends b {
    private static final Set<String> n;

    /* JADX INFO: compiled from: JWSHeader.java */
    public static class a {
        private final g a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private e f5081b;
        private String c;
        private Set<String> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private URI f5082e;
        private com.nimbusds.jose.jwk.d f;
        private URI g;

        @Deprecated
        private com.nimbusds.jose.util.c h;
        private com.nimbusds.jose.util.c i;
        private List<com.nimbusds.jose.util.a> j;
        private String k;
        private Map<String, Object> l;
        private com.nimbusds.jose.util.c m;

        public a(g gVar) {
            if (gVar.a().equals(com.nimbusds.jose.a.f5074b.a())) {
                throw new IllegalArgumentException("The JWS algorithm \"alg\" cannot be \"none\"");
            }
            this.a = gVar;
        }

        public h a() {
            return new h(this.a, this.f5081b, this.c, this.d, this.f5082e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m);
        }

        public a b(String str) {
            this.c = str;
            return this;
        }

        public a c(Set<String> set) {
            this.d = set;
            return this;
        }

        public a d(String str, Object obj) {
            if (h.f().contains(str)) {
                throw new IllegalArgumentException("The parameter name \"" + str + "\" matches a registered name");
            }
            if (this.l == null) {
                this.l = new HashMap();
            }
            this.l.put(str, obj);
            return this;
        }

        public a e(com.nimbusds.jose.jwk.d dVar) {
            this.f = dVar;
            return this;
        }

        public a f(URI uri) {
            this.f5082e = uri;
            return this;
        }

        public a g(String str) {
            this.k = str;
            return this;
        }

        public a h(com.nimbusds.jose.util.c cVar) {
            this.m = cVar;
            return this;
        }

        public a i(e eVar) {
            this.f5081b = eVar;
            return this;
        }

        public a j(List<com.nimbusds.jose.util.a> list) {
            this.j = list;
            return this;
        }

        public a k(com.nimbusds.jose.util.c cVar) {
            this.i = cVar;
            return this;
        }

        @Deprecated
        public a l(com.nimbusds.jose.util.c cVar) {
            this.h = cVar;
            return this;
        }

        public a m(URI uri) {
            this.g = uri;
            return this;
        }
    }

    static {
        HashSet hashSet = new HashSet();
        hashSet.add("alg");
        hashSet.add("jku");
        hashSet.add("jwk");
        hashSet.add("x5u");
        hashSet.add("x5t");
        hashSet.add("x5t#S256");
        hashSet.add("x5c");
        hashSet.add("kid");
        hashSet.add("typ");
        hashSet.add("cty");
        hashSet.add("crit");
        n = Collections.unmodifiableSet(hashSet);
    }

    public h(g gVar, e eVar, String str, Set<String> set, URI uri, com.nimbusds.jose.jwk.d dVar, URI uri2, com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, List<com.nimbusds.jose.util.a> list, String str2, Map<String, Object> map, com.nimbusds.jose.util.c cVar3) {
        super(gVar, eVar, str, set, uri, dVar, uri2, cVar, cVar2, list, str2, map, cVar3);
        if (gVar.a().equals(com.nimbusds.jose.a.f5074b.a())) {
            throw new IllegalArgumentException("The JWS algorithm \"alg\" cannot be \"none\"");
        }
    }

    public static Set<String> f() {
        return n;
    }

    public static h g(com.nimbusds.jose.util.c cVar) throws ParseException {
        return h(cVar.c(), cVar);
    }

    public static h h(String str, com.nimbusds.jose.util.c cVar) throws ParseException {
        return i(com.nimbusds.jose.util.e.i(str), cVar);
    }

    public static h i(d2.a.b.d dVar, com.nimbusds.jose.util.c cVar) throws ParseException {
        com.nimbusds.jose.a aVarC = c.c(dVar);
        if (!(aVarC instanceof g)) {
            throw new ParseException("The algorithm \"alg\" header parameter must be for signatures", 0);
        }
        a aVar = new a((g) aVarC);
        aVar.h(cVar);
        for (String str : dVar.keySet()) {
            if (!"alg".equals(str)) {
                if ("typ".equals(str)) {
                    aVar.i(new e(com.nimbusds.jose.util.e.e(dVar, str)));
                } else if ("cty".equals(str)) {
                    aVar.b(com.nimbusds.jose.util.e.e(dVar, str));
                } else if ("crit".equals(str)) {
                    aVar.c(new HashSet(com.nimbusds.jose.util.e.g(dVar, str)));
                } else if ("jku".equals(str)) {
                    aVar.f(com.nimbusds.jose.util.e.h(dVar, str));
                } else if ("jwk".equals(str)) {
                    aVar.e(com.nimbusds.jose.jwk.d.a(com.nimbusds.jose.util.e.c(dVar, str)));
                } else if ("x5u".equals(str)) {
                    aVar.m(com.nimbusds.jose.util.e.h(dVar, str));
                } else if ("x5t".equals(str)) {
                    aVar.l(new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, str)));
                } else if ("x5t#S256".equals(str)) {
                    aVar.k(new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, str)));
                } else if ("x5c".equals(str)) {
                    aVar.j(com.nimbusds.jose.util.g.a(com.nimbusds.jose.util.e.b(dVar, str)));
                } else if ("kid".equals(str)) {
                    aVar.g(com.nimbusds.jose.util.e.e(dVar, str));
                } else {
                    aVar.d(str, dVar.get(str));
                }
            }
        }
        return aVar.a();
    }

    public g e() {
        return (g) super.a();
    }
}
