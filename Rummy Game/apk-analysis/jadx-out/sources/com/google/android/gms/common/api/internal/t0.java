package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import java.util.Collections;
import java.util.Iterator;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class t0 implements y0 {

    @NotOnlyInitialized
    private final b1 a;

    public t0(b1 b1Var) {
        this.a = b1Var;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void a(Bundle bundle) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void b() {
        this.a.o();
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void c(com.google.android.gms.common.b bVar, com.google.android.gms.common.api.a<?> aVar, boolean z) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void d(int i) {
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final void e() {
        Iterator<com.google.android.gms.common.api.a.f> it = this.a.f.values().iterator();
        while (it.hasNext()) {
            it.next().b();
        }
        this.a.n.p = Collections.emptySet();
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, R extends com.google.android.gms.common.api.i, T extends d<R, A>> T f(T t2) {
        this.a.n.h.add(t2);
        return t2;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final boolean g() {
        return true;
    }

    @Override // com.google.android.gms.common.api.internal.y0
    public final <A extends com.google.android.gms.common.api.a.b, T extends d<? extends com.google.android.gms.common.api.i, A>> T h(T t2) {
        throw new IllegalStateException("GoogleApiClient is not connected yet.");
    }
}
