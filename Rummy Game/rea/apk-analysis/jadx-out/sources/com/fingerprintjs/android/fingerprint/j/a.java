package com.fingerprintjs.android.fingerprint.j;

import kotlin.u.d.l;

/* JADX INFO: compiled from: ExceptionSafeExecutor.kt */
/* JADX INFO: loaded from: classes2.dex */
public final class a {
    public static final <T> T a(kotlin.u.c.a<? extends T> aVar, T t2) {
        l.e(aVar, "code");
        try {
            return aVar.c();
        } catch (Exception unused) {
            return t2;
        }
    }
}
