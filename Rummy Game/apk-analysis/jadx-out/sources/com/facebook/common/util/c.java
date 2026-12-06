package com.facebook.common.util;

import java.io.IOException;
import java.io.InputStream;
import p1.b.d.c.k;

/* JADX INFO: compiled from: StreamUtil.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    public static long a(InputStream inputStream, long j) throws IOException {
        k.g(inputStream);
        k.b(Boolean.valueOf(j >= 0));
        long j2 = j;
        while (j2 > 0) {
            long jSkip = inputStream.skip(j2);
            if (jSkip <= 0) {
                if (inputStream.read() == -1) {
                    return j - j2;
                }
                jSkip = 1;
            }
            j2 -= jSkip;
        }
        return j;
    }
}
