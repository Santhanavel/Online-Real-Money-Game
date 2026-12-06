package com.nimbusds.jose.crypto;

import com.nimbusds.jose.g;
import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: BaseJWSProvider.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class b {
    private final com.nimbusds.jose.j.a a = new com.nimbusds.jose.j.a();

    public b(Set<g> set) {
        if (set == null) {
            throw new IllegalArgumentException("The supported JWS algorithm set must not be null");
        }
        Collections.unmodifiableSet(set);
    }

    public com.nimbusds.jose.j.a b() {
        return this.a;
    }
}
