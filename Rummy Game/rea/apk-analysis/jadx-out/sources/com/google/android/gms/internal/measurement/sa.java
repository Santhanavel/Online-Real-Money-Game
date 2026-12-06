package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class sa implements Iterator {
    private int a = -1;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f3770b;
    private Iterator c;
    final /* synthetic */ wa d;

    /* synthetic */ sa(wa waVar, ra raVar) {
        this.d = waVar;
    }

    private final Iterator a() {
        if (this.c == null) {
            this.c = this.d.c.entrySet().iterator();
        }
        return this.c;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        if (this.a + 1 >= this.d.f3797b.size()) {
            return !this.d.c.isEmpty() && a().hasNext();
        }
        return true;
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        this.f3770b = true;
        int i = this.a + 1;
        this.a = i;
        return i < this.d.f3797b.size() ? (Map.Entry) this.d.f3797b.get(this.a) : (Map.Entry) a().next();
    }

    @Override // java.util.Iterator
    public final void remove() {
        if (!this.f3770b) {
            throw new IllegalStateException("remove() was called before next()");
        }
        this.f3770b = false;
        this.d.n();
        if (this.a >= this.d.f3797b.size()) {
            a().remove();
            return;
        }
        wa waVar = this.d;
        int i = this.a;
        this.a = i - 1;
        waVar.l(i);
    }
}
