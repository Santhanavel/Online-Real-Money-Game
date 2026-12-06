package com.clevertap.android.sdk.gif;

import android.graphics.Bitmap;

/* JADX INFO: compiled from: SimpleBitmapProvider.java */
/* JADX INFO: loaded from: classes.dex */
public class e implements a.InterfaceC0147a {
    @Override // com.clevertap.android.sdk.gif.a.InterfaceC0147a
    public Bitmap a(int i, int i2, Bitmap.Config config) {
        return Bitmap.createBitmap(i, i2, config);
    }

    @Override // com.clevertap.android.sdk.gif.a.InterfaceC0147a
    public int[] b(int i) {
        return new int[i];
    }

    @Override // com.clevertap.android.sdk.gif.a.InterfaceC0147a
    public byte[] c(int i) {
        return new byte[i];
    }
}
