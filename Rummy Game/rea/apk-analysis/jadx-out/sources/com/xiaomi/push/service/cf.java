package com.xiaomi.push.service;

import java.util.Map;

/* JADX INFO: loaded from: classes3.dex */
class cf extends com.xiaomi.push.cf {
    final /* synthetic */ XMPushService a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    cf(XMPushService xMPushService, Map map, int i, String str, com.xiaomi.push.ch chVar) {
        super(map, i, str, chVar);
        this.a = xMPushService;
    }

    @Override // com.xiaomi.push.cf
    /* JADX INFO: renamed from: a */
    public byte[] mo263a() {
        try {
            com.xiaomi.push.bh.b bVar = new com.xiaomi.push.bh.b();
            bVar.a(bn.a().m526a());
            return bVar.m335a();
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("getOBBString err: " + e2.toString());
            return null;
        }
    }
}
