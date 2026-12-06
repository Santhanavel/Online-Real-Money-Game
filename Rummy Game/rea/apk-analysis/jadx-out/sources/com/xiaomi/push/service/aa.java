package com.xiaomi.push.service;

import android.content.Context;
import com.xiaomi.push.co;
import com.xiaomi.push.eb;

/* JADX INFO: loaded from: classes3.dex */
final class aa extends XMPushService.j {
    final /* synthetic */ eb a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ XMPushService f687a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ String f688a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final /* synthetic */ String f5502b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    aa(int i, XMPushService xMPushService, eb ebVar, String str, String str2) {
        super(i);
        this.f687a = xMPushService;
        this.a = ebVar;
        this.f688a = str;
        this.f5502b = str2;
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    public String a() {
        return "send wrong message ack for message.";
    }

    @Override // com.xiaomi.push.service.XMPushService.j
    /* JADX INFO: renamed from: a */
    public void mo267a() {
        try {
            eb ebVarA = v.a((Context) this.f687a, this.a);
            ebVarA.f440a.a("error", this.f688a);
            ebVarA.f440a.a("reason", this.f5502b);
            ad.a(this.f687a, ebVarA);
        } catch (co e2) {
            com.xiaomi.channel.commonutils.logger.b.a(e2);
            this.f687a.a(10, e2);
        }
    }
}
