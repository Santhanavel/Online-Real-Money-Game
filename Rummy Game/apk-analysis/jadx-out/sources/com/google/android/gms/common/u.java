package com.google.android.gms.common;

import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.c2;
import com.google.android.gms.common.internal.d2;
import java.io.UnsupportedEncodingException;
import java.util.Arrays;

/* JADX INFO: compiled from: com.google.android.gms:play-services-basement@@18.0.0 */
/* JADX INFO: loaded from: classes2.dex */
abstract class u extends c2 {
    private final int a;

    protected u(byte[] bArr) {
        com.google.android.gms.common.internal.r.a(bArr.length == 25);
        this.a = Arrays.hashCode(bArr);
    }

    protected static byte[] m(String str) {
        try {
            return str.getBytes("ISO-8859-1");
        } catch (UnsupportedEncodingException e2) {
            throw new AssertionError(e2);
        }
    }

    @Override // com.google.android.gms.common.internal.d2
    public final int E() {
        return this.a;
    }

    @Override // com.google.android.gms.common.internal.d2
    public final com.google.android.gms.dynamic.a F() {
        return com.google.android.gms.dynamic.b.x(x());
    }

    public final boolean equals(Object obj) {
        com.google.android.gms.dynamic.a aVarF;
        if (obj != null && (obj instanceof d2)) {
            try {
                d2 d2Var = (d2) obj;
                if (d2Var.E() == this.a && (aVarF = d2Var.F()) != null) {
                    return Arrays.equals(x(), (byte[]) com.google.android.gms.dynamic.b.m(aVarF));
                }
                return false;
            } catch (RemoteException e2) {
                Log.e("GoogleCertificates", "Failed to get Google certificates from remote", e2);
            }
        }
        return false;
    }

    public final int hashCode() {
        return this.a;
    }

    abstract byte[] x();
}
