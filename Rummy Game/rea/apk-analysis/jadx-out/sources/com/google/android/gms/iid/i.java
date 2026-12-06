package com.google.android.gms.iid;

import android.content.Intent;

/* JADX INFO: loaded from: classes2.dex */
final class i implements Runnable {
    private final /* synthetic */ Intent a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final /* synthetic */ Intent f3639b;
    private final /* synthetic */ zze c;

    i(zze zzeVar, Intent intent, Intent intent2) {
        this.c = zzeVar;
        this.a = intent;
        this.f3639b = intent2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        this.c.a(this.a);
        this.c.c(this.f3639b);
    }
}
