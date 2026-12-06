package com.google.android.gms.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: compiled from: com.google.android.gms:play-services-tasks@@18.0.1 */
/* JADX INFO: loaded from: classes2.dex */
final class c0<TResult> {
    private final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<b0<TResult>> f4059b;
    private boolean c;

    c0() {
    }

    public final void a(b0<TResult> b0Var) {
        synchronized (this.a) {
            if (this.f4059b == null) {
                this.f4059b = new ArrayDeque();
            }
            this.f4059b.add(b0Var);
        }
    }

    public final void b(Task<TResult> task) {
        b0<TResult> b0VarPoll;
        synchronized (this.a) {
            if (this.f4059b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        b0VarPoll = this.f4059b.poll();
                        if (b0VarPoll == null) {
                            this.c = false;
                            return;
                        }
                    }
                    b0VarPoll.a(task);
                }
            }
        }
    }
}
