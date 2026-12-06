package com.google.android.gms.internal.measurement;

import java.util.Iterator;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class s9 {
    s9() {
    }

    public static final int a(int i, Object obj, Object obj2) {
        r9 r9Var = (r9) obj;
        if (r9Var.isEmpty()) {
            return 0;
        }
        Iterator it = r9Var.entrySet().iterator();
        if (!it.hasNext()) {
            return 0;
        }
        Map.Entry entry = (Map.Entry) it.next();
        entry.getKey();
        entry.getValue();
        throw null;
    }

    public static final Object b(Object obj, Object obj2) {
        r9 r9VarB = (r9) obj;
        r9 r9Var = (r9) obj2;
        if (!r9Var.isEmpty()) {
            if (!r9VarB.e()) {
                r9VarB = r9VarB.b();
            }
            r9VarB.d(r9Var);
        }
        return r9VarB;
    }
}
