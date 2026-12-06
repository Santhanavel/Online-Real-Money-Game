package com.facebook.react.common.futures;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

/* JADX INFO: loaded from: classes2.dex */
public class SimpleSettableFuture<T> implements Future<T> {
    private final CountDownLatch a = new CountDownLatch(1);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private T f3015b;
    private Exception c;

    private void a() {
        if (this.a.getCount() == 0) {
            throw new RuntimeException("Result has already been set!");
        }
    }

    public T b() {
        try {
            return get();
        } catch (InterruptedException | ExecutionException e2) {
            throw new RuntimeException(e2);
        }
    }

    public void c(T t2) {
        a();
        this.f3015b = t2;
        this.a.countDown();
    }

    @Override // java.util.concurrent.Future
    public boolean cancel(boolean z) {
        throw new UnsupportedOperationException();
    }

    public void d(Exception exc) {
        a();
        this.c = exc;
        this.a.countDown();
    }

    @Override // java.util.concurrent.Future
    public T get() throws ExecutionException, InterruptedException {
        this.a.await();
        if (this.c == null) {
            return this.f3015b;
        }
        throw new ExecutionException(this.c);
    }

    @Override // java.util.concurrent.Future
    public boolean isCancelled() {
        return false;
    }

    @Override // java.util.concurrent.Future
    public boolean isDone() {
        return this.a.getCount() == 0;
    }

    @Override // java.util.concurrent.Future
    public T get(long j, TimeUnit timeUnit) throws ExecutionException, InterruptedException, TimeoutException {
        if (this.a.await(j, timeUnit)) {
            if (this.c == null) {
                return this.f3015b;
            }
            throw new ExecutionException(this.c);
        }
        throw new TimeoutException("Timed out waiting for result");
    }
}
