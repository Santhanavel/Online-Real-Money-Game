package com.google.android.gms.internal.measurement;

import com.google.android.gms.internal.measurement.h7;
import com.google.android.gms.internal.measurement.i7;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class h7<MessageType extends i7<MessageType, BuilderType>, BuilderType extends h7<MessageType, BuilderType>> implements w9 {
    @Override // com.google.android.gms.internal.measurement.w9
    public final /* synthetic */ w9 T(byte[] bArr) throws zzkm {
        h(bArr, 0, bArr.length);
        return this;
    }

    protected abstract h7 g(i7 i7Var);

    public abstract h7 h(byte[] bArr, int i, int i2) throws zzkm;

    public abstract h7 i(byte[] bArr, int i, int i2, i8 i8Var) throws zzkm;

    @Override // com.google.android.gms.internal.measurement.w9
    public final /* synthetic */ w9 i0(byte[] bArr, i8 i8Var) throws zzkm {
        i(bArr, 0, bArr.length, i8Var);
        return this;
    }

    @Override // com.google.android.gms.internal.measurement.w9
    public final /* bridge */ /* synthetic */ w9 w(x9 x9Var) {
        if (!a().getClass().isInstance(x9Var)) {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
        }
        g((i7) x9Var);
        return this;
    }
}
