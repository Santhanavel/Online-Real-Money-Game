package com.xiaomi.push;

import com.xiaomi.push.service.XMPushService;

/* JADX INFO: loaded from: classes3.dex */
class cl extends XMPushService.j {
    final /* synthetic */ long a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ck f270a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ long f5398b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cl(ck ckVar, int i, long j, long j2) {
        super(i);
        this.f270a = ckVar;
        this.a = j;
        this.f5398b = j2;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "check the ping-pong." + this.f5398b;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void mo267a() {
        Thread.yield();
        if (!this.f270a.m260c() || this.f270a.a(this.a)) {
            return;
        }
        com.xiaomi.push.service.n.a(this.f270a.f5396b).m541b();
        this.f270a.f5396b.a(22, (Exception) null);
    }
}
