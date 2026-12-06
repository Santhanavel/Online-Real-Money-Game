package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.co;
import com.xiaomi.push.eb;
import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
final class w extends XMPushService.j {
    final /* synthetic */ eb a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f805a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    w(int i, XMPushService xMPushService, eb ebVar) {
        super(i);
        this.f805a = xMPushService;
        this.a = ebVar;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send ack message for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        Map<String, String> mapA = null;
        try {
            if (com.xiaomi.push.l.m439a((Context) this.f805a)) {
                try {
                    mapA = ac.a((Context) this.f805a, this.a);
                } catch (Throwable unused) {
                }
            }
            ad.a(this.f805a, v.a(this.f805a, this.a, mapA));
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.f805a.a(10, e2);
        }
    }
}
