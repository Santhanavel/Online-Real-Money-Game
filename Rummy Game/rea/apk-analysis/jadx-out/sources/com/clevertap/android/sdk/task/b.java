package com.clevertap.android.sdk.task;

import com.clevertap.android.sdk.n;
import java.util.HashMap;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: CTExecutors.java */
/* JADX INFO: loaded from: classes.dex */
public class b {
    public final d a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final f f2643b;
    public final f c;
    protected final n d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final HashMap<String, h> f2644e;

    b(n nVar) {
        f fVar = new f();
        this.f2643b = fVar;
        this.c = fVar;
        this.f2644e = new HashMap<>();
        this.d = nVar;
    }

    public <TResult> Task<TResult> a() {
        return e(this.a, this.c, "ioTask");
    }

    public <TResult> Task<TResult> b() {
        return e(this.f2643b, this.c, "Main");
    }

    public <TResult> Task<TResult> c() {
        return d(this.d.d());
    }

    public <TResult> Task<TResult> d(String str) {
        if (str == null) {
            throw new IllegalArgumentException("Tag can't be null");
        }
        h hVar = this.f2644e.get(str);
        if (hVar == null) {
            hVar = new h();
            this.f2644e.put(str, hVar);
        }
        return e(hVar, this.c, "PostAsyncSafely");
    }

    public <TResult> Task<TResult> e(Executor executor, Executor executor2, String str) {
        if (executor != null && executor2 != null) {
            return new Task<>(this.d, executor, executor2, str);
        }
        throw new IllegalArgumentException("Can't create task " + str + " with null executors");
    }
}
