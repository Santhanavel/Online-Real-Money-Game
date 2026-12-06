package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class e implements Iterator {
    private int a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ f f3686b;

    e(f fVar) {
        this.f3686b = fVar;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.a < this.f3686b.n();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.a < this.f3686b.n()) {
            f fVar = this.f3686b;
            int i = this.a;
            this.a = i + 1;
            return fVar.o(i);
        }
        throw new NoSuchElementException("Out of bounds index: " + this.a);
    }
}
