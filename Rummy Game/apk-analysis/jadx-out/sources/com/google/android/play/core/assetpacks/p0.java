package com.google.android.play.core.assetpacks;

import java.io.InputStream;

/* JADX INFO: loaded from: classes2.dex */
final class p0 extends m1 {
    final int c;
    final long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    final String f4342e;
    final int f;
    final int g;
    final int h;
    final long i;
    final int j;
    final InputStream k;

    p0(int i, String str, int i2, long j, String str2, int i3, int i4, int i5, long j2, int i6, InputStream inputStream) {
        super(i, str);
        this.c = i2;
        this.d = j;
        this.f4342e = str2;
        this.f = i3;
        this.g = i4;
        this.h = i5;
        this.i = j2;
        this.j = i6;
        this.k = inputStream;
    }

    final boolean a() {
        return this.g + 1 == this.h;
    }
}
