package com.google.android.gms.internal.measurement;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class y7 extends a8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3808b;
    private int c;
    private int d;

    /* synthetic */ y7(byte[] bArr, int i, int i2, boolean z, x7 x7Var) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.f3808b = 0;
    }

    public final int c(int i) throws zzkm {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.f3808b + this.c;
        this.f3808b = i3;
        if (i3 > 0) {
            this.c = i3;
            this.f3808b = 0;
        } else {
            this.c = 0;
        }
        return i2;
    }
}
