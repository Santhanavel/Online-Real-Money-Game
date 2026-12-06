package androidx.lifecycle;

import android.os.Handler;

/* JADX INFO: compiled from: ServiceLifecycleDispatcher.java */
/* JADX INFO: loaded from: classes.dex */
public class x {
    private final m a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Handler f1427b = new Handler();
    private a c;

    /* JADX INFO: compiled from: ServiceLifecycleDispatcher.java */
    static class a implements Runnable {
        private final m a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final Lifecycle.Event f1428b;
        private boolean c = false;

        a(m mVar, Lifecycle.Event event) {
            this.a = mVar;
            this.f1428b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.c) {
                return;
            }
            this.a.h(this.f1428b);
            this.c = true;
        }
    }

    public x(l lVar) {
        this.a = new m(lVar);
    }

    private void f(Lifecycle.Event event) {
        a aVar = this.c;
        if (aVar != null) {
            aVar.run();
        }
        a aVar2 = new a(this.a, event);
        this.c = aVar2;
        this.f1427b.postAtFrontOfQueue(aVar2);
    }

    public Lifecycle a() {
        return this.a;
    }

    public void b() {
        f(Lifecycle.Event.ON_START);
    }

    public void c() {
        f(Lifecycle.Event.ON_CREATE);
    }

    public void d() {
        f(Lifecycle.Event.ON_STOP);
        f(Lifecycle.Event.ON_DESTROY);
    }

    public void e() {
        f(Lifecycle.Event.ON_START);
    }
}
