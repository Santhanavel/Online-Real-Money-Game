package com.nimbusds.jose;

import java.net.URI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: CommonSEHeader.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class b extends c {
    private final URI g;
    private final com.nimbusds.jose.jwk.d h;
    private final URI i;
    private final com.nimbusds.jose.util.c j;
    private final com.nimbusds.jose.util.c k;
    private final List<com.nimbusds.jose.util.a> l;
    private final String m;

    protected b(a aVar, e eVar, String str, Set<String> set, URI uri, com.nimbusds.jose.jwk.d dVar, URI uri2, com.nimbusds.jose.util.c cVar, com.nimbusds.jose.util.c cVar2, List<com.nimbusds.jose.util.a> list, String str2, Map<String, Object> map, com.nimbusds.jose.util.c cVar3) {
        super(aVar, eVar, str, set, map, cVar3);
        this.g = uri;
        this.h = dVar;
        this.i = uri2;
        this.j = cVar;
        this.k = cVar2;
        if (list != null) {
            this.l = Collections.unmodifiableList(new ArrayList(list));
        } else {
            this.l = null;
        }
        this.m = str2;
    }

    @Override // com.nimbusds.jose.c
    public d2.a.b.d d() {
        d2.a.b.d dVarD = super.d();
        URI uri = this.g;
        if (uri != null) {
            dVarD.put("jku", uri.toString());
        }
        com.nimbusds.jose.jwk.d dVar = this.h;
        if (dVar != null) {
            dVarD.put("jwk", dVar.b());
        }
        URI uri2 = this.i;
        if (uri2 != null) {
            dVarD.put("x5u", uri2.toString());
        }
        com.nimbusds.jose.util.c cVar = this.j;
        if (cVar != null) {
            dVarD.put("x5t", cVar.toString());
        }
        com.nimbusds.jose.util.c cVar2 = this.k;
        if (cVar2 != null) {
            dVarD.put("x5t#S256", cVar2.toString());
        }
        List<com.nimbusds.jose.util.a> list = this.l;
        if (list != null && !list.isEmpty()) {
            dVarD.put("x5c", this.l);
        }
        String str = this.m;
        if (str != null) {
            dVarD.put("kid", str);
        }
        return dVarD;
    }
}
