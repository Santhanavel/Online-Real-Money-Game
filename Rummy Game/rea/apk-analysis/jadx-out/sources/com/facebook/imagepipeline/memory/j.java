package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: DefaultBitmapPoolParams.java */
/* JADX INFO: loaded from: classes.dex */
public class j {
    private static final SparseIntArray a = new SparseIntArray(0);

    public static d0 a() {
        return new d0(0, b(), a);
    }

    private static int b() {
        int iMin = (int) Math.min(Runtime.getRuntime().maxMemory(), 2147483647L);
        return iMin > 16777216 ? (iMin / 4) * 3 : iMin / 2;
    }
}
