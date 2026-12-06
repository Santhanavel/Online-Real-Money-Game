package com.xiaomi.push.service;

import android.os.SystemClock;
import java.util.concurrent.RejectedExecutionException;

/* JADX INFO: loaded from: classes3.dex */
public class o {
    private static long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static long f5526b;
    private static long c;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final a f787a;

    /* JADX INFO: renamed from: a, reason: collision with other field name */
    private final c f788a;

    private static final class a {
        private final c a;

        a(c cVar) {
            this.a = cVar;
        }

        protected void finalize() throws Throwable {
            try {
                synchronized (this.a) {
                    this.a.c = true;
                    this.a.notify();
                }
                super.finalize();
            } catch (Throwable th) {
                super.finalize();
                throw th;
            }
        }
    }

    public static abstract class b implements Runnable {
        protected int a;

        public b(int i) {
            this.a = i;
        }
    }

    private static final class c extends Thread {

        /* JADX INFO: renamed from: b, reason: collision with other field name */
        private boolean f791b;
        private boolean c;
        private volatile long a = 0;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private volatile boolean f790a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f5527b = 50;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        private a f789a = new a();

        private static final class a {
            private int a;

            /* JADX INFO: renamed from: a, reason: collision with other field name */
            private d[] f792a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private int f5528b;
            private int c;

