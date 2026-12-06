package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;

/* JADX INFO: compiled from: com.google.android.gms:play-services-auth@@20.2.0 */
/* JADX INFO: loaded from: classes2.dex */
final class x implements androidx.loader.a.a.InterfaceC0061a {
    final /* synthetic */ SignInHubActivity a;

    /* synthetic */ x(SignInHubActivity signInHubActivity, w wVar) {
        this.a = signInHubActivity;
    }

    @Override // androidx.loader.a.a.InterfaceC0061a
    public final /* bridge */ /* synthetic */ void a(androidx.loader.content.c cVar, Object obj) {
        SignInHubActivity signInHubActivity = this.a;
        signInHubActivity.setResult(signInHubActivity.d, signInHubActivity.f3431e);
        this.a.finish();
    }

    @Override // androidx.loader.a.a.InterfaceC0061a
    public final androidx.loader.content.c b(int i, Bundle bundle) {
        return new g(this.a, com.google.android.gms.common.api.d.i());
    }

    @Override // androidx.loader.a.a.InterfaceC0061a
    public final void c(androidx.loader.content.c cVar) {
    }
}
