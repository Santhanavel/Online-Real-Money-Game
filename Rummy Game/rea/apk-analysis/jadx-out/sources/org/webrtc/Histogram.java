package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
class Histogram {
    private final long a;

    private Histogram(long j) {
        this.a = j;
    }

    public static Histogram b(String str, int i, int i2, int i3) {
        return new Histogram(nativeCreateCounts(str, i, i2, i3));
    }

    public static Histogram c(String str, int i) {
        return new Histogram(nativeCreateEnumeration(str, i));
    }

    private static native void nativeAddSample(long j, int i);

    private static native long nativeCreateCounts(String str, int i, int i2, int i3);

    private static native long nativeCreateEnumeration(String str, int i);

    public void a(int i) {
        nativeAddSample(this.a, i);
    }
}
