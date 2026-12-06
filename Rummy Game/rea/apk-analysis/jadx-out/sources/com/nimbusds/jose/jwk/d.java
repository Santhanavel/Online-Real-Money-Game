package com.nimbusds.jose.jwk;

import java.io.Serializable;
import java.net.URI;
import java.security.KeyStore;
import java.text.ParseException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: JWK.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements d2.a.b.b, Serializable {
    private final f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final KeyUse f5086b;
    private final Set<KeyOperation> c;
    private final com.nimbusds.jose.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f5087e;
    private final URI f;

    @Deprecated
    private final com.nimbusds.jose.util.c g;
    private com.nimbusds.jose.util.c h;
    private final List<com.nimbusds.jose.util.a> i;

    protected d(f fVar, KeyUse keyUse, Set<KeyOperation> set, com.nimbusds.jose.a aVar, String str, URI uri, com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, List<com.nimbusds.jose.util.a> list, KeyStore keyStore) {
        if (fVar == null) {
            throw new IllegalArgumentException("The key type \"kty\" parameter must not be null");
        }
        this.a = fVar;
        if (!g.a(keyUse, set)) {
            throw new IllegalArgumentException("The key use \"use\" and key options \"key_opts\" parameters are not consistent, see RFC 7517, section 4.3");
        }
        this.f5086b = keyUse;
        this.c = set;
        this.d = aVar;
        this.f5087e = str;
        this.f = uri;
        this.g = cVar;
        this.h = cVar2;
        this.i = list;
    }

    public static d a(d2.a.b.d dVar) throws ParseException {
        f fVarB = f.b(com.nimbusds.jose.util.e.e(dVar, "kty"));
        if (fVarB == f.f5088b) {
            return b.f(dVar);
        }
        if (fVarB == f.c) {
            return j.c(dVar);
        }
        if (fVarB == f.d) {
            return i.c(dVar);
        }
        if (fVarB == f.f5089e) {
            return h.c(dVar);
        }
        throw new ParseException("Unsupported key type \"kty\" parameter: " + fVarB, 0);
    }

    public d2.a.b.d b() {
        d2.a.b.d dVar = new d2.a.b.d();
        dVar.put("kty", this.a.a());
        KeyUse keyUse = this.f5086b;
        if (keyUse != null) {
            dVar.put("use", keyUse.identifier());
        }
        if (this.c != null) {
            ArrayList arrayList = new ArrayList(this.c.size());
            Iterator<KeyOperation> it = this.c.iterator();
            while (it.hasNext()) {
                arrayList.add(it.next().identifier());
            }
            dVar.put("key_ops", arrayList);
        }
        com.nimbusds.jose.a aVar = this.d;
        if (aVar != null) {
            dVar.put("alg", aVar.a());
        }
        String str = this.f5087e;
        if (str != null) {
            dVar.put("kid", str);
        }
        URI uri = this.f;
        if (uri != null) {
            dVar.put("x5u", uri.toString());
        }
        com.nimbusds.jose.util.c cVar = this.g;
        if (cVar != null) {
            dVar.put("x5t", cVar.toString());
        }
        com.nimbusds.jose.util.c cVar2 = this.h;
        if (cVar2 != null) {
            dVar.put("x5t#S256", cVar2.toString());
        }
        List<com.nimbusds.jose.util.a> list = this.i;
        if (list != null) {
            dVar.put("x5c", list);
        }
        return dVar;
    }

    @Override // d2.a.b.b
    public String d() {
        return b().toString();
    }

    public String toString() {
        return b().toString();
    }
}
