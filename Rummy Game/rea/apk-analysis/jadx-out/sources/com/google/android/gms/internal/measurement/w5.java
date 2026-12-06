package com.google.android.gms.internal.measurement;

import android.os.Build;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w5 {
    static {
        a();
    }

    public static boolean a() {
        return Build.VERSION.SDK_INT >= 24;
    }
}
