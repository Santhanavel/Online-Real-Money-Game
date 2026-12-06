package com.clevertap.android.sdk.task;

import com.clevertap.android.sdk.n;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;

/* JADX INFO: loaded from: classes.dex */
public class Task<TResult> {
    protected final n a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected final Executor f2640b;
    protected final Executor c;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected TResult f2641e;
    private final String g;
    protected final List<Object<Exception>> d = new ArrayList();
    protected final List<i<TResult>> f = new ArrayList();

    protected enum STATE {
        FAILED,
        SUCCESS,
        READY_TO_RUN,
        RUNNING
    }

    class a implements Runnable {
        final /* synthetic */ String a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Callable f2642b;

        a(String str, Callable callable) {
            this.a = str;
            this.f2642b = callable;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            try {
                Task.this.a.m().r(Task.this.g + " Task: " + this.a + " starting on..." + Thread.currentThread().getName());
                Object objCall = this.f2642b.call();
                Task.this.a.m().r(Task.this.g + " Task: " + this.a + " executed successfully on..." + Thread.currentThread().getName());
                Task.this.g(objCall);
            } catch (Exception e2) {
                Task.this.f(e2);
                Task.this.a.m().u(Task.this.g + " Task: " + this.a + " failed to execute on..." + Thread.currentThread().getName(), e2);
                e2.printStackTrace();
            }
        }
    }

    Task(n nVar, Executor executor, Executor executor2, String str) {
        STATE state = STATE.READY_TO_RUN;
        this.c = executor;
        this.f2640b = executor2;
        this.a = nVar;
        this.g = str;
    }

    private Runnable e(String str, Callable<TResult> callable) {
        return new a(str, callable);
    }

    public Task<TResult> b(g<TResult> gVar) {
        c(this.f2640b, gVar);
        return this;
    }

    public Task<TResult> c(Executor executor, g<TResult> gVar) {
        if (gVar != null) {
            this.f.add(new i<>(executor, gVar, this.a));
        }
        return this;
    }

    public void d(String str, Callable<TResult> callable) {
        this.c.execute(e(str, callable));
    }

    void f(Exception exc) {
        i(STATE.FAILED);
        Iterator<Object<Exception>> it = this.d.iterator();
        while (it.hasNext()) {
            ((c) it.next()).a(exc);
        }
    }

    void g(TResult tresult) {
        i(STATE.SUCCESS);
        h(tresult);
        Iterator<i<TResult>> it = this.f.iterator();
        while (it.hasNext()) {
            it.next().a(this.f2641e);
        }
    }

    void h(TResult tresult) {
        this.f2641e = tresult;
    }

    void i(STATE state) {
    }

    public Future<?> j(String str, Callable<TResult> callable) {
        Executor executor = this.c;
        if (executor instanceof ExecutorService) {
            return ((ExecutorService) executor).submit(e(str, callable));
        }
        throw new UnsupportedOperationException("Can't use this method without ExecutorService, Use Execute alternatively ");
    }
}
