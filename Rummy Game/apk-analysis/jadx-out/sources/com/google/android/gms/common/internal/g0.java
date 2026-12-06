package com.google.android.gms.common.internal;

import android.app.Activity;
import android.content.Intent;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class g0 extends j0 {
    final /* synthetic */ Intent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Activity f3578b;
    final /* synthetic */ int c;

    g0(Intent intent, Activity activity, int i) {
        this.a = intent;
        this.f3578b = activity;
        this.c = i;
    }

    @Override // com.google.android.gms.common.internal.j0
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.f3578b.startActivityForResult(intent, this.c);
        }
    }
}
