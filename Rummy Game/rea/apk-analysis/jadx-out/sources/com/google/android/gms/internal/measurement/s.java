package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s implements Iterator {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ u f3767b;

    s(u uVar) {
        this.f3767b = uVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.f3767b.a.length();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        int i = this.a;
        if (i >= this.f3767b.a.length()) {
            throw new NoSuchElementException();
        }
        this.a = i + 1;
        return new u(String.valueOf(i));
    }
}
