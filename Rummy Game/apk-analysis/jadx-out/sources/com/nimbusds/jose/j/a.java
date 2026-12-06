package com.nimbusds.jose.j;

import java.security.Provider;
import java.security.SecureRandom;

/* JADX INFO: compiled from: JCAContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class a {
    private Provider a;

    public a() {
        this(null, null);
    }

    public Provider a() {
        return this.a;
    }

    public a(Provider provider, SecureRandom secureRandom) {
        this.a = provider;
    }
}
