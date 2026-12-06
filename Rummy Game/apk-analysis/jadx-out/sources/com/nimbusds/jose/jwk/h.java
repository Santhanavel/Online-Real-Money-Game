package com.nimbusds.jose.jwk;

import java.net.URI;
import java.security.KeyStore;
import java.text.ParseException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: OctetKeyPair.java */
/* JADX INFO: loaded from: classes2.dex */
public class h extends d {
    public static final Set<a> m = Collections.unmodifiableSet(new HashSet(Arrays.asList(a.f5084e, a.f, a.g, a.h)));
    private final a j;
    private final com.nimbusds.jose.util.c k;
    private final com.nimbusds.jose.util.c l;

    public h(a aVar, com.nimbusds.jose.util.c cVar, KeyUse keyUse, Set<KeyOperation> set, com.nimbusds.jose.a aVar2, String str, URI uri, com.nimbusds.jose.util.c cVar2, com.nimbusds.jose.util.c cVar3, List<com.nimbusds.jose.util.a> list, KeyStore keyStore) {
        super(f.f5089e, keyUse, set, aVar2, str, uri, cVar2, cVar3, list, keyStore);
        if (aVar == null) {
            throw new IllegalArgumentException("The curve must not be null");
        }
        if (!m.contains(aVar)) {
            throw new IllegalArgumentException("Unknown / unsupported curve: " + aVar);
        }
        this.j = aVar;
        if (cVar == null) {
            throw new IllegalArgumentException("The 'x' parameter must not be null");
        }
        this.k = cVar;
        this.l = null;
    }

    public static h c(d2.a.b.d dVar) throws ParseException {
        a aVarB = a.b(com.nimbusds.jose.util.e.e(dVar, "crv"));
        com.nimbusds.jose.util.c cVar = new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "x"));
        if (e.d(dVar) != f.f5089e) {
            throw new ParseException("The key type \"kty\" must be OKP", 0);
        }
        com.nimbusds.jose.util.c cVar2 = dVar.get("d") != null ? new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "d")) : null;
        try {
            return cVar2 == null ? new h(aVarB, cVar, e.e(dVar), e.c(dVar), e.a(dVar), e.b(dVar), e.i(dVar), e.h(dVar), e.g(dVar), e.f(dVar), null) : new h(aVarB, cVar, cVar2, e.e(dVar), e.c(dVar), e.a(dVar), e.b(dVar), e.i(dVar), e.h(dVar), e.g(dVar), e.f(dVar), null);
        } catch (IllegalArgumentException e2) {
            throw new ParseException(e2.getMessage(), 0);
        }
    }

    @Override // com.nimbusds.jose.jwk.d
    public d2.a.b.d b() {
        d2.a.b.d dVarB = super.b();
        dVarB.put("crv", this.j.toString());
        dVarB.put("x", this.k.toString());
        com.nimbusds.jose.util.c cVar = this.l;
        if (cVar != null) {
            dVarB.put("d", cVar.toString());
        }
        return dVarB;
    }

    public h(a aVar, com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, KeyUse keyUse, Set<KeyOperation> set, com.nimbusds.jose.a aVar2, String str, URI uri, com.nimbusds.jose.util.c cVar3, com.nimbusds.jose.util.c cVar4, List<com.nimbusds.jose.util.a> list, KeyStore keyStore) {
        super(f.f5089e, keyUse, set, aVar2, str, uri, cVar3, cVar4, list, keyStore);
        if (aVar != null) {
            if (m.contains(aVar)) {
                this.j = aVar;
                if (cVar != null) {
                    this.k = cVar;
                    if (cVar2 != null) {
                        this.l = cVar2;
                        return;
                    }
                    throw new IllegalArgumentException("The 'd' parameter must not be null");
                }
                throw new IllegalArgumentException("The 'x' parameter must not be null");
            }
            throw new IllegalArgumentException("Unknown / unsupported curve: " + aVar);
        }
        throw new IllegalArgumentException("The curve must not be null");
    }
}
