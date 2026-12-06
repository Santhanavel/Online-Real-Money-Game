package com.facebook.react.modules.core;

import android.util.SparseArray;
import com.facebook.react.bridge.Arguments;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.bridge.WritableArray;
import java.util.Comparator;
import java.util.Iterator;
import java.util.PriorityQueue;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: compiled from: JavaTimerManager.java */
/* JADX INFO: loaded from: classes2.dex */
public class d {
    private final ReactApplicationContext a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.facebook.react.modules.core.c f3054b;
    private final ReactChoreographer c;
    private final com.facebook.react.devsupport.interfaces.d d;
    private final f k;
    private final C0191d l;
    private c m;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f3055e = new Object();
    private final Object f = new Object();
    private final AtomicBoolean i = new AtomicBoolean(true);
    private final AtomicBoolean j = new AtomicBoolean(false);
    private boolean n = false;
    private boolean o = false;
    private boolean p = false;
    private final PriorityQueue<e> g = new PriorityQueue<>(11, new a(this));
    private final SparseArray<e> h = new SparseArray<>();

    /* JADX INFO: compiled from: JavaTimerManager.java */
    class a implements Comparator<e> {
        a(d dVar) {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(e eVar, e eVar2) {
            long j = eVar.d - eVar2.d;
            if (j == 0) {
                return 0;
            }
            return j < 0 ? -1 : 1;
        }
    }

    /* JADX INFO: compiled from: JavaTimerManager.java */
    class b implements Runnable {
        final /* synthetic */ boolean a;

        b(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (d.this.f) {
                if (this.a) {
                    d.this.C();
                } else {
                    d.this.o();
                }
            }
        }
    }

    /* JADX INFO: compiled from: JavaTimerManager.java */
    private class c implements Runnable {
        private volatile boolean a = false;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f3057b;

        public c(long j) {
            this.f3057b = j;
        }

        public void a() {
            this.a = true;
        }

