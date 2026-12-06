package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class eb extends AbstractList implements RandomAccess, e9 {
    private final e9 a;

    public eb(e9 e9Var) {
        this.a = e9Var;
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final Object N(int i) {
        return this.a.N(i);
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final void Y(w7 w7Var) {
        throw new UnsupportedOperationException();
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final e9 f() {
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final List g() {
        return this.a.g();
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object get(int i) {
        return ((d9) this.a).get(i);
    }

    @Override // java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.lang.Iterable, java.util.List
    public final Iterator iterator() {
        return new db(this);
    }

    @Override // java.util.AbstractList, java.util.List
    public final ListIterator listIterator(int i) {
        return new cb(this, i);
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.a.size();
    }
}
