package com.facebook.drawee.backends.pipeline.h;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: DebugOverlayImageOriginColor.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final SparseIntArray a;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray(7);
        a = sparseIntArray;
        sparseIntArray.append(1, -7829368);
        a.append(2, -65536);
        a.append(3, -256);
        a.append(4, -256);
        a.append(5, -16711936);
        a.append(6, -16711936);
        a.append(7, -16711936);
    }

    public static int a(int i) {
        return a.get(i, -1);
    }
}
