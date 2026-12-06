package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class t implements Iterator {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f3772b;

    t(u uVar) {
        this.f3772b = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.f3772b.a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.a;
        u uVar = this.f3772b;
        if (i >= uVar.a.length()) {
            throw new NoSuchElementException();
        }
        String str = uVar.a;
        this.a = i + 1;
        return new u(String.valueOf(str.charAt(i)));
    }
}
