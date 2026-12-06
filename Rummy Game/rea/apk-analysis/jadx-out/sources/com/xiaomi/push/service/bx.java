package com.xiaomi.push.service;

import com.xiaomi.push.cu;
import com.xiaomi.push.service.XMPushService.d;
import com.xiaomi.push.service.XMPushService.m;

/* JADX INFO: loaded from: classes3.dex */
class bx implements com.xiaomi.push.ci {
    final /* synthetic */ XMPushService a;

    bx(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.ci
    public void a(com.xiaomi.push.bt btVar) {
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.new d(btVar));
    }

    @Override // com.xiaomi.push.ci
    public void a(cu cuVar) {
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.new m(cuVar));
    }
}
