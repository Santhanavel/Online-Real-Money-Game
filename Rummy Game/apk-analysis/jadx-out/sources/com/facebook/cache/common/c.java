package com.facebook.cache.common;

import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: CacheKeyUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static String a(b bVar) {
        try {
            return bVar instanceof d ? c(((d) bVar).d().get(0)) : c(bVar);
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    public static List<String> b(b bVar) {
        ArrayList arrayList;
        try {
            if (bVar instanceof d) {
                List<b> listD = ((d) bVar).d();
                arrayList = new ArrayList(listD.size());
                for (int i = 0; i < listD.size(); i++) {
                    arrayList.add(c(listD.get(i)));
                }
            } else {
                arrayList = new ArrayList(1);
                arrayList.add(bVar.b() ? bVar.c() : c(bVar));
            }
            return arrayList;
        } catch (UnsupportedEncodingException e2) {
            throw new RuntimeException(e2);
        }
    }

    private static String c(b bVar) throws UnsupportedEncodingException {
        return com.facebook.common.util.b.a(bVar.c().getBytes("UTF-8"));
    }
}
