package com.xiaomi.push.service;

import com.xiaomi.mipush.sdk.ErrorCode;

/* JADX INFO: loaded from: classes3.dex */
final class af implements az.b.a {
    final /* synthetic */ XMPushService a;

    af(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.service.az.b.a
    public void a(az.c cVar, az.c cVar2, int i) {
        if (cVar2 == az.c.binded) {
            u.a(this.a);
            u.b(this.a);
        } else if (cVar2 == az.c.unbind) {
            com.xiaomi.channel.commonutils.logger.b.m28a("onChange unbind");
            u.a(this.a, ErrorCode.ERROR_SERVICE_UNAVAILABLE, " the push is not connected.");
        }
    }
}
