package com.nimbusds.jose.crypto;

import com.nimbusds.jose.g;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.Set;

/* JADX INFO: compiled from: RSASSAProvider.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class e extends b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final Set<g> f5077b;

    static {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        linkedHashSet.add(g.f);
        linkedHashSet.add(g.g);
        linkedHashSet.add(g.h);
        linkedHashSet.add(g.l);
        linkedHashSet.add(g.m);
        linkedHashSet.add(g.n);
        f5077b = Collections.unmodifiableSet(linkedHashSet);
    }

    protected e() {
        super(f5077b);
    }
}
