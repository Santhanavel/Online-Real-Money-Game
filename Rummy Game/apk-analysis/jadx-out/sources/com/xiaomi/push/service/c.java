package com.xiaomi.push.service;

import com.xiaomi.push.co;

/* JADX INFO: loaded from: classes3.dex */
class c extends XMPushService.j {
    private XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private com.xiaomi.push.bt[] f770a;

    public c(XMPushService xMPushService, com.xiaomi.push.bt[] btVarArr) {
        super(4);
        this.a = null;
        this.a = xMPushService;
        this.f770a = btVarArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "batch send message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            if (this.f770a != null) {
                this.a.a(this.f770a);
            }
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.a.a(10, e2);
        }
    }
}
