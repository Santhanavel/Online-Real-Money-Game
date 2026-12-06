package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.XMPushService.g;

/* JADX INFO: loaded from: classes3.dex */
class ci extends ContentObserver {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ci(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM466h = this.a.m466h();
        com.xiaomi.channel.commonutils.logger.b.m28a("SuperPowerMode:" + zM466h);
        this.a.e();
        if (!zM466h) {
            this.a.a(true);
        } else {
            XMPushService xMPushService = this.a;
            xMPushService.a(xMPushService.new g(24, null));
        }
    }
}
