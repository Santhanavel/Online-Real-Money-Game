package com.google.android.gms.common;

import java.lang.ref.WeakReference;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class w extends u {
    private static final WeakReference<byte[]> c = new WeakReference<>(null);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private WeakReference<byte[]> f3623b;

    w(byte[] bArr) {
        super(bArr);
        this.f3623b = c;
    }

    protected abstract byte[] J();

    @Override // com.google.android.gms.common.u
    final byte[] x() {
        byte[] bArrJ;
        synchronized (this) {
            bArrJ = this.f3623b.get();
            if (bArrJ == null) {
                bArrJ = J();
                this.f3623b = new WeakReference<>(bArrJ);
            }
        }
        return bArrJ;
    }
}
