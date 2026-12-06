package com.facebook.imagepipeline.memory;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: DefaultByteArrayPoolParams.java */
/* JADX INFO: loaded from: classes.dex */
public class k {
    public static d0 a() {
        SparseIntArray sparseIntArray = new SparseIntArray();
        sparseIntArray.put(16384, 5);
        return new d0(81920, 1048576, sparseIntArray);
    }
}