            private a() {
                this.a = 256;
                this.f792a = new d[256];
                this.f5528b = 0;
                this.c = 0;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int a(d dVar) {
                int i = 0;
                while (true) {
                    d[] dVarArr = this.f792a;
                    if (i >= dVarArr.length) {
                        return -1;
                    }
                    if (dVarArr[i] == dVar) {
                        return i;
                    }
                    i++;
                }
            }

            private void c() {
                int i = this.f5528b - 1;
                int i2 = (i - 1) / 2;
                while (true) {
                    d[] dVarArr = this.f792a;
                    if (dVarArr[i].f793a >= dVarArr[i2].f793a) {
                        return;
                    }
                    d dVar = dVarArr[i];
                    dVarArr[i] = dVarArr[i2];
                    dVarArr[i2] = dVar;
                    int i3 = i2;
                    i2 = (i2 - 1) / 2;
                    i = i3;
                }
            }

            private void c(int i) {
                int i2 = (i * 2) + 1;
                while (true) {
                    int i3 = this.f5528b;
                    if (i2 >= i3 || i3 <= 0) {
                        return;
                    }
                    int i4 = i2 + 1;
                    if (i4 < i3) {
                        d[] dVarArr = this.f792a;
                        if (dVarArr[i4].f793a < dVarArr[i2].f793a) {
                            i2 = i4;
                        }
                    }
                    d[] dVarArr2 = this.f792a;
                    if (dVarArr2[i].f793a < dVarArr2[i2].f793a) {
                        return;
                    }
                    d dVar = dVarArr2[i];
                    dVarArr2[i] = dVarArr2[i2];
                    dVarArr2[i2] = dVar;
                    int i5 = i2;
                    i2 = (i2 * 2) + 1;
                    i = i5;
                }
            }

            public d a() {
                return this.f792a[0];
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m550a() {
                this.f792a = new d[this.a];
                this.f5528b = 0;
            }

            public void a(int i) {
                for (int i2 = 0; i2 < this.f5528b; i2++) {
                    d[] dVarArr = this.f792a;
                    if (dVarArr[i2].a == i) {
                        dVarArr[i2].a();
                    }
                }
                b();
            }

            public void a(int i, b bVar) {
                for (int i2 = 0; i2 < this.f5528b; i2++) {
                    d[] dVarArr = this.f792a;
                    if (dVarArr[i2].f794a == bVar) {
                        dVarArr[i2].a();
                    }
                }
                b();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public void m551a(d dVar) {
                d[] dVarArr = this.f792a;
                int length = dVarArr.length;
                int i = this.f5528b;
                if (length == i) {
                    d[] dVarArr2 = new d[i * 2];
                    System.arraycopy(dVarArr, 0, dVarArr2, 0, i);
                    this.f792a = dVarArr2;
                }
                d[] dVarArr3 = this.f792a;
                int i2 = this.f5528b;
                this.f5528b = i2 + 1;
                dVarArr3[i2] = dVar;
                c();
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m552a() {
                return this.f5528b == 0;
            }

            /* JADX INFO: renamed from: a, reason: collision with other method in class */
            public boolean m553a(int i) {
                for (int i2 = 0; i2 < this.f5528b; i2++) {
                    if (this.f792a[i2].a == i) {
                        return true;
                    }
                }
                return false;
            }

            public void b() {
                int i = 0;
                while (i < this.f5528b) {
                    if (this.f792a[i].f796a) {
                        this.c++;
                        b(i);
                        i--;
                    }
                    i++;
                }
            }

            public void b(int i) {
                int i2;
                if (i < 0 || i >= (i2 = this.f5528b)) {
                    return;
                }
                d[] dVarArr = this.f792a;
                int i3 = i2 - 1;
                this.f5528b = i3;
                dVarArr[i] = dVarArr[i3];
                dVarArr[i3] = null;
                c(i);
            }
        }

        c(String str, boolean z) {
            setName(str);
            setDaemon(z);
            start();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void a(d dVar) {
            this.f789a.m551a(dVar);
            notify();
        }

        public synchronized void a() {
            this.f791b = true;
            this.f789a.m550a();
            notify();
        }

        /* JADX INFO: renamed from: a, reason: collision with other method in class */
        public boolean m549a() {
            return this.f790a && SystemClock.uptimeMillis() - this.a > 600000;
        }

        /* JADX WARN: Code restructure failed: missing block: B:50:0x0093, code lost:
        
            r10.a = android.os.SystemClock.uptimeMillis();
            r10.f790a = true;
            r2.f794a.run();
            r10.f790a = false;
         */
        /* JADX WARN: Code restructure failed: missing block: B:52:0x00a4, code lost:
        
            r1 = move-exception;
         */
        /* JADX WARN: Code restructure failed: missing block: B:53:0x00a5, code lost:
        
            monitor-enter(r10);
         */
        /* JADX WARN: Code restructure failed: missing block: B:54:0x00a6, code lost:
        
            r10.f791b = true;
         */
        /* JADX WARN: Code restructure failed: missing block: B:56:0x00a9, code lost:
        
            throw r1;
         */
        @Override // java.lang.Thread, java.lang.Runnable
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public void run() {
            /*
                r10 = this;
            L0:
                monitor-enter(r10)
                boolean r0 = r10.f791b     // Catch: java.lang.Throwable -> Lb3
                if (r0 == 0) goto L7
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb3
                return
            L7:
                com.xiaomi.push.service.o$c$a r0 = r10.f789a     // Catch: java.lang.Throwable -> Lb3
                boolean r0 = r0.m552a()     // Catch: java.lang.Throwable -> Lb3
                if (r0 == 0) goto L1a
                boolean r0 = r10.c     // Catch: java.lang.Throwable -> Lb3
                if (r0 == 0) goto L15
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb3
                return
            L15:
                r10.wait()     // Catch: java.lang.InterruptedException -> L18 java.lang.Throwable -> Lb3
            L18:
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb3
                goto L0
            L1a:
                long r0 = com.xiaomi.push.service.o.a()     // Catch: java.lang.Throwable -> Lb3
                com.xiaomi.push.service.o$c$a r2 = r10.f789a     // Catch: java.lang.Throwable -> Lb3
                com.xiaomi.push.service.o$d r2 = r2.a()     // Catch: java.lang.Throwable -> Lb3
                java.lang.Object r3 = r2.f795a     // Catch: java.lang.Throwable -> Lb3
                monitor-enter(r3)     // Catch: java.lang.Throwable -> Lb3
                boolean r4 = r2.f796a     // Catch: java.lang.Throwable -> Lb0
                r5 = 0
                if (r4 == 0) goto L33
                com.xiaomi.push.service.o$c$a r0 = r10.f789a     // Catch: java.lang.Throwable -> Lb0
                r0.b(r5)     // Catch: java.lang.Throwable -> Lb0
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb0
                goto L18
            L33:
                long r6 = r2.f793a     // Catch: java.lang.Throwable -> Lb0
                long r6 = r6 - r0
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb0
                r0 = 50
                r3 = 0
                int r8 = (r6 > r3 ? 1 : (r6 == r3 ? 0 : -1))
                if (r8 <= 0) goto L58
                long r2 = r10.f5527b     // Catch: java.lang.Throwable -> Lb3
                int r4 = (r6 > r2 ? 1 : (r6 == r2 ? 0 : -1))
                if (r4 <= 0) goto L47
                long r6 = r10.f5527b     // Catch: java.lang.Throwable -> Lb3
            L47:
                long r2 = r10.f5527b     // Catch: java.lang.Throwable -> Lb3
                long r2 = r2 + r0
                r10.f5527b = r2     // Catch: java.lang.Throwable -> Lb3
                r0 = 500(0x1f4, double:2.47E-321)
                int r4 = (r2 > r0 ? 1 : (r2 == r0 ? 0 : -1))
                if (r4 <= 0) goto L54
                r10.f5527b = r0     // Catch: java.lang.Throwable -> Lb3
            L54:
                r10.wait(r6)     // Catch: java.lang.InterruptedException -> L18 java.lang.Throwable -> Lb3
                goto L18
            L58:
                r10.f5527b = r0     // Catch: java.lang.Throwable -> Lb3
                java.lang.Object r0 = r2.f795a     // Catch: java.lang.Throwable -> Lb3
                monitor-enter(r0)     // Catch: java.lang.Throwable -> Lb3
                com.xiaomi.push.service.o$c$a r1 = r10.f789a     // Catch: java.lang.Throwable -> Lad
                com.xiaomi.push.service.o$d r1 = r1.a()     // Catch: java.lang.Throwable -> Lad
                long r6 = r1.f793a     // Catch: java.lang.Throwable -> Lad
                long r8 = r2.f793a     // Catch: java.lang.Throwable -> Lad
                int r1 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
                if (r1 == 0) goto L72
                com.xiaomi.push.service.o$c$a r1 = r10.f789a     // Catch: java.lang.Throwable -> Lad
                int r1 = com.xiaomi.push.service.o.c.a.a(r1, r2)     // Catch: java.lang.Throwable -> Lad
                goto L73
            L72:
                r1 = 0
            L73:
                boolean r6 = r2.f796a     // Catch: java.lang.Throwable -> Lad
                if (r6 == 0) goto L84
                com.xiaomi.push.service.o$c$a r1 = r10.f789a     // Catch: java.lang.Throwable -> Lad
                com.xiaomi.push.service.o$c$a r3 = r10.f789a     // Catch: java.lang.Throwable -> Lad
                int r2 = com.xiaomi.push.service.o.c.a.a(r3, r2)     // Catch: java.lang.Throwable -> Lad
                r1.b(r2)     // Catch: java.lang.Throwable -> Lad
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lad
                goto L18
            L84:
                long r6 = r2.f793a     // Catch: java.lang.Throwable -> Lad
                r2.a(r6)     // Catch: java.lang.Throwable -> Lad
                com.xiaomi.push.service.o$c$a r6 = r10.f789a     // Catch: java.lang.Throwable -> Lad
                r6.b(r1)     // Catch: java.lang.Throwable -> Lad
                r2.f793a = r3     // Catch: java.lang.Throwable -> Lad
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lad
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb3
                r0 = 1
                long r3 = android.os.SystemClock.uptimeMillis()     // Catch: java.lang.Throwable -> La4
                r10.a = r3     // Catch: java.lang.Throwable -> La4
                r10.f790a = r0     // Catch: java.lang.Throwable -> La4
                com.xiaomi.push.service.o$b r1 = r2.f794a     // Catch: java.lang.Throwable -> La4
                r1.run()     // Catch: java.lang.Throwable -> La4
                r10.f790a = r5     // Catch: java.lang.Throwable -> La4
                goto L0
            La4:
                r1 = move-exception
                monitor-enter(r10)
                r10.f791b = r0     // Catch: java.lang.Throwable -> Laa
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Laa
                throw r1
            Laa:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Laa
                throw r0
            Lad:
                r1 = move-exception
                monitor-exit(r0)     // Catch: java.lang.Throwable -> Lad
                throw r1     // Catch: java.lang.Throwable -> Lb3
            Lb0:
                r0 = move-exception
                monitor-exit(r3)     // Catch: java.lang.Throwable -> Lb0
                throw r0     // Catch: java.lang.Throwable -> Lb3
            Lb3:
                r0 = move-exception
                monitor-exit(r10)     // Catch: java.lang.Throwable -> Lb3
                throw r0
            */
            throw new UnsupportedOperationException("Method not decompiled: com.xiaomi.push.service.o.c.run():void");
        }
    }

    static class d {
        int a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        long f793a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        b f794a;

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        final Object f795a = new Object();

        /* JADX INFO: renamed from: a, reason: collision with other field name */
        boolean f796a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private long f5529b;

        d() {
        }

        void a(long j) {
            synchronized (this.f795a) {
                this.f5529b = j;
            }
        }

        public boolean a() {
            boolean z;
            synchronized (this.f795a) {
                z = !this.f796a && this.f793a > 0;
                this.f796a = true;
            }
            return z;
        }
    }

    static {
        long jElapsedRealtime = SystemClock.elapsedRealtime() > 0 ? SystemClock.elapsedRealtime() : 0L;
        a = jElapsedRealtime;
        f5526b = jElapsedRealtime;
    }

    public o() {
        this(false);
    }

    public o(String str) {
        this(str, false);
    }

    public o(String str, boolean z) {
        if (str == null) {
            throw new NullPointerException("name == null");
        }
        c cVar = new c(str, z);
        this.f788a = cVar;
        this.f787a = new a(cVar);
    }

    public o(boolean z) {
        this("Timer-" + b(), z);
    }

    static synchronized long a() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        if (jElapsedRealtime > f5526b) {
            a += jElapsedRealtime - f5526b;
        }
        f5526b = jElapsedRealtime;
        return a;
    }

    private static synchronized long b() {
        long j;
        j = c;
        c = 1 + j;
        return j;
    }

    private void b(b bVar, long j) {
        synchronized (this.f788a) {
            if (this.f788a.f791b) {
                throw new IllegalStateException("Timer was canceled");
            }
            long jA = j + a();
            if (jA < 0) {
                throw new IllegalArgumentException("Illegal delay to start the TimerTask: " + jA);
            }
            d dVar = new d();
            dVar.a = bVar.a;
            dVar.f794a = bVar;
            dVar.f793a = jA;
            this.f788a.a(dVar);
        }
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public void m544a() {
        com.xiaomi.channel.commonutils.logger.b.m28a("quit. finalizer:" + this.f787a);
        this.f788a.a();
    }

    public void a(int i) {
        synchronized (this.f788a) {
            this.f788a.f789a.a(i);
        }
    }

    public void a(int i, b bVar) {
        synchronized (this.f788a) {
            this.f788a.f789a.a(i, bVar);
        }
    }

    public void a(b bVar) {
        if (com.xiaomi.channel.commonutils.logger.b.a() >= 1 || Thread.currentThread() == this.f788a) {
            bVar.run();
        } else {
            com.xiaomi.channel.commonutils.logger.b.d("run job outside job job thread");
            throw new RejectedExecutionException("Run job outside job thread");
        }
    }

    public void a(b bVar, long j) {
        if (j >= 0) {
            b(bVar, j);
            return;
        }
        throw new IllegalArgumentException("delay < 0: " + j);
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m545a() {
        return this.f788a.m549a();
    }

    /* JADX INFO: renamed from: a, reason: collision with other method in class */
    public boolean m546a(int i) {
        boolean zM553a;
        synchronized (this.f788a) {
            zM553a = this.f788a.f789a.m553a(i);
        }
        return zM553a;
    }

    /* JADX INFO: renamed from: b, reason: collision with other method in class */
    public void m547b() {
        synchronized (this.f788a) {
            this.f788a.f789a.m550a();
        }
    }
}
