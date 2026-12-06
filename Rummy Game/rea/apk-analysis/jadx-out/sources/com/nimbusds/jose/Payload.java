package com.nimbusds.jose;

import java.io.Serializable;
import java.text.ParseException;

/* JADX INFO: loaded from: classes2.dex */
public final class Payload implements Serializable {
    private final d2.a.b.d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f5072b;
    private final byte[] c;
    private final com.nimbusds.jose.util.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final JWSObject f5073e;

    public enum Origin {
        JSON,
        STRING,
        BYTE_ARRAY,
        BASE64URL,
        JWS_OBJECT,
        SIGNED_JWT;

        /* JADX INFO: renamed from: values, reason: to resolve conflict with enum method */
        public static Origin[] valuesCustom() {
            Origin[] originArrValuesCustom = values();
            int length = originArrValuesCustom.length;
            Origin[] originArr = new Origin[length];
            System.arraycopy(originArrValuesCustom, 0, originArr, 0, length);
            return originArr;
        }
    }

    public Payload(com.nimbusds.jose.util.c cVar) {
        if (cVar == null) {
            throw new IllegalArgumentException("The Base64URL-encoded object must not be null");
        }
        this.a = null;
        this.f5072b = null;
        this.c = null;
        this.d = cVar;
        this.f5073e = null;
        Origin origin = Origin.BASE64URL;
    }

    private static String a(byte[] bArr) {
        if (bArr != null) {
            return new String(bArr, com.nimbusds.jose.util.f.a);
        }
        return null;
    }

    public d2.a.b.d b() {
        d2.a.b.d dVar = this.a;
        if (dVar != null) {
            return dVar;
        }
        String string = toString();
        if (string == null) {
            return null;
        }
        try {
            return com.nimbusds.jose.util.e.i(string);
        } catch (ParseException unused) {
            return null;
        }
    }

    public String toString() {
        String str = this.f5072b;
        if (str != null) {
            return str;
        }
        JWSObject jWSObject = this.f5073e;
        if (jWSObject != null) {
            return jWSObject.a() != null ? this.f5073e.a() : this.f5073e.k();
        }
        d2.a.b.d dVar = this.a;
        if (dVar != null) {
            return dVar.toString();
        }
        byte[] bArr = this.c;
        if (bArr != null) {
            return a(bArr);
        }
        com.nimbusds.jose.util.c cVar = this.d;
        if (cVar != null) {
            return cVar.c();
        }
        return null;
    }
}
