package com.xiaomi.push.service;

import com.xiaomi.push.co;

/* JADX INFO: loaded from: classes3.dex */
class bl extends XMPushService.j {
    private com.xiaomi.push.bt a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f749a;

    public bl(XMPushService xMPushService, com.xiaomi.push.bt btVar) {
        super(4);
        this.f749a = null;
        this.f749a = xMPushService;
        this.a = btVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send a message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            if (this.a != null) {
                this.f749a.a(this.a);
            }
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.f749a.a(10, e2);
        }
    }
}
