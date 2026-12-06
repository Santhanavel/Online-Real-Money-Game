package com.google.android.gms.internal.measurement;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class w6 {
    public static q a(s5 s5Var) {
        if (s5Var == null) {
            return q.G;
        }
        int iG = s5Var.G() - 1;
        if (iG == 1) {
            return s5Var.F() ? new u(s5Var.A()) : q.N;
        }
        if (iG == 2) {
            return s5Var.E() ? new i(Double.valueOf(s5Var.x())) : new i(null);
        }
        if (iG == 3) {
            return s5Var.D() ? new g(Boolean.valueOf(s5Var.C())) : new g(null);
        }
        if (iG != 4) {
            throw new IllegalArgumentException("Unknown type found. Cannot convert entity");
        }
        List listB = s5Var.B();
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            arrayList.add(a((s5) it.next()));
        }
        return new r(s5Var.z(), arrayList);
    }

    public static q b(Object obj) {
        if (obj == null) {
            return q.H;
        }
        if (obj instanceof String) {
            return new u((String) obj);
        }
        if (obj instanceof Double) {
            return new i((Double) obj);
        }
        if (obj instanceof Long) {
            return new i(Double.valueOf(((Long) obj).doubleValue()));
        }
        if (obj instanceof Integer) {
            return new i(Double.valueOf(((Integer) obj).doubleValue()));
        }
        if (obj instanceof Boolean) {
            return new g((Boolean) obj);
        }
        if (!(obj instanceof Map)) {
            if (!(obj instanceof List)) {
                throw new IllegalArgumentException("Invalid value type");
            }
            f fVar = new f();
            Iterator it = ((List) obj).iterator();
            while (it.hasNext()) {
                fVar.x(fVar.n(), b(it.next()));
            }
            return fVar;
        }
        n nVar = new n();
        Map map = (Map) obj;
        for (Object string : map.keySet()) {
            q qVarB = b(map.get(string));
            if (string != null) {
                if (!(string instanceof String)) {
                    string = string.toString();
                }
                nVar.d((String) string, qVarB);
            }
        }
        return nVar;
    }
}
