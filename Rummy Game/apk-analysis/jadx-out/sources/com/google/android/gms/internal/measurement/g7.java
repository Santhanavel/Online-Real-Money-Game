package com.google.android.gms.internal.measurement;

import java.io.Serializable;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class g7 {
    public static c7 a(c7 c7Var) {
        if ((c7Var instanceof e7) || (c7Var instanceof d7)) {
            return c7Var;
        }
        return c7Var instanceof Serializable ? new d7(c7Var) : new e7(c7Var);
    }

    public static c7 b(Object obj) {
        return new f7(obj);
    }
}
