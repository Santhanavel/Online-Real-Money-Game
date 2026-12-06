package com.xiaomi.push.service;

import com.google.logging.type.LogSeverity;
import com.reactnativecommunity.webview.RNCWebViewManager;
import com.xiaomi.push.service.XMPushService.e;

/* JADX INFO: loaded from: classes3.dex */
class bi {
    private static int d = 300000;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private XMPushService f747a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f5521b = 0;
    private int c = 0;
    private int a = LogSeverity.ERROR_VALUE;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private long f746a = 0;

    public bi(XMPushService xMPushService) {
        this.f747a = xMPushService;
    }

    private int a() {
        if (this.f5521b > 8) {
            return 300000;
        }
        double dRandom = (Math.random() * 2.0d) + 1.0d;
        int i = this.f5521b;
        if (i > 4) {
            return (int) (dRandom * 60000.0d);
        }
        if (i > 1) {
            return (int) (dRandom * 10000.0d);
        }
        if (this.f746a == 0) {
            return 0;
        }
        if (System.currentTimeMillis() - this.f746a >= 310000) {
            this.a = RNCWebViewManager.COMMAND_CLEAR_FORM_DATA;
            this.c = 0;
            return 0;
        }
        int i2 = this.a;
        int i3 = d;
        if (i2 >= i3) {
            return i2;
        }
        int i4 = this.c + 1;
        this.c = i4;
        if (i4 >= 4) {
            return i3;
        }
        this.a = (int) (((double) i2) * 1.5d);
        return i2;
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m522a() {
        this.f746a = System.currentTimeMillis();
        this.f747a.a(1);
        this.f5521b = 0;
    }

    public void a(boolean z) {
        if (!this.f747a.m471a()) {
            com.xiaomi.channel.commonutils.logger.b.c("should not reconnect as no client or network.");
            return;
        }
        if (z) {
            if (!this.f747a.m472a(1)) {
                this.f5521b++;
            }
            this.f747a.a(1);
            XMPushService xMPushService = this.f747a;
            xMPushService.getClass();
            xMPushService.a(xMPushService.new e());
            return;
        }
        if (this.f747a.m472a(1)) {
            return;
        }
        int iA = a();
        this.f5521b++;
        com.xiaomi.channel.commonutils.logger.b.m28a("schedule reconnect in " + iA + "ms");
        XMPushService xMPushService2 = this.f747a;
        xMPushService2.getClass();
        xMPushService2.a(xMPushService2.new e(), (long) iA);
        if (this.f5521b == 2) {
            aj.b();
        }
        if (this.f5521b == 3) {
            aj.a();
        }
    }
}
