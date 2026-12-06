package com.google.android.gms.internal.auth;

import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
final class f extends g {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f3642b;
    final /* synthetic */ l c;

    f(l lVar) {
        this.c = lVar;
        this.f3642b = this.c.d();
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.f3642b;
    }

    @Override // com.google.android.gms.internal.auth.i
    public final byte zza() {
        int i = this.a;
        if (i >= this.f3642b) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return this.c.b(i);
    }
}
