package com.google.android.gms.internal.measurement;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class p7 extends q7 {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3747b;
    final /* synthetic */ w7 c;

    p7(w7 w7Var) {
        this.c = w7Var;
        this.f3747b = this.c.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.f3747b;
    }

    @Override // com.google.android.gms.internal.measurement.s7
    public final byte zza() {
        int i = this.a;
        if (i >= this.f3747b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.b(i);
    }
}
