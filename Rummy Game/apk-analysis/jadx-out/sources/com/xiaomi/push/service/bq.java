package com.xiaomi.push.service;

import java.util.Iterator;

/* JADX INFO: loaded from: classes3.dex */
class bq implements Runnable {
    final /* synthetic */ bp a;

    bq(bp bpVar) {
        this.a = bpVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            Iterator it = this.a.f758a.values().iterator();
            while (it.hasNext()) {
                ((bp.a) it.next()).run();
            }
        } catch (Exception e2) {
            com.xiaomi.channel.commonutils.logger.b.m28a("Sync job exception :" + e2.getMessage());
        }
        this.a.f759a = false;
    }
}
