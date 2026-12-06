package com.squareup.picasso;

import android.graphics.Bitmap;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;

/* JADX INFO: compiled from: Stats.java */
/* JADX INFO: loaded from: classes3.dex */
class v {
    final HandlerThread a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final d f5220b;
    final Handler c;
    long d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    long f5221e;
    long f;
    long g;
    long h;
    long i;
    long j;
    long k;
    int l;
    int m;
    int n;

    /* JADX INFO: compiled from: Stats.java */
    private static class a extends Handler {
        private final v a;

        /* JADX INFO: renamed from: com.squareup.picasso.v$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Stats.java */
        class RunnableC0304a implements Runnable {
            final /* synthetic */ Message a;

            RunnableC0304a(a aVar, Message message) {
                this.a = message;
            }

            @Override // java.lang.Runnable
            public void run() {
                throw new AssertionError("Unhandled stats message." + this.a.what);
            }
        }

        public a(Looper looper, v vVar) {
            super(looper);
            this.a = vVar;
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            int i = message.what;
            if (i == 0) {
                this.a.j();
                return;
            }
            if (i == 1) {
                this.a.k();
                return;
            }
            if (i == 2) {
                this.a.h(message.arg1);
                return;
            }
            if (i == 3) {
                this.a.i(message.arg1);
            } else if (i != 4) {
                Picasso.p.post(new RunnableC0304a(this, message));
            } else {
                this.a.l((Long) message.obj);
            }
        }
    }

    v(d dVar) {
        this.f5220b = dVar;
        HandlerThread handlerThread = new HandlerThread("Picasso-Stats", 10);
        this.a = handlerThread;
        handlerThread.start();
        b0.j(this.a.getLooper());
        this.c = new a(this.a.getLooper(), this);
    }

    private static long g(int i, long j) {
        return j / ((long) i);
    }

    private void m(Bitmap bitmap, int i) {
        int iK = b0.k(bitmap);
        Handler handler = this.c;
        handler.sendMessage(handler.obtainMessage(i, iK, 0));
    }

    w a() {
        return new w(this.f5220b.b(), this.f5220b.size(), this.d, this.f5221e, this.f, this.g, this.h, this.i, this.j, this.k, this.l, this.m, this.n, System.currentTimeMillis());
    }

    void b(Bitmap bitmap) {
        m(bitmap, 2);
    }

    void c(Bitmap bitmap) {
        m(bitmap, 3);
    }

    void d() {
        this.c.sendEmptyMessage(0);
    }

    void e() {
        this.c.sendEmptyMessage(1);
    }

    void f(long j) {
        Handler handler = this.c;
        handler.sendMessage(handler.obtainMessage(4, Long.valueOf(j)));
    }

    void h(long j) {
        int i = this.m + 1;
        this.m = i;
        long j2 = this.g + j;
        this.g = j2;
        this.j = g(i, j2);
    }

    void i(long j) {
        this.n++;
        long j2 = this.h + j;
        this.h = j2;
        this.k = g(this.m, j2);
    }

    void j() {
        this.d++;
    }

    void k() {
        this.f5221e++;
    }

    void l(Long l) {
        this.l++;
        long jLongValue = this.f + l.longValue();
        this.f = jLongValue;
        this.i = g(this.l, jLongValue);
    }
}
