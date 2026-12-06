package com.google.android.gms.common.api.internal;

import android.os.Looper;
import java.util.Collections;
import java.util.Iterator;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public class k {
    private final Set<j<?>> a = Collections.newSetFromMap(new WeakHashMap());

    public static <L> j<L> a(L l, Looper looper, String str) {
        com.google.android.gms.common.internal.r.l(l, "Listener must not be null");
        com.google.android.gms.common.internal.r.l(looper, "Looper must not be null");
        com.google.android.gms.common.internal.r.l(str, "Listener type must not be null");
        return new j<>(looper, l, str);
    }

    public static <L> j.a<L> b(L l, String str) {
        com.google.android.gms.common.internal.r.l(l, "Listener must not be null");
        com.google.android.gms.common.internal.r.l(str, "Listener type must not be null");
        com.google.android.gms.common.internal.r.h(str, "Listener type must not be empty");
        return new j.a<>(l, str);
    }

    public final void c() {
        Iterator<j<?>> it = this.a.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
        this.a.clear();
    }
}
