package com.google.protobuf;

import java.util.AbstractList;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;

/* JADX INFO: compiled from: DoubleArrayList.java */
/* JADX INFO: loaded from: classes2.dex */
final class l extends c<Double> implements x.b, RandomAccess, x0 {
    private static final l d;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private double[] f4952b;
    private int c;

    static {
        l lVar = new l(new double[0], 0);
        d = lVar;
        lVar.p();
    }

    l() {
        this(new double[10], 0);
    }

    private void h(int i, double d3) {
        int i2;
        a();
        if (i < 0 || i > (i2 = this.c)) {
            throw new IndexOutOfBoundsException(n(i));
        }
        double[] dArr = this.f4952b;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[((i2 * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.f4952b, i, dArr2, i + 1, this.c - i);
            this.f4952b = dArr2;
        }
        this.f4952b[i] = d3;
        this.c++;
        ((AbstractList) this).modCount++;
    }

    private void i(int i) {
        if (i < 0 || i >= this.c) {
            throw new IndexOutOfBoundsException(n(i));
        }
    }

    private String n(int i) {
        return "Index:" + i + ", Size:" + this.c;
    }

    @Override // com.google.protobuf.c, java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean addAll(Collection<? extends Double> collection) {
        a();
        x.a(collection);
        if (!(collection instanceof l)) {
            return super.addAll(collection);
        }
        l lVar = (l) collection;
        int i = lVar.c;
        if (i == 0) {
            return false;
        }
        int i2 = this.c;
        if (Integer.MAX_VALUE - i2 < i) {
            throw new OutOfMemoryError();
        }
        int i3 = i2 + i;
        double[] dArr = this.f4952b;
        if (i3 > dArr.length) {
            this.f4952b = Arrays.copyOf(dArr, i3);
        }
        System.arraycopy(lVar.f4952b, 0, this.f4952b, this.c, lVar.c);
        this.c = i3;
        ((AbstractList) this).modCount++;
        return true;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public void add(int i, Double d3) {
        h(i, d3.doubleValue());
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.AbstractCollection, java.util.Collection, java.util.List
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean add(Double d3) {
        e(d3.doubleValue());
        return true;
    }

    public void e(double d3) {
        a();
        int i = this.c;
        double[] dArr = this.f4952b;
        if (i == dArr.length) {
            double[] dArr2 = new double[((i * 3) / 2) + 1];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.f4952b = dArr2;
        }
        double[] dArr3 = this.f4952b;
        int i2 = this.c;
        this.c = i2 + 1;
        dArr3[i2] = d3;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return super.equals(obj);
        }
        l lVar = (l) obj;
        if (this.c != lVar.c) {
            return false;
        }
        double[] dArr = lVar.f4952b;
        for (int i = 0; i < this.c; i++) {
            if (Double.doubleToLongBits(this.f4952b[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.Collection, java.util.List
    public int hashCode() {
        int iF = 1;
        for (int i = 0; i < this.c; i++) {
            iF = (iF * 31) + x.f(Double.doubleToLongBits(this.f4952b[i]));
        }
        return iF;
    }

    @Override // java.util.AbstractList, java.util.List
    public int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double dDoubleValue = ((Double) obj).doubleValue();
        int size = size();
        for (int i = 0; i < size; i++) {
            if (this.f4952b[i] == dDoubleValue) {
                return i;
            }
        }
        return -1;
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: j, reason: merged with bridge method [inline-methods] */
    public Double get(int i) {
        return Double.valueOf(k(i));
    }

    public double k(int i) {
        i(i);
        return this.f4952b[i];
    }

    @Override // com.google.protobuf.x.i
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public x.b c(int i) {
        if (i >= this.c) {
            return new l(Arrays.copyOf(this.f4952b, i), this.c);
        }
        throw new IllegalArgumentException();
    }

    @Override // com.google.protobuf.c, java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public Double remove(int i) {
        a();
        i(i);
        double[] dArr = this.f4952b;
        double d3 = dArr[i];
        int i2 = this.c;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.c--;
        ((AbstractList) this).modCount++;
        return Double.valueOf(d3);
    }

    @Override // java.util.AbstractList, java.util.List
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public Double set(int i, Double d3) {
        return Double.valueOf(t(i, d3.doubleValue()));
    }

    @Override // java.util.AbstractList
    protected void removeRange(int i, int i2) {
        a();
        if (i2 < i) {
            throw new IndexOutOfBoundsException("toIndex < fromIndex");
        }
        double[] dArr = this.f4952b;
        System.arraycopy(dArr, i2, dArr, i, this.c - i2);
        this.c -= i2 - i;
        ((AbstractList) this).modCount++;
    }

    @Override // java.util.AbstractCollection, java.util.Collection, java.util.List
    public int size() {
        return this.c;
    }

    public double t(int i, double d3) {
        a();
        i(i);
        double[] dArr = this.f4952b;
        double d4 = dArr[i];
        dArr[i] = d3;
        return d4;
    }

    private l(double[] dArr, int i) {
        this.f4952b = dArr;
        this.c = i;
    }
}
