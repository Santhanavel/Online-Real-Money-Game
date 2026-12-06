package com.clevertap.android.sdk.task;

import com.clevertap.android.sdk.n;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: CTExecutorFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class a {
    private static final Map<String, b> a = Collections.synchronizedMap(new HashMap());

    public static b a(n nVar) {
        if (nVar == null) {
            throw new IllegalArgumentException("Can't create task for null config");
        }
        b bVar = a.get(nVar.d());
        if (bVar == null) {
            synchronized (a.class) {
                bVar = a.get(nVar.d());
                if (bVar == null) {
                    bVar = new b(nVar);
                    a.put(nVar.d(), bVar);
                }
            }
        }
        return bVar;
    }
}
