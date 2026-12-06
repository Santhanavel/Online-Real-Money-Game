package com.xiaomi.push.service;

import com.xiaomi.push.co;

/* JADX INFO: loaded from: classes3.dex */
class bz extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f768a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f769a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    bz(XMPushService xMPushService, int i, String str, byte[] bArr) {
        super(i);
        this.a = xMPushService;
        this.f768a = str;
        this.f769a = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send mi push message";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            ad.a(this.a, this.f768a, this.f769a);
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.a.a(10, e2);
        }
    }
}
