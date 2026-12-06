package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class d implements Iterator {
    final /* synthetic */ Iterator a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Iterator f3678b;

    d(f fVar, Iterator it, Iterator it2) {
        this.a = it;
        this.f3678b = it2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a.hasNext()) {
            return true;
        }
        return this.f3678b.hasNext();
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        if (this.a.hasNext()) {
            return new u(((Integer) this.a.next()).toString());
        }
        if (this.f3678b.hasNext()) {
            return new u((String) this.f3678b.next());
        }
        throw new NoSuchElementException();
    }
}
