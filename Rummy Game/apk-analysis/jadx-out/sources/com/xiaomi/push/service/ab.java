package com.xiaomi.push.service;

import com.xiaomi.push.co;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.dx;
import com.xiaomi.push.eb;
import com.xiaomi.push.ee;

/* JADX INFO: loaded from: classes3.dex */
final class ab extends XMPushService.j {
    final /* synthetic */ eb a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ ee f689a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f690a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ab(int i, ee eeVar, eb ebVar, XMPushService xMPushService) {
        super(i);
        this.f689a = eeVar;
        this.a = ebVar;
        this.f690a = xMPushService;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for clear push message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            dx dxVar = new dx();
            dxVar.c(dq.CancelPushMessageACK.f321a);
            dxVar.a(this.f689a.m357a());
            dxVar.a(this.f689a.a());
            dxVar.b(this.f689a.b());
            dxVar.e(this.f689a.c());
            dxVar.a(0L);
            dxVar.d("success clear push message.");
            ad.a(this.f690a, ad.b(this.a.b(), this.a.m343a(), dxVar, dk.Notification));
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.d("clear push message. " + e2);
            this.f690a.a(10, e2);
        }
    }
}
