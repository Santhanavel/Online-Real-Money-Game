package com.xiaomi.push;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.TimeUnit;

/* JADX INFO: loaded from: classes3.dex */
public class ae {
    private int a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private Handler f91a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private a f92a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile b f93a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private volatile boolean f94a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f5352b;

    private class a extends Thread {

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private final LinkedBlockingQueue<b> f95a;

        public a() {
            super("PackageProcessor");
            this.f95a = new LinkedBlockingQueue<>();
        }

        private void a(int i, b bVar) {
            try {
                ae.this.f91a.sendMessage(ae.this.f91a.obtainMessage(i, bVar));
            } catch (Exception e2) {
                com.xiaomi.channel.commonutils.logger.b.a(e2);
            }
        }

        public void a(b bVar) {
            try {
                this.f95a.add(bVar);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // java.lang.Thread, java.lang.Runnable
        public void run() {
            long j = ae.this.a > 0 ? ae.this.a : Long.MAX_VALUE;
            while (!ae.this.f94a) {
                try {
                    b bVarPoll = this.f95a.poll(j, TimeUnit.SECONDS);
                    ae.this.f93a = bVarPoll;
                    if (bVarPoll != null) {
                        a(0, bVarPoll);
                        bVarPoll.b();
                        a(1, bVarPoll);
                    } else if (ae.this.a > 0) {
                        ae.this.a();
                    }
                } catch (InterruptedException e2) {
                    com.xiaomi.channel.commonutils.logger.b.a(e2);
                }
            }
        }
    }

    public static abstract class b {
        public void a() {
        }

        public abstract void b();

        public void c() {
        }
    }

    public ae() {
        this(false);
    }

    public ae(boolean z) {
        this(z, 0);
    }

    public ae(boolean z, int i) {
        this.f91a = null;
        this.f94a = false;
        this.a = 0;
        this.f91a = new af(this, Looper.getMainLooper());
        this.f5352b = z;
        this.a = i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void a() {
        this.f92a = null;
        this.f94a = true;
    }

    public synchronized void a(b bVar) {
        if (this.f92a == null) {
            a aVar = new a();
            this.f92a = aVar;
            aVar.setDaemon(this.f5352b);
            this.f94a = false;
            this.f92a.start();
        }
        this.f92a.a(bVar);
    }

    public void a(b bVar, long j) {
        this.f91a.postDelayed(new ag(this, bVar), j);
    }
}
