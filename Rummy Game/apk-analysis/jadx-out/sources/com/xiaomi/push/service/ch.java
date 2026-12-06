package com.xiaomi.push.service;

import android.database.ContentObserver;
import android.os.Handler;
import com.xiaomi.push.service.XMPushService.g;

/* JADX INFO: loaded from: classes3.dex */
class ch extends ContentObserver {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ch(XMPushService xMPushService, Handler handler) {
        super(handler);
        this.a = xMPushService;
    }

    @Override // android.database.ContentObserver
    public void onChange(boolean z) {
        super.onChange(z);
        boolean zM465g = this.a.m465g();
        com.xiaomi.channel.commonutils.logger.b.m28a("ExtremePowerMode:" + zM465g);
        if (!zM465g) {
            this.a.a(true);
        } else {
            XMPushService xMPushService = this.a;
            xMPushService.a(xMPushService.new g(23, null));
        }
    }
}
