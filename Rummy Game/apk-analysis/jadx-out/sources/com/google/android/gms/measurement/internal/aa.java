package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.google.android.gms.internal.measurement.cd;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class aa {
    protected long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected long f3846b;
    private final p c;
    final /* synthetic */ ca d;

    public aa(ca caVar) {
        this.d = caVar;
        this.c = new z9(this, this.d.a);
        long jC = caVar.a.c().c();
        this.a = jC;
        this.f3846b = jC;
    }

    final void a() {
        this.c.b();
        this.a = 0L;
        this.f3846b = 0L;
    }

    final void b(long j) {
        this.c.b();
    }

    final void c(long j) {
        this.d.h();
        this.c.b();
        this.a = j;
        this.f3846b = j;
    }

    public final boolean d(boolean z, boolean z2, long j) {
        this.d.h();
        this.d.i();
        cd.b();
        if (!this.d.a.z().B(null, r3.f0) || this.d.a.o()) {
            this.d.a.F().o.b(this.d.a.c().a());
        }
        long j2 = j - this.a;
        if (!z && j2 < 1000) {
            this.d.a.b().v().b("Screen exposed for less than 1000 ms. Event not sent. time", Long.valueOf(j2));
            return false;
        }
        if (!z2) {
            j2 = j - this.f3846b;
            this.f3846b = j;
        }
        this.d.a.b().v().b("Recording user engagement, ms", Long.valueOf(j2));
        Bundle bundle = new Bundle();
        bundle.putLong("_et", j2);
        cb.y(this.d.a.K().t(!this.d.a.z().D()), bundle, true);
        if (!z2) {
            this.d.a.I().v(ReactScrollViewHelper.AUTO, "_e", bundle);
        }
        this.a = j;
        this.c.b();
        this.c.d(3600000L);
        return true;
    }
}
