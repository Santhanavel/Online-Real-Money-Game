package org.greenrobot.eventbus;

import android.os.Looper;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

/* JADX INFO: compiled from: EventBusBuilder.java */
/* JADX INFO: loaded from: classes4.dex */
public class d {
    private static final ExecutorService m = Executors.newCachedThreadPool();

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    boolean f6779e;
    boolean g;
    boolean h;
    List<org.greenrobot.eventbus.r.b> j;
    f k;
    g l;
    boolean a = true;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    boolean f6778b = true;
    boolean c = true;
    boolean d = true;
    boolean f = true;
    ExecutorService i = m;

    d() {
    }

    static Object b() {
        try {
            return Looper.getMainLooper();
        } catch (RuntimeException unused) {
            return null;
        }
    }

    public c a() {
        return new c(this);
    }

    f c() {
        f fVar = this.k;
        return fVar != null ? fVar : f.a.a();
    }

    g d() {
        Object objB;
        g gVar = this.l;
        if (gVar != null) {
            return gVar;
        }
        if (!org.greenrobot.eventbus.q.a.c() || (objB = b()) == null) {
            return null;
        }
        return new g.a((Looper) objB);
    }
}
