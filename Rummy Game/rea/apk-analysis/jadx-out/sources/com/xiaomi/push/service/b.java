package com.xiaomi.push.service;

import com.xiaomi.push.dk;
import com.xiaomi.push.ee;
import com.xiaomi.push.ep;
import java.lang.ref.WeakReference;

/* JADX INFO: loaded from: classes3.dex */
public class b extends com.xiaomi.push.ab.a {
    private ee a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private WeakReference<XMPushService> f740a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private boolean f741a;

    public b(ee eeVar, WeakReference<XMPushService> weakReference, boolean z) {
        this.f741a = false;
        this.a = eeVar;
        this.f740a = weakReference;
        this.f741a = z;
    }

    @Override // com.xiaomi.push.ab.a
    public String a() {
        return "22";
    }

    @Override // java.lang.Runnable
    public void run() {
        XMPushService xMPushService;
        WeakReference<XMPushService> weakReference = this.f740a;
        if (weakReference == null || this.a == null || (xMPushService = weakReference.get()) == null) {
            return;
        }
        this.a.a(aw.a());
        this.a.a(false);
        com.xiaomi.channel.commonutils.logger.b.c("MoleInfo aw_ping : send aw_Ping msg " + this.a.m357a());
        try {
            String strC = this.a.c();
            xMPushService.a(strC, ep.a(ad.a(strC, this.a.b(), this.a, dk.Notification)), this.f741a);
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.d("MoleInfo aw_ping : send help app ping error" + e2.toString());
        }
    }
}
