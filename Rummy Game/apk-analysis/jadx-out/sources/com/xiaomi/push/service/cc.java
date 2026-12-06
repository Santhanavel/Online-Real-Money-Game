package com.xiaomi.push.service;

/* JADX INFO: loaded from: classes3.dex */
class cc implements Runnable {
    final /* synthetic */ XMPushService a;

    cc(XMPushService xMPushService) {
        this.a = xMPushService;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.a.f669a = true;
        try {
            com.xiaomi.channel.commonutils.logger.b.m28a("try to trigger the wifi digest broadcast.");
            Object systemService = this.a.getApplicationContext().getSystemService("MiuiWifiService");
            if (systemService != null) {
                com.xiaomi.push.am.b(systemService, "sendCurrentWifiDigestInfo", new Object[0]);
            }
        } catch (Throwable unused) {
        }
    }
}
