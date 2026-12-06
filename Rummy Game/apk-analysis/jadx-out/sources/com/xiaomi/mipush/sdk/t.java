package com.xiaomi.mipush.sdk;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
final class t implements Runnable {
    final /* synthetic */ Context a;

    t(Context context) {
        this.a = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        MessageHandleService.c(this.a);
    }
}
