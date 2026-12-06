package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.AvailabilityException;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class b3 {
    private final u.b.a<b<?>, com.google.android.gms.common.b> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u.b.a<b<?>, String> f3472b;
    private final com.google.android.gms.tasks.f<Map<b<?>, String>> c;
    private int d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f3473e;

    public final Set<b<?>> a() {
        return this.a.keySet();
    }

    public final void b(b<?> bVar, com.google.android.gms.common.b bVar2, String str) {
        this.a.put(bVar, bVar2);
        this.f3472b.put(bVar, str);
        this.d--;
        if (!bVar2.a0()) {
            this.f3473e = true;
        }
        if (this.d == 0) {
            if (!this.f3473e) {
                this.c.c(this.f3472b);
            } else {
                this.c.b(new AvailabilityException(this.a));
            }
        }
    }
}
