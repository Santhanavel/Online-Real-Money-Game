package com.facebook.react.w;

import android.os.Handler;
import android.util.SparseArray;
import com.facebook.react.bridge.ReactContext;
import com.facebook.react.bridge.ReactSoftException;
import com.facebook.react.bridge.UiThreadUtil;
import com.facebook.react.common.LifecycleState;
import com.facebook.react.modules.appregistry.AppRegistry;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: HeadlessJsTaskContext.java */
/* JADX INFO: loaded from: classes2.dex */
public class b {
    private static final WeakHashMap<ReactContext, b> h = new WeakHashMap<>();
    private final WeakReference<ReactContext> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<c> f3212b = new CopyOnWriteArraySet();
    private final AtomicInteger c = new AtomicInteger(0);
    private final Handler d = new Handler();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<Integer> f3213e = new CopyOnWriteArraySet();
    private final Map<Integer, com.facebook.react.w.a> f = new ConcurrentHashMap();
    private final SparseArray<Runnable> g = new SparseArray<>();

    /* JADX INFO: compiled from: HeadlessJsTaskContext.java */
    class a implements Runnable {
        final /* synthetic */ int a;

        a(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it = b.this.f3212b.iterator();
            while (it.hasNext()) {
                ((c) it.next()).onHeadlessJsTaskFinish(this.a);
            }
        }
    }

    /* JADX INFO: renamed from: com.facebook.react.w.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HeadlessJsTaskContext.java */
    class RunnableC0202b implements Runnable {
        final /* synthetic */ int a;

        RunnableC0202b(int i) {
            this.a = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            b.this.c(this.a);
        }
    }

    private b(ReactContext reactContext) {
        this.a = new WeakReference<>(reactContext);
    }

    public static b d(ReactContext reactContext) {
        b bVar = h.get(reactContext);
        if (bVar != null) {
            return bVar;
        }
        b bVar2 = new b(reactContext);
        h.put(reactContext, bVar2);
        return bVar2;
    }

    private void h(int i) {
        Runnable runnable = this.g.get(i);
        if (runnable != null) {
            this.d.removeCallbacks(runnable);
            this.g.remove(i);
        }
    }

    private void j(int i, long j) {
        RunnableC0202b runnableC0202b = new RunnableC0202b(i);
        this.g.append(i, runnableC0202b);
        this.d.postDelayed(runnableC0202b, j);
    }

    private synchronized void l(com.facebook.react.w.a aVar, int i) {
        UiThreadUtil.assertOnUiThread();
        ReactContext reactContext = this.a.get();
        com.facebook.infer.annotation.a.d(reactContext, "Tried to start a task on a react context that has already been destroyed");
        ReactContext reactContext2 = reactContext;
        if (reactContext2.getLifecycleState() == LifecycleState.RESUMED && !aVar.e()) {
            throw new IllegalStateException("Tried to start task " + aVar.c() + " while in foreground, but this is not allowed.");
        }
        this.f3213e.add(Integer.valueOf(i));
        this.f.put(Integer.valueOf(i), new com.facebook.react.w.a(aVar));
        if (reactContext2.hasActiveReactInstance()) {
            ((AppRegistry) reactContext2.getJSModule(AppRegistry.class)).startHeadlessTask(i, aVar.c(), aVar.a());
        } else {
            ReactSoftException.logSoftException("HeadlessJsTaskContext", new RuntimeException("Cannot start headless task, CatalystInstance not available"));
        }
        if (aVar.d() > 0) {
            j(i, aVar.d());
        }
        Iterator<c> it = this.f3212b.iterator();
        while (it.hasNext()) {
            it.next().onHeadlessJsTaskStart(i);
        }
    }

    public void b(c cVar) {
        this.f3212b.add(cVar);
    }

    public synchronized void c(int i) {
        com.facebook.infer.annotation.a.b(this.f3213e.remove(Integer.valueOf(i)), "Tried to finish non-existent task with id " + i + ".");
        com.facebook.infer.annotation.a.b(this.f.remove(Integer.valueOf(i)) != null, "Tried to remove non-existent task config with id " + i + ".");
        h(i);
        UiThreadUtil.runOnUiThread(new a(i));
    }

    public boolean e() {
        return this.f3213e.size() > 0;
    }

    public synchronized boolean f(int i) {
        return this.f3213e.contains(Integer.valueOf(i));
    }

    public void g(c cVar) {
        this.f3212b.remove(cVar);
    }

    public synchronized boolean i(int i) {
        com.facebook.react.w.a aVar = this.f.get(Integer.valueOf(i));
        com.facebook.infer.annotation.a.b(aVar != null, "Tried to retrieve non-existent task config with id " + i + ".");
        d dVarB = aVar.b();
        if (dVarB.b()) {
            h(i);
            aVar.c();
            aVar.a();
            aVar.d();
            aVar.e();
            dVarB.a();
            throw null;
        }
        return false;
    }

    public synchronized int k(com.facebook.react.w.a aVar) {
        int iIncrementAndGet;
        iIncrementAndGet = this.c.incrementAndGet();
        l(aVar, iIncrementAndGet);
        return iIncrementAndGet;
    }
}
