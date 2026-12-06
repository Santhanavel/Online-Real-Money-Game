package com.google.android.gms.internal.measurement;

import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-base@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class fa {
    private static final fa c = new fa();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap f3694b = new ConcurrentHashMap();
    private final ja a = new p9();

    private fa() {
    }

    public static fa a() {
        return c;
    }

    public final ia b(Class cls) {
        b9.f(cls, "messageType");
        ia iaVarA = (ia) this.f3694b.get(cls);
        if (iaVarA == null) {
            iaVarA = this.a.a(cls);
            b9.f(cls, "messageType");
            b9.f(iaVarA, "schema");
            ia iaVar = (ia) this.f3694b.putIfAbsent(cls, iaVarA);
            if (iaVar != null) {
                return iaVar;
            }
        }
        return iaVarA;
    }
}
