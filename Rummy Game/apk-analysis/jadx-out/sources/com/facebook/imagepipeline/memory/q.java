package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: GenericByteArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public class q extends BasePool<byte[]> implements com.facebook.common.memory.a {
    private final int[] k;

    public q(com.facebook.common.memory.c cVar, d0 d0Var, e0 e0Var) {
        super(cVar, d0Var, e0Var);
        SparseIntArray sparseIntArray = d0Var.c;
        p1.b.d.c.k.g(sparseIntArray);
        SparseIntArray sparseIntArray2 = sparseIntArray;
        this.k = new int[sparseIntArray2.size()];
        for (int i = 0; i < sparseIntArray2.size(); i++) {
            this.k[i] = sparseIntArray2.keyAt(i);
        }
        r();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: A, reason: merged with bridge method [inline-methods] */
    public void j(byte[] bArr) {
        p1.b.d.c.k.g(bArr);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: B, reason: merged with bridge method [inline-methods] */
    public int n(byte[] bArr) {
        p1.b.d.c.k.g(bArr);
        return bArr.length;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int m(int i) {
        if (i <= 0) {
            throw new BasePool.InvalidSizeException(Integer.valueOf(i));
        }
        for (int i2 : this.k) {
            if (i2 >= i) {
                return i2;
            }
        }
        return i;
    }

    @Override // com.facebook.imagepipeline.memory.BasePool
    protected int o(int i) {
        return i;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.BasePool
    /* JADX INFO: renamed from: z, reason: merged with bridge method [inline-methods] */
    public byte[] f(int i) {
        return new byte[i];
    }
}
