package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.RandomAccess;

/* JADX INFO: compiled from: ProtobufArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class z0<E> extends c<E> implements RandomAccess {
    private static final z0<Object> d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private E[] f4971b;
    private int c;

    static {
        z0<Object> z0Var = new z0<>(new Object[0], 0);
        d = z0Var;
        z0Var.p();
    }

    private z0(E[] eArr, int i) {
        this.f4971b = eArr;
        this.c = i;
    }

    private static <E> E[] b(int i) {
        return (E[]) new Object[i];
    }

    public static <E> z0<E> d() {
        return (z0<E>) d;
    }

    private void e(int i) {
        if (i < 0 || i >= this.c) {
            throw new IndexOutOfBoundsException(h(i));
        }
    }

    private String h(int i) {
        return "Index:" + i + ", Size:" + this.c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean add(E e2) {
        a();
        int i = this.c;
        E[] eArr = this.f4971b;
        if (i == eArr.length) {
            this.f4971b = (E[]) Arrays.copyOf(eArr, ((i * 3) / 2) + 1);
        }
        E[] eArr2 = this.f4971b;
        int i2 = this.c;
        this.c = i2 + 1;
        eArr2[i2] = e2;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    public E get(int i) {
        e(i);
        return this.f4971b[i];
    }

    @Override // com.google.protobuf.x.i
    /* JADX INFO: renamed from: i, reason: merged with bridge method [inline-methods] */
    public z0<E> c(int i) {
        if (i >= this.c) {
            return new z0<>(Arrays.copyOf(this.f4971b, i), this.c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    public E remove(int i) {
        a();
        e(i);
        E[] eArr = this.f4971b;
        E e2 = eArr[i];
        int i2 = this.c;
        if (i < i2 - 1) {
            System.arraycopy(eArr, i + 1, eArr, i, (i2 - i) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return e2;
    }

    @Override // java.util.AbstractList, java.util.List
    public E set(int i, E e2) {
        a();
        e(i);
        E[] eArr = this.f4971b;
        E e3 = eArr[i];
        eArr[i] = e2;
        ((AbstractList) this).modCount++;
        return e3;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c;
    }

    @Override // java.util.AbstractList, java.util.List
    public void add(int i, E e2) {
        int i2;
        a();
        if (i >= 0 && i <= (i2 = this.c)) {
            E[] eArr = this.f4971b;
            if (i2 < eArr.length) {
                System.arraycopy(eArr, i, eArr, i + 1, i2 - i);
            } else {
                E[] eArr2 = (E[]) b(((i2 * 3) / 2) + 1);
                System.arraycopy(this.f4971b, 0, eArr2, 0, i);
                System.arraycopy(this.f4971b, i, eArr2, i + 1, this.c - i);
                this.f4971b = eArr2;
            }
            this.f4971b[i] = e2;
            this.c++;
            ((AbstractList) this).modCount++;
            return;
        }
        throw new IndexOutOfBoundsException(h(i));
    }
}
