package com.nimbusds.jose.jwk;

import java.net.URI;
import java.text.ParseException;
import java.util.List;
import java.util.Set;

/* JADX INFO: compiled from: JWKMetadata.java */
/* JADX INFO: loaded from: classes2.dex */
final class e {
    static com.nimbusds.jose.a a(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("alg")) {
            return new com.nimbusds.jose.a(com.nimbusds.jose.util.e.e(dVar, "alg"));
        }
        return null;
    }

    static String b(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("kid")) {
            return com.nimbusds.jose.util.e.e(dVar, "kid");
        }
        return null;
    }

    static Set<KeyOperation> c(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("key_ops")) {
            return KeyOperation.parse(com.nimbusds.jose.util.e.g(dVar, "key_ops"));
        }
        return null;
    }

    static f d(d2.a.b.d dVar) throws ParseException {
        return f.b(com.nimbusds.jose.util.e.e(dVar, "kty"));
    }

    static KeyUse e(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("use")) {
            return KeyUse.parse(com.nimbusds.jose.util.e.e(dVar, "use"));
        }
        return null;
    }

    static List<com.nimbusds.jose.util.a> f(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("x5c")) {
            return com.nimbusds.jose.util.g.a(com.nimbusds.jose.util.e.b(dVar, "x5c"));
        }
        return null;
    }

    static com.nimbusds.jose.util.c g(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("x5t#S256")) {
            return new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "x5t#S256"));
        }
        return null;
    }

    static com.nimbusds.jose.util.c h(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("x5t")) {
            return new com.nimbusds.jose.util.c(com.nimbusds.jose.util.e.e(dVar, "x5t"));
        }
        return null;
    }

    static URI i(d2.a.b.d dVar) throws ParseException {
        if (dVar.containsKey("x5u")) {
            return com.nimbusds.jose.util.e.h(dVar, "x5u");
        }
        return null;
    }
}