        @Override // java.lang.Runnable
        public void run() {
            boolean z;
            if (this.a) {
                return;
            }
            long jC = com.facebook.react.common.f.c() - (this.f3057b / 1000000);
            long jA = com.facebook.react.common.f.a() - jC;
            if (16.666666f - jC < 1.0f) {
                return;
            }
            synchronized (d.this.f) {
                z = d.this.p;
            }
            if (z) {
                d.this.f3054b.callIdleCallbacks(jA);
            }
            d.this.m = null;
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.modules.core.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: JavaTimerManager.java */
    private class C0191d extends com.facebook.react.modules.core.a.AbstractC0189a {
        private C0191d() {
        }

        @Override // com.facebook.react.modules.core.a.AbstractC0189a
        public void a(long j) {
            if (!d.this.i.get() || d.this.j.get()) {
                if (d.this.m != null) {
                    d.this.m.a();
                }
                d dVar = d.this;
                dVar.m = dVar.new c(j);
                d.this.a.runOnJSQueueThread(d.this.m);
                d.this.c.m(ReactChoreographer.CallbackType.IDLE_EVENT, this);
            }
        }

        /* synthetic */ C0191d(d dVar, a aVar) {
            this();
        }
    }

    /* JADX INFO: compiled from: JavaTimerManager.java */
    private static class e {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f3059b;
        private final int c;
        private long d;

        /* synthetic */ e(int i, long j, int i2, boolean z, a aVar) {
            this(i, j, i2, z);
        }

        private e(int i, long j, int i2, boolean z) {
            this.a = i;
            this.d = j;
            this.c = i2;
            this.f3059b = z;
        }
    }

    public d(ReactApplicationContext reactApplicationContext, com.facebook.react.modules.core.c cVar, ReactChoreographer reactChoreographer, com.facebook.react.devsupport.interfaces.d dVar) {
        a aVar = null;
        this.k = new f(this, aVar);
        this.l = new C0191d(this, aVar);
        this.a = reactApplicationContext;
        this.f3054b = cVar;
        this.c = reactChoreographer;
        this.d = dVar;
    }

    private void B() {
        if (this.n) {
            return;
        }
        this.c.m(ReactChoreographer.CallbackType.TIMERS_EVENTS, this.k);
        this.n = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void C() {
        if (this.o) {
            return;
        }
        this.c.m(ReactChoreographer.CallbackType.IDLE_EVENT, this.l);
        this.o = true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void o() {
        if (this.o) {
            this.c.o(ReactChoreographer.CallbackType.IDLE_EVENT, this.l);
            this.o = false;
        }
    }

    private void p() {
        com.facebook.react.w.b bVarD = com.facebook.react.w.b.d(this.a);
        if (this.n && this.i.get() && !bVarD.e()) {
            this.c.o(ReactChoreographer.CallbackType.TIMERS_EVENTS, this.k);
            this.n = false;
        }
    }

    private static boolean s(e eVar, long j) {
        return !eVar.f3059b && ((long) eVar.c) < j;
    }

    private void t() {
        if (!this.i.get() || this.j.get()) {
            return;
        }
        p();
    }

    private void u() {
        synchronized (this.f) {
            if (this.p) {
                C();
            }
        }
    }

    public void A() {
        p();
        o();
    }

    @p1.b.i.a.a
    public void createTimer(int i, long j, boolean z) {
        e eVar = new e(i, (com.facebook.react.common.f.b() / 1000000) + j, (int) j, z, null);
        synchronized (this.f3055e) {
            this.g.add(eVar);
            this.h.put(i, eVar);
        }
    }

    @p1.b.i.a.a
    public void deleteTimer(int i) {
        synchronized (this.f3055e) {
            e eVar = this.h.get(i);
            if (eVar == null) {
                return;
            }
            this.h.remove(i);
            this.g.remove(eVar);
        }
    }

    public void q(int i, int i2, double d, boolean z) {
        long jA = com.facebook.react.common.f.a();
        long j = (long) d;
        if (this.d.e() && Math.abs(j - jA) > 60000) {
            this.f3054b.emitTimeDriftWarning("Debugger and device times have drifted by more than 60s. Please correct this by running adb shell \"date `date +%m%d%H%M%Y.%S`\" on your debugger machine.");
        }
        long jMax = Math.max(0L, (j - jA) + ((long) i2));
        if (i2 != 0 || z) {
            createTimer(i, jMax, z);
            return;
        }
        WritableArray writableArrayCreateArray = Arguments.createArray();
        writableArrayCreateArray.pushInt(i);
        this.f3054b.callTimers(writableArrayCreateArray);
    }

    boolean r(long j) {
        synchronized (this.f3055e) {
            e eVarPeek = this.g.peek();
            if (eVarPeek == null) {
                return false;
            }
            if (s(eVarPeek, j)) {
                return true;
            }
            Iterator<e> it = this.g.iterator();
            while (it.hasNext()) {
                if (s(it.next(), j)) {
                    return true;
                }
            }
            return false;
        }
    }

    @p1.b.i.a.a
    public void setSendIdleEvents(boolean z) {
        synchronized (this.f) {
            this.p = z;
        }
        UiThreadUtil.runOnUiThread(new b(z));
    }

    public void v(int i) {
        if (com.facebook.react.w.b.d(this.a).e()) {
            return;
        }
        this.j.set(false);
        p();
        t();
    }

    public void w(int i) {
        if (this.j.getAndSet(true)) {
            return;
        }
        B();
        u();
    }

    public void x() {
        p();
        t();
    }

    public void y() {
        this.i.set(true);
        p();
        t();
    }

    public void z() {
        this.i.set(false);
        B();
        u();
    }

    /* JADX INFO: compiled from: JavaTimerManager.java */
    private class f extends com.facebook.react.modules.core.a.AbstractC0189a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private WritableArray f3060b;

        private f() {
            this.f3060b = null;
        }

        @Override // com.facebook.react.modules.core.a.AbstractC0189a
        public void a(long j) {
            if (!d.this.i.get() || d.this.j.get()) {
                long j2 = j / 1000000;
                synchronized (d.this.f3055e) {
                    while (!d.this.g.isEmpty() && ((e) d.this.g.peek()).d < j2) {
                        e eVar = (e) d.this.g.poll();
                        if (this.f3060b == null) {
                            this.f3060b = Arguments.createArray();
                        }
                        this.f3060b.pushInt(eVar.a);
                        if (eVar.f3059b) {
                            eVar.d = ((long) eVar.c) + j2;
                            d.this.g.add(eVar);
                        } else {
                            d.this.h.remove(eVar.a);
                        }
                    }
                }
                if (this.f3060b != null) {
                    d.this.f3054b.callTimers(this.f3060b);
                    this.f3060b = null;
                }
                d.this.c.m(ReactChoreographer.CallbackType.TIMERS_EVENTS, this);
            }
        }

        /* synthetic */ f(d dVar, a aVar) {
            this();
        }
    }
}
