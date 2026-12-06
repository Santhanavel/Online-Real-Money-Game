package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: compiled from: JOSEObjectType.java */
/* JADX INFO: loaded from: classes2.dex */
public final class e implements d2.a.b.b, Serializable {
    private final String a;

    static {
        new e("JOSE");
        new e("JOSE+JSON");
        new e("JWT");
    }

    public e(String str) {
        if (str == null) {
            throw new IllegalArgumentException("The object type must not be null");
        }
        this.a = str;
    }

    @Override // d2.a.b.b
    public String d() {
        return "\"" + d2.a.b.d.c(this.a) + '\"';
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof e) && toString().equals(obj.toString());
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return this.a;
    }
}
