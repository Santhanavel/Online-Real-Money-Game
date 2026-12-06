package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
class cm extends XMPushService.j {
    final /* synthetic */ ck a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ Exception f271a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ int f5399b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cm(ck ckVar, int i, int i2, Exception exc) {
        super(i);
        this.a = ckVar;
        this.f5399b = i2;
        this.f271a = exc;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "shutdown the connection. " + this.f5399b + ", " + this.f271a;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        this.a.f5396b.a(this.f5399b, this.f271a);
    }
}
