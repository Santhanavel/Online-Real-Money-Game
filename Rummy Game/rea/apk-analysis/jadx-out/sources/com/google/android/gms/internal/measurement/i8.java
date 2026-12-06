package com.google.android.gms.internal.measurement;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class i8 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static volatile i8 f3713b;
    private static volatile i8 c;
    static final i8 d = new i8(true);
    private final Map a;

    i8() {
        this.a = new HashMap();
    }

    public static i8 a() {
        i8 i8Var = f3713b;
        if (i8Var == null) {
            synchronized (i8.class) {
                i8Var = f3713b;
                if (i8Var == null) {
                    i8Var = d;
                    f3713b = i8Var;
                }
            }
        }
        return i8Var;
    }

    public static i8 b() {
        i8 i8Var = c;
        if (i8Var != null) {
            return i8Var;
        }
        synchronized (i8.class) {
            i8 i8Var2 = c;
            if (i8Var2 != null) {
                return i8Var2;
            }
            i8 i8VarB = p8.b(i8.class);
            c = i8VarB;
            return i8VarB;
        }
    }

    public final u8 c(x9 x9Var, int i) {
        return (u8) this.a.get(new h8(x9Var, i));
    }

    i8(boolean z) {
        this.a = Collections.emptyMap();
    }
}
