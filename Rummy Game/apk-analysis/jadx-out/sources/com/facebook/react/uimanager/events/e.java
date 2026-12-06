package com.facebook.react.uimanager.events;

import android.util.LongSparseArray;
import com.facebook.react.bridge.LifecycleEventListener;
import com.facebook.react.bridge.ReactApplicationContext;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.modules.core.ReactChoreographer;
import com.facebook.systrace.Systrace;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: EventDispatcherImpl.java */
/* JADX INFO: loaded from: classes2.dex */
public class e implements com.facebook.react.uimanager.events.d, LifecycleEventListener {
    private static final Comparator<com.facebook.react.uimanager.events.c> q = new a();
    private final ReactApplicationContext c;
    private final c f;
    private final d j;
    private volatile ReactEventEmitter n;
    private final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f3134b = new Object();
    private final LongSparseArray<Integer> d = new LongSparseArray<>();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Map<String, Short> f3135e = com.facebook.react.common.c.b();
    private final ArrayList<com.facebook.react.uimanager.events.c> g = new ArrayList<>();
    private final CopyOnWriteArrayList<f> h = new CopyOnWriteArrayList<>();
    private final CopyOnWriteArrayList<com.facebook.react.uimanager.events.a> i = new CopyOnWriteArrayList<>();
    private final AtomicInteger k = new AtomicInteger();
    private com.facebook.react.uimanager.events.c[] l = new com.facebook.react.uimanager.events.c[16];
    private int m = 0;
    private short o = 0;
    private volatile boolean p = false;

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    static class a implements Comparator<com.facebook.react.uimanager.events.c> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(com.facebook.react.uimanager.events.c cVar, com.facebook.react.uimanager.events.c cVar2) {
            if (cVar == null && cVar2 == null) {
                return 0;
            }
            if (cVar == null) {
                return -1;
            }
            if (cVar2 == null) {
                return 1;
            }
            long timestampMs = cVar.getTimestampMs() - cVar2.getTimestampMs();
            if (timestampMs == 0) {
                return 0;
            }
            return timestampMs < 0 ? -1 : 1;
        }
    }

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            e.this.B();
        }
    }

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    private class c implements Runnable {
        private c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Systrace.c(0L, "DispatchEventsRunnable");
            try {
                Systrace.d(0L, "ScheduleDispatchFrameCallback", e.this.k.getAndIncrement());
                e.this.p = false;
                com.facebook.infer.annotation.a.c(e.this.n);
                synchronized (e.this.f3134b) {
                    if (e.this.m > 0) {
                        if (e.this.m > 1) {
                            Arrays.sort(e.this.l, 0, e.this.m, e.q);
                        }
                        for (int i = 0; i < e.this.m; i++) {
                            com.facebook.react.uimanager.events.c cVar = e.this.l[i];
                            if (cVar != null) {
                                Systrace.d(0L, cVar.getEventName(), cVar.getUniqueID());
                                cVar.dispatchModern(e.this.n);
                                cVar.dispose();
                            }
                        }
                        e.this.w();
                        e.this.d.clear();
                    }
                }
                Iterator it = e.this.i.iterator();
                while (it.hasNext()) {
                    ((com.facebook.react.uimanager.events.a) it.next()).a();
                }
                Systrace.g(0L);
            } catch (Throwable th) {
                Systrace.g(0L);
                throw th;
            }
        }

        /* synthetic */ c(e eVar, a aVar) {
            this();
        }
    }

    public e(ReactApplicationContext reactApplicationContext) {
        a aVar = null;
        this.f = new c(this, aVar);
        this.j = new d(this, aVar);
        this.c = reactApplicationContext;
        reactApplicationContext.addLifecycleEventListener(this);
        this.n = new ReactEventEmitter(this.c);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void A() {
        synchronized (this.a) {
            synchronized (this.f3134b) {
                for (int i = 0; i < this.g.size(); i++) {
                    com.facebook.react.uimanager.events.c cVar = this.g.get(i);
                    if (cVar.canCoalesce()) {
                        long jX = x(cVar.getViewTag(), cVar.getEventName(), cVar.getCoalescingKey());
                        Integer num = this.d.get(jX);
                        com.facebook.react.uimanager.events.c cVar2 = null;
                        if (num == null) {
                            this.d.put(jX, Integer.valueOf(this.m));
                        } else {
                            com.facebook.react.uimanager.events.c cVar3 = this.l[num.intValue()];
                            com.facebook.react.uimanager.events.c cVarCoalesce = cVar.coalesce(cVar3);
                            if (cVarCoalesce != cVar3) {
                                this.d.put(jX, Integer.valueOf(this.m));
                                this.l[num.intValue()] = null;
                                cVar2 = cVar3;
                                cVar = cVarCoalesce;
                            } else {
                                cVar2 = cVar;
                                cVar = null;
                            }
                        }
                        if (cVar != null) {
                            v(cVar);
                        }
                        if (cVar2 != null) {
                            cVar2.dispose();
                        }
                    } else {
                        v(cVar);
                    }
                }
            }
            this.g.clear();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void B() {
        UiThreadUtil.assertOnUiThread();
        this.j.f();
    }

    private void v(com.facebook.react.uimanager.events.c cVar) {
        int i = this.m;
        com.facebook.react.uimanager.events.c[] cVarArr = this.l;
        if (i == cVarArr.length) {
            this.l = (com.facebook.react.uimanager.events.c[]) Arrays.copyOf(cVarArr, cVarArr.length * 2);
        }
        com.facebook.react.uimanager.events.c[] cVarArr2 = this.l;
        int i2 = this.m;
        this.m = i2 + 1;
        cVarArr2[i2] = cVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void w() {
        Arrays.fill(this.l, 0, this.m, (Object) null);
        this.m = 0;
    }

    private long x(int i, String str, short s) {
        short sShortValue;
        Short sh = this.f3135e.get(str);
        if (sh != null) {
            sShortValue = sh.shortValue();
        } else {
            short s2 = this.o;
            this.o = (short) (s2 + 1);
            this.f3135e.put(str, Short.valueOf(s2));
            sShortValue = s2;
        }
        return y(i, sShortValue, s);
    }

    private static long y(int i, short s, short s2) {
        return ((((long) s) & 65535) << 32) | ((long) i) | ((((long) s2) & 65535) << 48);
    }

    private void z() {
        if (this.n != null) {
            this.j.d();
        }
    }

    @Override // com.facebook.react.uimanager.events.d
    public void a(int i, RCTEventEmitter rCTEventEmitter) {
        this.n.register(i, rCTEventEmitter);
    }

    @Override // com.facebook.react.uimanager.events.d
    public void b(f fVar) {
        this.h.add(fVar);
    }

    @Override // com.facebook.react.uimanager.events.d
    public void c(com.facebook.react.uimanager.events.c cVar) {
        com.facebook.infer.annotation.a.b(cVar.isInitialized(), "Dispatched event hasn't been initialized");
        Iterator<f> it = this.h.iterator();
        while (it.hasNext()) {
            it.next().a(cVar);
        }
        synchronized (this.a) {
            this.g.add(cVar);
            Systrace.j(0L, cVar.getEventName(), cVar.getUniqueID());
        }
        z();
    }

    @Override // com.facebook.react.uimanager.events.d
    public void d() {
        UiThreadUtil.runOnUiThread(new b());
    }

    @Override // com.facebook.react.uimanager.events.d
    public void e(f fVar) {
        this.h.remove(fVar);
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostDestroy() {
        B();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostPause() {
        B();
    }

    @Override // com.facebook.react.bridge.LifecycleEventListener
    public void onHostResume() {
        z();
    }

    /* JADX INFO: compiled from: EventDispatcherImpl.java */
    private class d extends com.facebook.react.modules.core.a.AbstractC0189a {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private volatile boolean f3136b;
        private boolean c;

        /* JADX INFO: compiled from: EventDispatcherImpl.java */
        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.c();
            }
        }

        private d() {
            this.f3136b = false;
            this.c = false;
        }

        private void e() {
            ReactChoreographer.i().m(ReactChoreographer.CallbackType.TIMERS_EVENTS, e.this.j);
        }

        @Override // com.facebook.react.modules.core.a.AbstractC0189a
        public void a(long j) {
            UiThreadUtil.assertOnUiThread();
            if (this.c) {
                this.f3136b = false;
            } else {
                e();
            }
            Systrace.c(0L, "ScheduleDispatchFrameCallback");
            try {
                e.this.A();
                if (!e.this.p) {
                    e.this.p = true;
                    Systrace.j(0L, "ScheduleDispatchFrameCallback", e.this.k.get());
                    e.this.c.runOnJSQueueThread(e.this.f);
                }
            } finally {
                Systrace.g(0L);
            }
        }

        public void c() {
            if (this.f3136b) {
                return;
            }
            this.f3136b = true;
            e();
        }

        public void d() {
            if (this.f3136b) {
                return;
            }
            if (e.this.c.isOnUiQueueThread()) {
                c();
            } else {
                e.this.c.runOnUiQueueThread(new a());
            }
        }

        public void f() {
            this.c = true;
        }

        /* synthetic */ d(e eVar, a aVar) {
            this();
        }
    }
}
