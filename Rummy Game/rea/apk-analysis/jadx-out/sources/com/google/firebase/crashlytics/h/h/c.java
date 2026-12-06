package com.google.firebase.crashlytics.h.h;

import android.os.Bundle;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: BlockingAnalyticsEventLogger.java */
/* JADX INFO: loaded from: classes2.dex */
public class c implements b, a {
    private final e a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final int f4480b;
    private final TimeUnit c;
    private final Object d = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private CountDownLatch f4481e;

    public c(e eVar, int i, TimeUnit timeUnit) {
        this.a = eVar;
        this.f4480b = i;
        this.c = timeUnit;
    }

    @Override // com.google.firebase.crashlytics.h.h.a
    public void a(String str, Bundle bundle) {
        synchronized (this.d) {
            com.google.firebase.crashlytics.h.f.f().i("Logging event " + str + " to Firebase Analytics with params " + bundle);
            this.f4481e = new CountDownLatch(1);
            this.a.a(str, bundle);
            com.google.firebase.crashlytics.h.f.f().i("Awaiting app exception callback from Analytics...");
            try {
                if (this.f4481e.await(this.f4480b, this.c)) {
                    com.google.firebase.crashlytics.h.f.f().i("App exception callback received from Analytics listener.");
                } else {
                    com.google.firebase.crashlytics.h.f.f().k("Timeout exceeded while awaiting app exception callback from Analytics listener.");
                }
            } catch (InterruptedException unused) {
                com.google.firebase.crashlytics.h.f.f().d("Interrupted while awaiting app exception callback from Analytics listener.");
            }
            this.f4481e = null;
        }
    }

    @Override // com.google.firebase.crashlytics.h.h.b
    public void l(String str, Bundle bundle) {
        CountDownLatch countDownLatch = this.f4481e;
        if (countDownLatch != null && "_ae".equals(str)) {
            countDownLatch.countDown();
        }
    }
}
