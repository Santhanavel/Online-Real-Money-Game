package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.co;
import com.xiaomi.push.eb;

/* JADX INFO: loaded from: classes3.dex */
final class z extends XMPushService.j {
    final /* synthetic */ eb a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f808a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f809a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    z(int i, XMPushService xMPushService, eb ebVar, String str) {
        super(i);
        this.f808a = xMPushService;
        this.a = ebVar;
        this.f809a = str;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send app absent ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            eb ebVarA = v.a((Context) this.f808a, this.a);
            ebVarA.m342a().a("absent_target_package", this.f809a);
            ad.a(this.f808a, ebVarA);
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.f808a.a(10, e2);
        }
    }
}
