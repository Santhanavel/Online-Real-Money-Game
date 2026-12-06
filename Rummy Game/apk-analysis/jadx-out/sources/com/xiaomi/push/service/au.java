package com.xiaomi.push.service;

import android.util.Pair;
import com.xiaomi.push.Cdo;
import com.xiaomi.push.dn;
import com.xiaomi.push.dp;
import com.xiaomi.push.dr;
import com.xiaomi.push.ec;
import com.xiaomi.push.ed;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class au {
    public static int a(at atVar, dn dnVar) {
        return atVar.a(dnVar, av.a[dnVar.ordinal()] != 1 ? 0 : 1);
    }

    private static List<Pair<Integer, Object>> a(List<dr> list, boolean z) {
        Pair pair;
        if (com.xiaomi.push.x.a(list)) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (dr drVar : list) {
            int iA = drVar.a();
            Cdo cdoA = Cdo.a(drVar.b());
            if (cdoA != null) {
                if (z && drVar.f327a) {
                    arrayList.add(new Pair(Integer.valueOf(iA), null));
                } else {
                    int i = av.f5509b[cdoA.ordinal()];
                    if (i == 1) {
                        pair = new Pair(Integer.valueOf(iA), Integer.valueOf(drVar.c()));
                    } else if (i == 2) {
                        pair = new Pair(Integer.valueOf(iA), Long.valueOf(drVar.m294a()));
                    } else if (i != 3) {
                        pair = i != 4 ? null : new Pair(Integer.valueOf(iA), Boolean.valueOf(drVar.g()));
                    } else {
                        pair = new Pair(Integer.valueOf(iA), drVar.m295a());
                    }
                    arrayList.add(pair);
                }
            }
        }
        return arrayList;
    }

    public static void a(at atVar, ec ecVar) {
        atVar.a(a(ecVar.a(), true));
        atVar.b();
    }

    public static void a(at atVar, ed edVar) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (dp dpVar : edVar.a()) {
            arrayList.add(new Pair<>(dpVar.m290a(), Integer.valueOf(dpVar.a())));
            List<Pair<Integer, Object>> listA = a(dpVar.f319a, false);
            if (!com.xiaomi.push.x.a(listA)) {
                arrayList2.addAll(listA);
            }
        }
        atVar.a(arrayList, arrayList2);
        atVar.b();
    }
}
