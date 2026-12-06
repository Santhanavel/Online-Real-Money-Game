package com.xiaomi.mipush.sdk;

import android.content.Context;
import android.content.Intent;

/* JADX INFO: loaded from: classes3.dex */
final class s implements Runnable {
    final /* synthetic */ Context a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Intent f79a;

    s(Context context, Intent intent) {
        this.a = context;
        this.f79a = intent;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            this.a.startService(this.f79a);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a(e2.getMessage());
        }
    }
}
