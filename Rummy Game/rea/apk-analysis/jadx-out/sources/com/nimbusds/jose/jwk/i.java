package com.nimbusds.jose.jwk;

import java.net.URI;
import java.security.KeyStore;
import java.text.ParseException;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: OctetSequenceKey.java */
/* JADX INFO: loaded from: classes2.dex */
public final class i extends d {
    private final com.nimbusds.jose.util.c j;

    public i(com.nimbusds.jose.util.c cVar, KeyUse keyUse, Set<KeyOperation> set, com.nimbusds.jose.a aVar, String str, URI uri, com.nimbusds.jose.util.c cVar2, com.nimbusds.jose.util.c cVar3, List<com.nimbusds.jose.util.a> list, KeyStore keyStore) {
        super(f.d, keyUse, set, aVar, str, uri, cVar2, cVar3, list, keyStore);
        if (cVar == null) {
            throw new IllegalArgumentException("The key value must not be null");
        }
        this.j = cVar;
    }

    public static i c(d2.a.b.d dVar) throws ParseException {
        com.nimbusds.jose.util.c cVar = new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "k"));
        if (e.d(dVar) == f.d) {
            return new i(cVar, e.e(dVar), e.c(dVar), e.a(dVar), e.b(dVar), e.i(dVar), e.h(dVar), e.g(dVar), e.f(dVar), null);
        }
        throw new ParseException("The key type \"kty\" must be oct", 0);
    }

    @Override // com.nimbusds.jose.jwk.d
    public d2.a.b.d b() {
        d2.a.b.d dVarB = super.b();
        dVarB.put("k", this.j.toString());
        return dVarB;
    }
}
