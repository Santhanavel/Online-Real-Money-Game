package com.xiaomi.push.service;

import android.content.Context;
import com.gameskraft.rummyculture.BuildConfig;
import com.xiaomi.push.co;
import com.xiaomi.push.eb;

/* JADX INFO: loaded from: classes3.dex */
final class x extends XMPushService.j {
    final /* synthetic */ eb a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f806a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    x(int i, XMPushService xMPushService, eb ebVar) {
        super(i);
        this.f806a = xMPushService;
        this.a = ebVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for obsleted message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            eb ebVarA = v.a((Context) this.f806a, this.a);
            ebVarA.m342a().a("message_obsleted", BuildConfig.DISABLE_CONSOLE);
            ad.a(this.f806a, ebVarA);
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.f806a.a(10, e2);
        }
    }
}
