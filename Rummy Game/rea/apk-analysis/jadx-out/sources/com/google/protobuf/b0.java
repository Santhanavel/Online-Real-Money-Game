package com.google.protobuf;

import java.util.AbstractList;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.RandomAccess;

/* JADX INFO: compiled from: LazyStringArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
public class b0 extends c<String> implements c0, RandomAccess {
    private static final b0 c;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<Object> f4921b;

    static {
        b0 b0Var = new b0();
        c = b0Var;
        b0Var.p();
    }

    public b0() {
        this(10);
    }

    private static String d(Object obj) {
        if (obj instanceof String) {
            return (String) obj;
        }
        return obj instanceof h ? ((h) obj).A() : x.j((byte[]) obj);
    }

    @Override // com.google.protobuf.c0
    public Object A0(int i) {
        return this.f4921b.get(i);
    }

    @Override // com.google.protobuf.c0
    public List<?> W() {
        return Collections.unmodifiableList(this.f4921b);
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends String> collection) {
        return addAll(size(), collection);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, String str) {
        a();
        this.f4921b.add(i, str);
        ((AbstractList) this).modCount++;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public void clear() {
        a();
        this.f4921b.clear();
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public String get(int i) {
        Object obj = this.f4921b.get(i);
        if (obj instanceof String) {
            return (String) obj;
        }
        if (obj instanceof h) {
            h hVar = (h) obj;
            String strA = hVar.A();
            if (hVar.k()) {
                this.f4921b.set(i, strA);
            }
            return strA;
        }
        byte[] bArr = (byte[]) obj;
        String strJ = x.j(bArr);
        if (x.g(bArr)) {
            this.f4921b.set(i, strJ);
        }
        return strJ;
    }

    @Override // com.google.protobuf.x.i
    /* JADX INFO: renamed from: h, reason: merged with bridge method [inline-methods] */
    public b0 c2(int i) {
        if (i < size()) {
            throw new IllegalArgumentException();
        }
        ArrayList arrayList = new ArrayList(i);
        arrayList.addAll(this.f4921b);
        return new b0((ArrayList<Object>) arrayList);
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public String remove(int i) {
        a();
        Object objRemove = this.f4921b.remove(i);
        ((AbstractList) this).modCount++;
        return d(objRemove);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public String set(int i, String str) {
        a();
        return d(this.f4921b.set(i, str));
    }

    @Override // com.google.protobuf.c0
    public c0 r0() {
        return F0() ? new l1(this) : this;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.f4921b.size();
    }

    @Override // com.google.protobuf.c0
    public void y(h hVar) {
        a();
        this.f4921b.add(hVar);
        ((AbstractList) this).modCount++;
    }

    public b0(int i) {
        this((ArrayList<Object>) new ArrayList(i));
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public boolean addAll(int i, Collection<? extends String> collection) {
        a();
        if (collection instanceof c0) {
            collection = ((c0) collection).W();
        }
        boolean zAddAll = this.f4921b.addAll(i, collection);
        ((AbstractList) this).modCount++;
        return zAddAll;
    }

    private b0(ArrayList<Object> arrayList) {
        this.f4921b = arrayList;
    }
}
