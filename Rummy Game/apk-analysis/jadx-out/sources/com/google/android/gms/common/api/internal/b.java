package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.a.d;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
public final class b<O extends com.google.android.gms.common.api.a.d> {
    private final int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.gms.common.api.a<O> f3468b;
    private final O c;
    private final String d;

    private b(com.google.android.gms.common.api.a<O> aVar, O o, String str) {
        this.f3468b = aVar;
        this.c = o;
        this.d = str;
        this.a = com.google.android.gms.common.internal.p.c(aVar, o, str);
    }

    public static <O extends com.google.android.gms.common.api.a.d> b<O> a(com.google.android.gms.common.api.a<O> aVar, O o, String str) {
        return new b<>(aVar, o, str);
    }

    public final String b() {
        return this.f3468b.d();
    }

    public final boolean equals(Object obj) {
        if (obj == null) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return com.google.android.gms.common.internal.p.b(this.f3468b, bVar.f3468b) && com.google.android.gms.common.internal.p.b(this.c, bVar.c) && com.google.android.gms.common.internal.p.b(this.d, bVar.d);
    }

    public final int hashCode() {
        return this.a;
    }
}
