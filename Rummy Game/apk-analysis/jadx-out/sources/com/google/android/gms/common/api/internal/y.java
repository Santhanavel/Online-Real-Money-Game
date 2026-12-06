package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;

/* JADX INFO: compiled from: com.google.android.gms:play-services-base@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class y implements OnCompleteListener {
    final /* synthetic */ com.google.android.gms.tasks.f a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ z f3544b;

    y(z zVar, com.google.android.gms.tasks.f fVar) {
        this.f3544b = zVar;
        this.a = fVar;
    }

    @Override // com.google.android.gms.tasks.OnCompleteListener
    public final void onComplete(Task task) {
        this.f3544b.f3546b.remove(this.a);
    }
}
