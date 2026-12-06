package com.nimbusds.jose.util;

/* JADX INFO: compiled from: Base64URL.java */
/* JADX INFO: loaded from: classes2.dex */
public class c extends a {
    public c(String str) {
        super(str);
    }

    @Override // com.nimbusds.jose.util.a
    public boolean equals(Object obj) {
        return obj != null && (obj instanceof c) && toString().equals(obj.toString());
    }
}
