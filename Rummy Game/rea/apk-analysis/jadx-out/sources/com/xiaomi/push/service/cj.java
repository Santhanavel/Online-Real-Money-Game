package com.xiaomi.push.service;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
class cj extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cj(XMPushService xMPushService, int i) {
        super(i);
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "prepare the mi push account.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        ad.a(this.a);
        if (com.xiaomi.push.al.m94a((Context) this.a)) {
            this.a.a(true);
        }
    }
}
