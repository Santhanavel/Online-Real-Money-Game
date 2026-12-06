package com.google.android.gms.common.internal;

import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class q {
    private static final u0 a = new q0();

    /* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
    public interface a<R extends com.google.android.gms.common.api.i, T> {
        T a(R r);
    }

    public static <R extends com.google.android.gms.common.api.i, T extends com.google.android.gms.common.api.h<R>> Task<T> a(com.google.android.gms.common.api.e<R> eVar, T t2) {
        return b(eVar, new s0(t2));
    }

    public static <R extends com.google.android.gms.common.api.i, T> Task<T> b(com.google.android.gms.common.api.e<R> eVar, a<R, T> aVar) {
        u0 u0Var = a;
        com.google.android.gms.tasks.f fVar = new com.google.android.gms.tasks.f();
        eVar.b(new r0(eVar, fVar, aVar, u0Var));
        return fVar.a();
    }

    public static <R extends com.google.android.gms.common.api.i> Task<Void> c(com.google.android.gms.common.api.e<R> eVar) {
        return b(eVar, new t0());
    }
}
