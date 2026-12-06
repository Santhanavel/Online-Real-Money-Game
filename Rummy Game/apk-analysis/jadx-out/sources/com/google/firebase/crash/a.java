package com.google.firebase.crash;

import java.util.concurrent.Executor;

/* JADX INFO: loaded from: classes2.dex */
final /* synthetic */ class a implements Executor {
    static final Executor a = new a();

    private a() {
    }

    @Override // java.util.concurrent.Executor
    public final void execute(Runnable runnable) {
        runnable.run();
    }
}
