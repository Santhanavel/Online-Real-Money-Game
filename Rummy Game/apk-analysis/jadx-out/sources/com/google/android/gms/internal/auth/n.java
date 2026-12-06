package com.google.android.gms.internal.auth;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth-base@@17.1.4 */
/* JADX INFO: loaded from: classes2.dex */
final class n extends o {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f3644b;
    private int c;
    private int d;

    /* synthetic */ n(byte[] bArr, int i, int i2, boolean z, m mVar) {
        super(null);
        this.d = Integer.MAX_VALUE;
        this.f3644b = 0;
    }

    public final int a(int i) throws zzew {
        int i2 = this.d;
        this.d = 0;
        int i3 = this.f3644b + this.c;
        this.f3644b = i3;
        if (i3 > 0) {
            this.c = i3;
            this.f3644b = 0;
        } else {
            this.c = 0;
        }
        return i2;
    }
}
