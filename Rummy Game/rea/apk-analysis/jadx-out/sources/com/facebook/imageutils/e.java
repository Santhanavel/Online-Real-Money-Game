package com.facebook.imageutils;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: compiled from: TiffUtil.java */
/* JADX INFO: loaded from: classes.dex */
class e {
    private static final Class<?> a = e.class;

    /* JADX INFO: compiled from: TiffUtil.java */
    private static class b {
        boolean a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2965b;
        int c;

        private b() {
        }
    }

    e() {
    }

    public static int a(int i) {
        if (i == 3) {
            return 180;
        }
        if (i != 6) {
            return i != 8 ? 0 : 270;
        }
        return 90;
    }

    private static int b(InputStream inputStream, int i, boolean z) throws IOException {
        if (i >= 10 && d.a(inputStream, 2, z) == 3 && d.a(inputStream, 4, z) == 1) {
            return d.a(inputStream, 2, z);
        }
        return 0;
    }

    private static int c(InputStream inputStream, int i, boolean z, int i2) throws IOException {
        if (i < 14) {
            return 0;
        }
        int iA = d.a(inputStream, 2, z);
        int i3 = i - 2;
        while (true) {
            int i4 = iA - 1;
            if (iA <= 0 || i3 < 12) {
                break;
            }
            int i5 = i3 - 2;
            if (d.a(inputStream, 2, z) == i2) {
                return i5;
            }
            inputStream.skip(10L);
            i3 = i5 - 10;
            iA = i4;
        }
        return 0;
    }

    public static int d(InputStream inputStream, int i) throws IOException {
        b bVar = new b();
        int iE = e(inputStream, i, bVar);
        int i2 = bVar.c - 8;
        if (iE == 0 || i2 > iE) {
            return 0;
        }
        inputStream.skip(i2);
        return b(inputStream, c(inputStream, iE - i2, bVar.a, 274), bVar.a);
    }

    private static int e(InputStream inputStream, int i, b bVar) throws IOException {
        if (i <= 8) {
            return 0;
        }
        int iA = d.a(inputStream, 4, false);
        bVar.f2965b = iA;
        int i2 = i - 4;
        if (iA != 1229531648 && iA != 1296891946) {
            p1.b.d.d.a.e(a, "Invalid TIFF header");
            return 0;
        }
        boolean z = bVar.f2965b == 1229531648;
        bVar.a = z;
        int iA2 = d.a(inputStream, 4, z);
        bVar.c = iA2;
        int i3 = i2 - 4;
        if (iA2 >= 8 && iA2 - 8 <= i3) {
            return i3;
        }
        p1.b.d.d.a.e(a, "Invalid offset");
        return 0;
    }
}
