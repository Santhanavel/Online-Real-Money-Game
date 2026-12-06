package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public abstract class a7 implements Serializable {
    a7() {
    }

    public static a7 c() {
        return y6.a;
    }

    public static a7 d(Object obj) {
        return new b7(obj);
    }

    public abstract Object a();

    public abstract boolean b();
}
