package com.clevertap.android.sdk.task;

import java.util.concurrent.Executor;

/* JADX INFO: compiled from: Executable.java */
/* JADX INFO: loaded from: classes.dex */
abstract class c<TResult> {
    protected final Executor a;

    c(Executor executor) {
        this.a = executor;
    }

    abstract void a(TResult tresult);
}
