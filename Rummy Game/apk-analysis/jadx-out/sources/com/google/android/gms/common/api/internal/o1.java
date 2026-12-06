package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.a.d;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class o1<O extends com.google.android.gms.common.api.a.d> extends c0 {

    @NotOnlyInitialized
    private final com.google.android.gms.common.api.c<O> c;

    public o1(com.google.android.gms.common.api.c<O> cVar) {
        super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
        this.c = cVar;
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T g(T t2) {
        this.c.e(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.d
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T h(T t2) {
        this.c.j(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.d
    public final Context k() {
        return this.c.m();
    }

    @Override // com.google.android.gms.common.api.d
    public final Looper l() {
        return this.c.o();
    }

    @Override // com.google.android.gms.common.api.d
    public final void r(r2 r2Var) {
    }
}
