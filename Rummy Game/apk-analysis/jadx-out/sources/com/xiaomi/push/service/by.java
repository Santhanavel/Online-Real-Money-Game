package com.xiaomi.push.service;

import android.content.Context;

/* JADX INFO: loaded from: classes3.dex */
class by extends XMPushService.j {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f766a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ byte[] f767a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f5523b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    by(XMPushService xMPushService, int i, int i2, String str, byte[] bArr) {
        super(i);
        this.a = xMPushService;
        this.f5523b = i2;
        this.f766a = str;
        this.f767a = bArr;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "clear account cache.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        r.m556a((Context) this.a);
        az.a().m515a("5");
        com.xiaomi.push.w.a(this.f5523b);
        this.a.f654a.c(com.xiaomi.push.cf.a());
        com.xiaomi.channel.commonutils.logger.b.m28a("clear account and start registration. " + this.f766a);
        this.a.a(this.f767a, this.f766a);
    }
}
