package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class ca extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ca(XMPushService xMPushService, int i) {
        super(i);
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "disconnect for service destroy.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        if (this.a.f653a != null) {
            this.a.f653a.b(15, (Exception) null);
            this.a.f653a = null;
        }
    }
}
