package com.nimbusds.jose.util;

import d2.a.b.i;
import java.io.Serializable;
import java.math.BigInteger;
import java.nio.charset.Charset;

/* JADX INFO: compiled from: Base64.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements d2.a.b.b, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Charset f5091b = Charset.forName("UTF-8");
    private final String a;

    public a(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The Base64 value must not be null");
        }
        this.a = str;
    }

    public byte[] a() {
        return b.b(this.a);
    }

    public BigInteger b() {
        return new BigInteger(1, a());
    }

    public String c() {
        return new String(a(), f5091b);
    }

    @Override // d2.a.b.b
    public String d() {
        return "\"" + i.a(this.a) + "\"";
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof a) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
