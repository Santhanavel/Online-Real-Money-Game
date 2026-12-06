package com.google.android.gms.measurement.internal;

import android.os.Bundle;
import com.facebook.react.views.scroll.ReactScrollViewHelper;

/* JADX INFO: compiled from: com.google.android.gms:play-services-measurement@@21.0.0 */
/* JADX INFO: loaded from: classes2.dex */
final class oa implements Runnable {
    final /* synthetic */ String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f3963b = "_err";
    final /* synthetic */ Bundle c;
    final /* synthetic */ pa d;

    oa(pa paVar, String str, String str2, Bundle bundle) {
        this.d = paVar;
        this.a = str;
        this.c = bundle;
    }

    @Override // java.lang.Runnable
    public final void run() {
        w wVarW0 = this.d.a.f0().w0(this.a, this.f3963b, this.c, ReactScrollViewHelper.AUTO, this.d.a.c().a(), false, true);
        ua uaVar = this.d.a;
        com.google.android.gms.common.internal.r.k(wVarW0);
        uaVar.j(wVarW0, this.a);
    }
}
