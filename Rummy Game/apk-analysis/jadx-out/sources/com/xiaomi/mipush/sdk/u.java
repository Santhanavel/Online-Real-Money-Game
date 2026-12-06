package com.xiaomi.mipush.sdk;

/* JADX INFO: loaded from: classes3.dex */
class u implements Runnable {
    final /* synthetic */ NotificationClickedActivity a;

    u(NotificationClickedActivity notificationClickedActivity) {
        this.a = notificationClickedActivity;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.xiaomi.channel.commonutils.logger.b.m28a("clicked activity finish by timeout.");
        this.a.finish();
    }
}
