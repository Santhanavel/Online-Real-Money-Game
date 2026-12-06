package com.facebook.react.modules.core;

import com.facebook.react.bridge.UiThreadUtil;
import java.util.ArrayDeque;

/* JADX INFO: loaded from: classes2.dex */
public class ReactChoreographer {
    private static ReactChoreographer g;
    private volatile com.facebook.react.modules.core.a a;
    private final Object c = new Object();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private int f3050e = 0;
    private boolean f = false;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final c f3049b = new c(this, null);
    private final ArrayDeque<com.facebook.react.modules.core.a.AbstractC0189a>[] d = new ArrayDeque[CallbackType.values().length];

    public enum CallbackType {
        PERF_MARKERS(0),
        DISPATCH_UI(1),
        NATIVE_ANIMATED_MODULE(2),
        TIMERS_EVENTS(3),
        IDLE_EVENT(4);

        private final int mOrder;

        CallbackType(int i) {
            this.mOrder = i;
        }

        int getOrder() {
            return this.mOrder;
        }
    }

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ReactChoreographer.this.n();
        }
    }

    class b implements Runnable {
        final /* synthetic */ Runnable a;

        b(Runnable runnable) {
            this.a = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ReactChoreographer.class) {
                if (ReactChoreographer.this.a == null) {
                    ReactChoreographer.this.a = com.facebook.react.modules.core.a.d();
                }
            }
            Runnable runnable = this.a;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    private class c extends com.facebook.react.modules.core.a.AbstractC0189a {
        private c() {
        }

        @Override // com.facebook.react.modules.core.a.AbstractC0189a
        public void a(long j) {
            synchronized (ReactChoreographer.this.c) {
                ReactChoreographer.this.f = false;
                for (int i = 0; i < ReactChoreographer.this.d.length; i++) {
                    ArrayDeque arrayDeque = ReactChoreographer.this.d[i];
                    int size = arrayDeque.size();
                    for (int i2 = 0; i2 < size; i2++) {
                        com.facebook.react.modules.core.a.AbstractC0189a abstractC0189a = (com.facebook.react.modules.core.a.AbstractC0189a) arrayDeque.pollFirst();
                        if (abstractC0189a != null) {
                            abstractC0189a.a(j);
                            ReactChoreographer.g(ReactChoreographer.this);
                        } else {
                            p1.b.d.d.a.i("ReactNative", "Tried to execute non-existent frame callback");
                        }
                    }
                }
                ReactChoreographer.this.l();
            }
        }

        /* synthetic */ c(ReactChoreographer reactChoreographer, a aVar) {
            this();
        }
    }

    private ReactChoreographer() {
        int i = 0;
        while (true) {
            ArrayDeque<com.facebook.react.modules.core.a.AbstractC0189a>[] arrayDequeArr = this.d;
            if (i >= arrayDequeArr.length) {
                k(null);
                return;
            } else {
                arrayDequeArr[i] = new ArrayDeque<>();
                i++;
            }
        }
    }

    static /* synthetic */ int g(ReactChoreographer reactChoreographer) {
        int i = reactChoreographer.f3050e;
        reactChoreographer.f3050e = i - 1;
        return i;
    }

    public static ReactChoreographer i() {
        com.facebook.infer.annotation.a.d(g, "ReactChoreographer needs to be initialized.");
        return g;
    }

    public static void j() {
        if (g == null) {
            g = new ReactChoreographer();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void l() {
        com.facebook.infer.annotation.a.a(this.f3050e >= 0);
        if (this.f3050e == 0 && this.f) {
            if (this.a != null) {
                this.a.f(this.f3049b);
            }
            this.f = false;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void n() {
        this.a.e(this.f3049b);
        this.f = true;
    }

    public void k(Runnable runnable) {
        UiThreadUtil.runOnUiThread(new b(runnable));
    }

    public void m(CallbackType callbackType, com.facebook.react.modules.core.a.AbstractC0189a abstractC0189a) {
        synchronized (this.c) {
            this.d[callbackType.getOrder()].addLast(abstractC0189a);
            boolean z = true;
            int i = this.f3050e + 1;
            this.f3050e = i;
            if (i <= 0) {
                z = false;
            }
            com.facebook.infer.annotation.a.a(z);
            if (!this.f) {
                if (this.a == null) {
                    k(new a());
                } else {
                    n();
                }
            }
        }
    }

    public void o(CallbackType callbackType, com.facebook.react.modules.core.a.AbstractC0189a abstractC0189a) {
        synchronized (this.c) {
            if (this.d[callbackType.getOrder()].removeFirstOccurrence(abstractC0189a)) {
                this.f3050e--;
                l();
            } else {
                p1.b.d.d.a.i("ReactNative", "Tried to remove non-existent frame callback");
            }
        }
    }
}
