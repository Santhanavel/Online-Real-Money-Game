package com.google.android.play.core.assetpacks;

import android.os.Bundle;

/* JADX INFO: loaded from: classes2.dex */
public abstract class AssetPackState {
    public static AssetPackState b(String str, int i, int i2, long j, long j2, double d, int i3) {
        return new f0(str, i, i2, j, j2, (int) Math.rint(100.0d * d), i3);
    }

    static AssetPackState d(Bundle bundle, String str, w0 w0Var, x xVar) {
        int iA = xVar.a(bundle.getInt(com.google.android.play.core.internal.k1.e("status", str)), str);
        int i = bundle.getInt(com.google.android.play.core.internal.k1.e("error_code", str));
        long j = bundle.getLong(com.google.android.play.core.internal.k1.e("bytes_downloaded", str));
        long j2 = bundle.getLong(com.google.android.play.core.internal.k1.e("total_bytes_to_download", str));
        double dB = w0Var.b(str);
        long j3 = bundle.getLong(com.google.android.play.core.internal.k1.e("pack_version", str));
        long j4 = bundle.getLong(com.google.android.play.core.internal.k1.e("pack_base_version", str));
        return b(str, iA, i, j, j2, dB, (iA != 4 || j4 == 0 || j4 == j3) ? 1 : 2);
    }

    public abstract int a();

    public abstract long c();

    public abstract int e();

    public abstract String f();

    public abstract int g();

    public abstract long h();

    public abstract int i();
}
