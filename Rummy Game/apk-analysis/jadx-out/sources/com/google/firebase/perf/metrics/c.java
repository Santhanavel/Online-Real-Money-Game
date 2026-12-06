package com.google.firebase.perf.metrics;

import android.util.SparseIntArray;

/* JADX INFO: compiled from: FrameMetricsCalculator.java */
/* JADX INFO: loaded from: classes2.dex */
public class c {

    /* JADX INFO: compiled from: FrameMetricsCalculator.java */
    public static class a {
        int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f4845b;
        int c;

        public a(int i, int i2, int i3) {
            this.a = 0;
            this.f4845b = 0;
            this.c = 0;
            this.a = i;
            this.f4845b = i2;
            this.c = i3;
        }

        public a a(a aVar) {
            return new a(this.a - aVar.d(), this.f4845b - aVar.c(), this.c - aVar.b());
        }

        public int b() {
            return this.c;
        }

        public int c() {
            return this.f4845b;
        }

        public int d() {
            return this.a;
        }
    }

    public static a a(SparseIntArray[] sparseIntArrayArr) {
        int i;
        int i2;
        SparseIntArray sparseIntArray;
        int i3 = 0;
        if (sparseIntArrayArr == null || (sparseIntArray = sparseIntArrayArr[0]) == null) {
            i = 0;
            i2 = 0;
        } else {
            int i4 = 0;
            i = 0;
            i2 = 0;
            while (i3 < sparseIntArray.size()) {
                int iKeyAt = sparseIntArray.keyAt(i3);
                int iValueAt = sparseIntArray.valueAt(i3);
                i4 += iValueAt;
                if (iKeyAt > 700) {
                    i2 += iValueAt;
                }
                if (iKeyAt > 16) {
                    i += iValueAt;
                }
                i3++;
            }
            i3 = i4;
        }
        return new a(i3, i, i2);
    }
}
