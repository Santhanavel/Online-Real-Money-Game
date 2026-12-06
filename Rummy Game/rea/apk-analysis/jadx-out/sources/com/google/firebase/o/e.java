package com.google.firebase.o;

import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: GlobalLibraryVersionRegistrar.java */
/* JADX INFO: loaded from: classes2.dex */
public class e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile e f4808b;
    private final Set<g> a = new HashSet();

    e() {
    }

    public static e a() {
        e eVar = f4808b;
        if (eVar == null) {
            synchronized (e.class) {
                eVar = f4808b;
                if (eVar == null) {
                    eVar = new e();
                    f4808b = eVar;
                }
            }
        }
        return eVar;
    }

    Set<g> b() {
        Set<g> setUnmodifiableSet;
        synchronized (this.a) {
            setUnmodifiableSet = Collections.unmodifiableSet(this.a);
        }
        return setUnmodifiableSet;
    }
}
