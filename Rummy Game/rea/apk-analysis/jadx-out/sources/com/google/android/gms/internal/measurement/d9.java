package com.google.android.gms.internal.measurement;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d9 extends j7 implements RandomAccess, e9 {
    private static final d9 c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List f3682b;

    static {
        d9 d9Var = new d9(10);
        c = d9Var;
        d9Var.D();
    }

    public d9() {
        this(10);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof w7 ? ((w7) obj).t(b9.a) : b9.h((byte[]) obj);
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final Object N(int i) {
        return this.f3682b.get(i);
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final void Y(w7 w7Var) {
        a();
        this.f3682b.add(w7Var);
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ void add(int i, Object obj) {
        a();
        this.f3682b.add(i, (String) obj);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.j7, java.util.AbstractList, java.util.List
    public final boolean addAll(int i, Collection collection) {
        a();
        if (collection instanceof e9) {
            collection = ((e9) collection).g();
        }
        boolean zAddAll = this.f3682b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public final String get(int i) {
        Object obj = this.f3682b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof w7) {
            w7 w7Var = (w7) obj;
            String strT = w7Var.t(b9.a);
            if (w7Var.k()) {
                this.f3682b.set(i, strT);
            }
            return strT;
        }
        byte[] bArr = (byte[]) obj;
        String strH = b9.h(bArr);
        if (b9.i(bArr)) {
            this.f3682b.set(i, strH);
        }
        return strH;
    }

    @Override // com.google.android.gms.internal.measurement.j7, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final void clear() {
        a();
        this.f3682b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final e9 f() {
        return E() ? new eb(this) : this;
    }

    @Override // com.google.android.gms.internal.measurement.e9
    public final List g() {
        return Collections.unmodifiableList(this.f3682b);
    }

    @Override // com.google.android.gms.internal.measurement.a9
    public final /* bridge */ /* synthetic */ a9 m(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f3682b);
        return new d9(arrayList);
    }

    @Override // com.google.android.gms.internal.measurement.j7, java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object remove(int i) {
        a();
        Object objRemove = this.f3682b.remove(i);
        ((AbstractList) this).modCount++;
        return d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    public final /* bridge */ /* synthetic */ Object set(int i, Object obj) {
        a();
        return d(this.f3682b.set(i, (String) obj));
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public final int size() {
        return this.f3682b.size();
    }

    public d9(int i) {
        this.f3682b = new ArrayList(i);
    }

    private d9(ArrayList arrayList) {
        this.f3682b = arrayList;
    }

    @Override // com.google.android.gms.internal.measurement.j7, java.util.AbstractCollection, java.util.Collection, java.util.List
    public final boolean addAll(Collection collection) {
        return addAll(size(), collection);
    }
}
