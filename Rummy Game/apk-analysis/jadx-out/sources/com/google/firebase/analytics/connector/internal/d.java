package com.google.firebase.analytics.connector.internal;

import java.util.HashSet;
import java.util.Set;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-api@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
public final class d {
    final Set a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.firebase.analytics.a.a.b f4439b;
    private final com.google.android.gms.measurement.a.a c;
    private final c d;

    public d(com.google.android.gms.measurement.a.a aVar, com.google.firebase.analytics.a.a.b bVar) {
        this.f4439b = bVar;
        this.c = aVar;
        c cVar = new c(this);
        this.d = cVar;
        this.c.f(cVar);
        this.a = new HashSet();
    }
}
