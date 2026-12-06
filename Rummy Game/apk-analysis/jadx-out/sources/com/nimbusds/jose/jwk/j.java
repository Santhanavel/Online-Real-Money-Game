package com.nimbusds.jose.jwk;

import com.gameskraft.rummyculture.BuildConfig;
import java.io.Serializable;
import java.net.URI;
import java.security.KeyStore;
import java.security.PrivateKey;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: RSAKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class j extends d {
    private final com.nimbusds.jose.util.c j;
    private final com.nimbusds.jose.util.c k;
    private final com.nimbusds.jose.util.c l;
    private final com.nimbusds.jose.util.c m;
    private final com.nimbusds.jose.util.c n;
    private final com.nimbusds.jose.util.c o;
    private final com.nimbusds.jose.util.c p;
    private final com.nimbusds.jose.util.c q;
    private final List<a> r;

    /* JADX INFO: compiled from: RSAKey.java */
    public static class a implements Serializable {
        private final com.nimbusds.jose.util.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final com.nimbusds.jose.util.c f5090b;
        private final com.nimbusds.jose.util.c c;

        public a(com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, com.nimbusds.jose.util.c cVar3) {
            if (cVar == null) {
                throw new IllegalArgumentException("The prime factor must not be null");
            }
            this.a = cVar;
            if (cVar2 == null) {
                throw new IllegalArgumentException("The factor CRT exponent must not be null");
            }
            this.f5090b = cVar2;
            if (cVar3 == null) {
                throw new IllegalArgumentException("The factor CRT coefficient must not be null");
            }
            this.c = cVar3;
        }
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00a1 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:38:0x00a3 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:39:0x00a5 A[DONT_INVERT] */
    /* JADX WARN: Code duplicated, block: B:40:0x00a7  */
    /* JADX WARN: Code duplicated, block: B:42:0x00af  */
    /* JADX WARN: Code duplicated, block: B:44:0x00b7  */
    /* JADX WARN: Code duplicated, block: B:46:0x00bf  */
    /* JADX WARN: Code duplicated, block: B:48:0x00c7  */
    public j(com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, com.nimbusds.jose.util.c cVar3, com.nimbusds.jose.util.c cVar4, com.nimbusds.jose.util.c cVar5, com.nimbusds.jose.util.c cVar6, com.nimbusds.jose.util.c cVar7, com.nimbusds.jose.util.c cVar8, List<a> list, PrivateKey privateKey, KeyUse keyUse, Set<KeyOperation> set, com.nimbusds.jose.a aVar, String str, URI uri, com.nimbusds.jose.util.c cVar9, com.nimbusds.jose.util.c cVar10, List<com.nimbusds.jose.util.a> list2, KeyStore keyStore) {
        com.nimbusds.jose.util.c cVar11;
        com.nimbusds.jose.util.c cVar12;
        com.nimbusds.jose.util.c cVar13;
        super(f.c, keyUse, set, aVar, str, uri, cVar9, cVar10, list2, keyStore);
        if (cVar == null) {
            throw new IllegalArgumentException("The modulus value must not be null");
        }
        this.j = cVar;
        if (cVar2 == null) {
            throw new IllegalArgumentException("The public exponent value must not be null");
        }
        this.k = cVar2;
        this.l = cVar3;
        if (cVar4 != null && cVar5 != null) {
            cVar11 = cVar6;
            cVar12 = cVar7;
            if (cVar11 != null) {
                cVar13 = cVar8;
                if (cVar12 != null && cVar13 != null) {
                    this.m = cVar4;
                    this.n = cVar5;
                    this.o = cVar11;
                    this.p = cVar12;
                    this.q = cVar13;
                    if (list != null) {
                        this.r = Collections.unmodifiableList(list);
                        return;
                    } else {
                        this.r = Collections.emptyList();
                        return;
                    }
                }
            }
            if (cVar4 != null && cVar5 == null && cVar11 == null && cVar12 == null && cVar13 == null && list == null) {
                this.m = null;
                this.n = null;
                this.o = null;
                this.p = null;
                this.q = null;
                this.r = Collections.emptyList();
                return;
            }
            if (cVar4 != null && cVar5 == null && cVar11 == null && cVar12 == null && cVar13 == null) {
                this.m = null;
                this.n = null;
                this.o = null;
                this.p = null;
                this.q = null;
                this.r = Collections.emptyList();
                return;
            }
            if (cVar4 != null) {
                throw new IllegalArgumentException("Incomplete second private (CRT) representation: The first prime factor must not be null");
            }
            if (cVar5 != null) {
                throw new IllegalArgumentException("Incomplete second private (CRT) representation: The second prime factor must not be null");
            }
            if (cVar11 != null) {
                throw new IllegalArgumentException("Incomplete second private (CRT) representation: The first factor CRT exponent must not be null");
            }
            if (cVar12 == null) {
                throw new IllegalArgumentException("Incomplete second private (CRT) representation: The first CRT coefficient must not be null");
            }
            throw new IllegalArgumentException("Incomplete second private (CRT) representation: The second factor CRT exponent must not be null");
        }
        cVar11 = cVar6;
        cVar12 = cVar7;
        cVar13 = cVar8;
        if (cVar4 != null) {
        }
        if (cVar4 != null) {
        }
        if (cVar4 != null) {
            throw new IllegalArgumentException("Incomplete second private (CRT) representation: The first prime factor must not be null");
        }
        if (cVar5 != null) {
            throw new IllegalArgumentException("Incomplete second private (CRT) representation: The second prime factor must not be null");
        }
        if (cVar11 != null) {
            throw new IllegalArgumentException("Incomplete second private (CRT) representation: The first factor CRT exponent must not be null");
        }
        if (cVar12 == null) {
            throw new IllegalArgumentException("Incomplete second private (CRT) representation: The first CRT coefficient must not be null");
        }
        throw new IllegalArgumentException("Incomplete second private (CRT) representation: The second factor CRT exponent must not be null");
    }

    public static j c(d2.a.b.d dVar) throws ParseException {
        ArrayList arrayList;
        com.nimbusds.jose.util.c cVar = new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "n"));
        com.nimbusds.jose.util.c cVar2 = new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "e"));
        if (f.b(com.nimbusds.jose.util.e.e(dVar, "kty")) != f.c) {
            throw new ParseException("The key type \"kty\" must be RSA", 0);
        }
        com.nimbusds.jose.util.c cVar3 = dVar.containsKey("d") ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "d")) : null;
        com.nimbusds.jose.util.c cVar4 = dVar.containsKey(BuildConfig.SERVICE_USED) ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, BuildConfig.SERVICE_USED)) : null;
        com.nimbusds.jose.util.c cVar5 = dVar.containsKey("q") ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "q")) : null;
        com.nimbusds.jose.util.c cVar6 = dVar.containsKey("dp") ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "dp")) : null;
        com.nimbusds.jose.util.c cVar7 = dVar.containsKey("dq") ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "dq")) : null;
        com.nimbusds.jose.util.c cVar8 = dVar.containsKey("qi") ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "qi")) : null;
        if (dVar.containsKey("oth")) {
            d2.a.b.a aVarB = com.nimbusds.jose.util.e.b(dVar, "oth");
            arrayList = new ArrayList(aVarB.size());
            for (Object obj : aVarB) {
                if (obj instanceof d2.a.b.d) {
                    d2.a.b.d dVar2 = (d2.a.b.d) obj;
                    arrayList.add(new a(new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar2, "r")), new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar2, "dq")), new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar2, "t"))));
                }
            }
        } else {
            arrayList = null;
        }
        try {
            return new j(cVar, cVar2, cVar3, cVar4, cVar5, cVar6, cVar7, cVar8, arrayList, null, e.e(dVar), e.c(dVar), e.a(dVar), e.b(dVar), e.i(dVar), e.h(dVar), e.g(dVar), e.f(dVar), null);
        } catch (IllegalArgumentException e2) {
            throw new ParseException(e2.getMessage(), 0);
        }
    }

    @Override // com.nimbusds.jose.jwk.d
    public d2.a.b.d b() {
        d2.a.b.d dVarB = super.b();
        dVarB.put("n", this.j.toString());
        dVarB.put("e", this.k.toString());
        com.nimbusds.jose.util.c cVar = this.l;
        if (cVar != null) {
            dVarB.put("d", cVar.toString());
        }
        com.nimbusds.jose.util.c cVar2 = this.m;
        if (cVar2 != null) {
            dVarB.put(BuildConfig.SERVICE_USED, cVar2.toString());
        }
        com.nimbusds.jose.util.c cVar3 = this.n;
        if (cVar3 != null) {
            dVarB.put("q", cVar3.toString());
        }
        com.nimbusds.jose.util.c cVar4 = this.o;
        if (cVar4 != null) {
            dVarB.put("dp", cVar4.toString());
        }
        com.nimbusds.jose.util.c cVar5 = this.p;
        if (cVar5 != null) {
            dVarB.put("dq", cVar5.toString());
        }
        com.nimbusds.jose.util.c cVar6 = this.q;
        if (cVar6 != null) {
            dVarB.put("qi", cVar6.toString());
        }
        List<a> list = this.r;
        if (list != null && !list.isEmpty()) {
            d2.a.b.a aVar = new d2.a.b.a();
            for (a aVar2 : this.r) {
                d2.a.b.d dVar = new d2.a.b.d();
                dVar.put("r", aVar2.a.toString());
                dVar.put("d", aVar2.f5090b.toString());
                dVar.put("t", aVar2.c.toString());
                aVar.add(dVar);
            }
            dVarB.put("oth", aVar);
        }
        return dVarB;
    }
}
