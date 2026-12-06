package com.clevertap.android.sdk.task;

import com.clevertap.android.sdk.n;
import java.util.concurrent.Executor;

/* JADX INFO: compiled from: SuccessExecutable.java */
/* JADX INFO: loaded from: classes.dex */
class i<TResult> extends c<TResult> {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final g<TResult> f2649b;

    /* JADX INFO: compiled from: SuccessExecutable.java */
    class a implements Runnable {
        final /* synthetic */ Object a;

        a(Object obj) {
            this.a = obj;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // java.lang.Runnable
        public void run() {
            i.this.f2649b.onSuccess(this.a);
        }
    }

    protected i(Executor executor, g<TResult> gVar, n nVar) {
        super(executor);
        this.f2649b = gVar;
    }

    @Override // com.clevertap.android.sdk.task.c
    void a(TResult tresult) {
        this.a.execute(new a(tresult));
    }
}
