package com.xiaomi.push.service;

import android.content.Context;
import android.text.TextUtils;
import com.xiaomi.push.dk;
import com.xiaomi.push.dq;
import com.xiaomi.push.ee;
import com.xiaomi.push.ep;
import java.util.HashMap;

/* JADX INFO: loaded from: classes3.dex */
final class ae extends bp.a {
    final /* synthetic */ XMPushService a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    final /* synthetic */ q f692a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    ae(String str, long j, XMPushService xMPushService, q qVar) {
        super(str, j);
        this.a = xMPushService;
        this.f692a = qVar;
    }

    @Override // com.xiaomi.push.service.bp.a
    void a(bp bpVar) {
        String strA = bpVar.a("GAID", "gaid");
        String strB = com.xiaomi.push.i.b((Context) this.a);
        if (TextUtils.isEmpty(strB) || TextUtils.equals(strA, strB)) {
            return;
        }
        bpVar.a("GAID", "gaid", strB);
        ee eeVar = new ee();
        eeVar.b(this.f692a.d);
        eeVar.c(dq.ClientInfoUpdate.f321a);
        eeVar.a(aw.a());
        eeVar.a(new HashMap());
        eeVar.m358a().put("gaid", strB);
        byte[] bArrA = ep.a(ad.a(this.a.getPackageName(), this.f692a.d, eeVar, dk.Notification));
        XMPushService xMPushService = this.a;
        xMPushService.a(xMPushService.getPackageName(), bArrA, true);
    }
}
