package com.google.android.gms.common.internal;

import android.content.Intent;
import androidx.fragment.app.Fragment;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class h0 extends j0 {
    final /* synthetic */ Intent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ Fragment f3579b;
    final /* synthetic */ int c;

    h0(Intent intent, Fragment fragment, int i) {
        this.a = intent;
        this.f3579b = fragment;
        this.c = i;
    }

    @Override // com.google.android.gms.common.internal.j0
    public final void a() {
        Intent intent = this.a;
        if (intent != null) {
            this.f3579b.startActivityForResult(intent, this.c);
        }
    }
}
