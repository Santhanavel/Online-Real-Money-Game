package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Status;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class t2 {
    public static final Status c = new Status(8, "The connection to Google Play services was lost");
    final Set<BasePendingResult<?>> a = Collections.synchronizedSet(Collections.newSetFromMap(new WeakHashMap()));

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final s2 f3530b = new s2(this);

    final void a(BasePendingResult<? extends com.google.android.gms.common.api.i> basePendingResult) {
        this.a.add(basePendingResult);
        basePendingResult.p(this.f3530b);
    }

    public final void b() {
        for (BasePendingResult basePendingResult : (BasePendingResult[]) this.a.toArray(new BasePendingResult[0])) {
            basePendingResult.p(null);
            if (basePendingResult.o()) {
                this.a.remove(basePendingResult);
            }
        }
    }
}
