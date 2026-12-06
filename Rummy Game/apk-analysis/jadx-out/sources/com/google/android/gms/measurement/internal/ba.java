package com.google.android.gms.measurement.internal;

import android.app.ActivityManager;
import android.os.Bundle;
import android.text.TextUtils;
import com.facebook.react.views.scroll.ReactScrollViewHelper;
import com.google.android.gms.internal.measurement.he;
import com.google.android.gms.internal.measurement.qc;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement-impl@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class ba {
    final /* synthetic */ ca a;

    ba(ca caVar) {
        this.a = caVar;
    }

    final void a() {
        this.a.h();
        if (this.a.a.F().v(this.a.a.c().a())) {
            this.a.a.F().l.a(true);
            ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
            ActivityManager.getMyMemoryState(runningAppProcessInfo);
            if (runningAppProcessInfo.importance == 100) {
                this.a.a.b().v().a("Detected application was in foreground");
                c(this.a.a.c().a(), false);
            }
        }
    }

    final void b(long j, boolean z) {
        this.a.h();
        this.a.s();
        if (this.a.a.F().v(j)) {
            this.a.a.F().l.a(true);
            he.b();
            if (this.a.a.z().B(null, r3.G0)) {
                this.a.a.B().v();
            }
        }
        this.a.a.F().o.b(j);
        if (this.a.a.F().l.b()) {
            c(j, z);
        }
    }

    final void c(long j, boolean z) {
        this.a.h();
        if (this.a.a.o()) {
            this.a.a.F().o.b(j);
            this.a.a.b().v().b("Session started, time", Long.valueOf(this.a.a.c().c()));
            Long lValueOf = Long.valueOf(j / 1000);
            this.a.a.I().O(ReactScrollViewHelper.AUTO, "_sid", lValueOf, j);
            this.a.a.F().l.a(false);
            Bundle bundle = new Bundle();
            bundle.putLong("_sid", lValueOf.longValue());
            if (this.a.a.z().B(null, r3.b0) && z) {
                bundle.putLong("_aib", 1L);
            }
            this.a.a.I().w(ReactScrollViewHelper.AUTO, "_s", j, bundle);
            qc.b();
            if (this.a.a.z().B(null, r3.e0)) {
                String strA = this.a.a.F().f4015t.a();
                if (TextUtils.isEmpty(strA)) {
                    return;
                }
                Bundle bundle2 = new Bundle();
                bundle2.putString("_ffr", strA);
                this.a.a.I().w(ReactScrollViewHelper.AUTO, "_ssr", j, bundle2);
            }
        }
    }
}
