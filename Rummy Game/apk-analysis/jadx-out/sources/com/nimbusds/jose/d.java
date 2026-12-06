package com.nimbusds.jose;

import java.io.Serializable;
import java.text.ParseException;

/* JADX INFO: compiled from: JOSEObject.java */
/* JADX INFO: loaded from: classes2.dex */
public abstract class d implements Serializable {
    private Payload a = null;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private com.nimbusds.jose.util.c[] f5078b = null;

    protected d() {
    }

    public static com.nimbusds.jose.util.c[] e(String str) throws ParseException {
        String strTrim = str.trim();
        int iIndexOf = strTrim.indexOf(".");
        if (iIndexOf == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing part delimiters", 0);
        }
        int i = iIndexOf + 1;
        int iIndexOf2 = strTrim.indexOf(".", i);
        if (iIndexOf2 == -1) {
            throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Missing second delimiter", 0);
        }
        int i2 = iIndexOf2 + 1;
        int iIndexOf3 = strTrim.indexOf(".", i2);
        if (iIndexOf3 == -1) {
            return new com.nimbusds.jose.util.c[]{new com.nimbusds.jose.util.c(strTrim.substring(0, iIndexOf)), new com.nimbusds.jose.util.c(strTrim.substring(i, iIndexOf2)), new com.nimbusds.jose.util.c(strTrim.substring(i2))};
        }
        int i3 = iIndexOf3 + 1;
        int iIndexOf4 = strTrim.indexOf(".", i3);
        if (iIndexOf4 == -1) {
            throw new ParseException("Invalid serialized JWE object: Missing fourth delimiter", 0);
        }
        if (iIndexOf4 == -1 || strTrim.indexOf(".", iIndexOf4 + 1) == -1) {
            return new com.nimbusds.jose.util.c[]{new com.nimbusds.jose.util.c(strTrim.substring(0, iIndexOf)), new com.nimbusds.jose.util.c(strTrim.substring(i, iIndexOf2)), new com.nimbusds.jose.util.c(strTrim.substring(i2, iIndexOf3)), new com.nimbusds.jose.util.c(strTrim.substring(i3, iIndexOf4)), new com.nimbusds.jose.util.c(strTrim.substring(iIndexOf4 + 1))};
        }
        throw new ParseException("Invalid serialized unsecured/JWS/JWE object: Too many part delimiters", 0);
    }

    public String a() {
        if (this.f5078b == null) {
            return null;
        }
        StringBuilder sb = new StringBuilder();
        for (com.nimbusds.jose.util.c cVar : this.f5078b) {
            if (sb.length() > 0) {
                sb.append('.');
            }
            if (cVar != null) {
                sb.append(cVar.toString());
            }
        }
        return sb.toString();
    }

    public Payload b() {
        return this.a;
    }

    protected void c(com.nimbusds.jose.util.c... cVarArr) {
        this.f5078b = cVarArr;
    }

    protected void d(Payload payload) {
        this.a = payload;
    }
}
