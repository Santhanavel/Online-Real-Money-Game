package com.xiaomi.push.service;

import com.xiaomi.push.dk;
import com.xiaomi.push.ee;
import com.xiaomi.push.ep;

/* JADX INFO: loaded from: classes3.dex */
final class bw implements Runnable {
    final /* synthetic */ ee a;

    bw(ee eeVar) {
        this.a = eeVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        byte[] bArrA = ep.a(ad.a(this.a.c(), this.a.b(), this.a, dk.Notification));
        if (bv.a instanceof XMPushService) {
            ((XMPushService) bv.a).a(this.a.c(), bArrA, true);
        } else {
            com.xiaomi.channel.commonutils.logger.b.m28a("UNDatas UploadNotificationDatas failed because not xmsf");
        }
    }
}
