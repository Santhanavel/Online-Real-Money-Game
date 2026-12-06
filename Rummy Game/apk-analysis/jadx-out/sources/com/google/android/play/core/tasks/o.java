package com.google.android.play.core.tasks;

import java.util.ArrayDeque;
import java.util.Queue;

/* JADX INFO: loaded from: classes2.dex */
final class o<ResultT> {
    private final Object a = new Object();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Queue<n<ResultT>> f4426b;
    private boolean c;

    o() {
    }

    public final void a(n<ResultT> nVar) {
        synchronized (this.a) {
            if (this.f4426b == null) {
                this.f4426b = new ArrayDeque();
            }
            this.f4426b.add(nVar);
        }
    }

    public final void b(d<ResultT> dVar) {
        n<ResultT> nVarPoll;
        synchronized (this.a) {
            if (this.f4426b != null && !this.c) {
                this.c = true;
                while (true) {
                    synchronized (this.a) {
                        nVarPoll = this.f4426b.poll();
                        if (nVarPoll == null) {
                            this.c = false;
                            return;
                        }
                    }
                    nVarPoll.a(dVar);
                }
            }
        }
    }
}
