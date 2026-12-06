package com.facebook.imagepipeline.platform;

import android.annotation.TargetApi;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.memory.p;
import com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder;
import p1.b.d.c.k;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
@TargetApi(19)
public class KitKatPurgeableDecoder extends DalvikPurgeableDecoder {
    private final p c;

    @p1.b.d.c.d
    public KitKatPurgeableDecoder(p pVar) {
        this.c = pVar;
    }

    private static void i(byte[] bArr, int i) {
        bArr[i] = -1;
        bArr[i + 1] = -39;
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap d(com.facebook.common.references.a<PooledByteBuffer> aVar, BitmapFactory.Options options) {
        PooledByteBuffer pooledByteBufferL = aVar.l();
        int size = pooledByteBufferL.size();
        com.facebook.common.references.a<byte[]> aVarA = this.c.a(size);
        try {
            byte[] bArrL = aVarA.l();
            pooledByteBufferL.k(0, bArrL, 0, size);
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrL, 0, size, options);
            k.h(bitmapDecodeByteArray, "BitmapFactory returned null");
            return bitmapDecodeByteArray;
        } finally {
            com.facebook.common.references.a.g(aVarA);
        }
    }

    @Override // com.facebook.imagepipeline.nativecode.DalvikPurgeableDecoder
    protected Bitmap e(com.facebook.common.references.a<PooledByteBuffer> aVar, int i, BitmapFactory.Options options) {
        byte[] bArr = DalvikPurgeableDecoder.f(aVar, i) ? null : DalvikPurgeableDecoder.f2882b;
        PooledByteBuffer pooledByteBufferL = aVar.l();
        k.b(Boolean.valueOf(i <= pooledByteBufferL.size()));
        int i2 = i + 2;
        com.facebook.common.references.a<byte[]> aVarA = this.c.a(i2);
        try {
            byte[] bArrL = aVarA.l();
            pooledByteBufferL.k(0, bArrL, 0, i);
            if (bArr != null) {
                i(bArrL, i);
                i = i2;
            }
            Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray(bArrL, 0, i, options);
            k.h(bitmapDecodeByteArray, "BitmapFactory returned null");
            return bitmapDecodeByteArray;
        } finally {
            com.facebook.common.references.a.g(aVarA);
        }
    }
}
