package com.nimbusds.jose.crypto;

import java.util.Collections;
import java.util.Set;

/* JADX INFO: compiled from: CriticalHeaderParamsDeferral.java */
/* JADX INFO: loaded from: classes2.dex */
class c {
    private Set<String> a = Collections.emptySet();

    c() {
    }

    public boolean a(com.nimbusds.jose.c cVar) {
        Set<String> setB = cVar.b();
        if (setB == null || setB.isEmpty()) {
            return true;
        }
        Set<String> set = this.a;
        return set != null && set.containsAll(setB);
    }

    public void b(Set<String> set) {
        if (set == null) {
            this.a = Collections.emptySet();
        } else {
            this.a = set;
        }
    }
}
