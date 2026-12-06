package com.google.android.gms.common;

import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class v extends u {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final byte[] f3622b;

    v(byte[] bArr) {
        super(Arrays.copyOfRange(bArr, 0, 25));
        this.f3622b = bArr;
    }

    @Override // com.google.android.gms.common.u
    final byte[] x() {
        return this.f3622b;
    }
}
