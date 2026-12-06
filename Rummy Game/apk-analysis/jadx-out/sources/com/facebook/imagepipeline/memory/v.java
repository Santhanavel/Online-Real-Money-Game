package com.facebook.imagepipeline.memory;

/* JADX INFO: compiled from: MemoryChunkUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class v {
    static int a(int i, int i2, int i3) {
        return Math.min(Math.max(0, i3 - i), i2);
    }

    static void b(int i, int i2, int i3, int i4, int i5) {
        p1.b.d.c.k.b(Boolean.valueOf(i4 >= 0));
        p1.b.d.c.k.b(Boolean.valueOf(i >= 0));
        p1.b.d.c.k.b(Boolean.valueOf(i3 >= 0));
        p1.b.d.c.k.b(Boolean.valueOf(i + i4 <= i5));
        p1.b.d.c.k.b(Boolean.valueOf(i3 + i4 <= i2));
    }
}
