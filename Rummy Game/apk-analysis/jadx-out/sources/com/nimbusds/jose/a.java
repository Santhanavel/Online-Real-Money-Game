package com.nimbusds.jose;

import java.io.Serializable;

/* JADX INFO: compiled from: Algorithm.java */
/* JADX INFO: loaded from: classes2.dex */
public class a implements d2.a.b.b, Serializable {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f5074b = new a("none", Requirement.REQUIRED);
    private final String a;

    public a(String str, Requirement requirement) {
        if (str == null) {
            throw new IllegalArgumentException("The algorithm name must not be null");
        }
        this.a = str;
    }

    public final String a() {
        return this.a;
    }

    @Override // d2.a.b.b
    public final String d() {
        return "\"" + d2.a.b.d.c(this.a) + '\"';
    }

    public boolean equals(Object obj) {
        return obj != null && (obj instanceof a) && toString().equals(obj.toString());
    }

    public final int hashCode() {
        return this.a.hashCode();
    }

    public final String toString() {
        return this.a;
    }

    public a(String str) {
        this(str, null);
    }
}
