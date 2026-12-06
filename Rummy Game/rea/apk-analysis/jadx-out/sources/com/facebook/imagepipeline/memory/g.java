package com.facebook.imagepipeline.memory;

import android.util.SparseArray;
import java.util.LinkedList;

/* JADX INFO: compiled from: BucketMap.java */
/* JADX INFO: loaded from: classes.dex */
public class g<T> {
    protected final SparseArray<b<T>> a = new SparseArray<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    b<T> f2873b;
    b<T> c;

    /* JADX INFO: compiled from: BucketMap.java */
    static class b<I> {
        b<I> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f2874b;
        LinkedList<I> c;
        b<I> d;

        public String toString() {
            return "LinkedEntry(key: " + this.f2874b + ")";
        }

        private b(b<I> bVar, int i, LinkedList<I> linkedList, b<I> bVar2) {
            this.a = bVar;
            this.f2874b = i;
            this.c = linkedList;
            this.d = bVar2;
        }
    }

    private void b(b<T> bVar) {
        if (bVar == null || !bVar.c.isEmpty()) {
            return;
        }
        d(bVar);
        this.a.remove(bVar.f2874b);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void c(b<T> bVar) {
        if (this.f2873b == bVar) {
            return;
        }
        d(bVar);
        b<T> bVar2 = this.f2873b;
        if (bVar2 == 0) {
            this.f2873b = bVar;
            this.c = bVar;
        } else {
            bVar.d = bVar2;
            bVar2.a = bVar;
            this.f2873b = bVar;
        }
    }

    private synchronized void d(b<T> bVar) {
        b bVar2 = (b<T>) bVar.a;
        b bVar3 = (b<T>) bVar.d;
        if (bVar2 != null) {
            bVar2.d = bVar3;
        }
        if (bVar3 != null) {
            bVar3.a = bVar2;
        }
        bVar.a = null;
        bVar.d = null;
        if (bVar == this.f2873b) {
            this.f2873b = bVar3;
        }
        if (bVar == this.c) {
            this.c = bVar2;
        }
    }

    public synchronized T a(int i) {
        b<T> bVar = this.a.get(i);
        if (bVar == null) {
            return null;
        }
        T tPollFirst = bVar.c.pollFirst();
        c(bVar);
        return tPollFirst;
    }

    public synchronized void e(int i, T t2) {
        b<T> bVar = this.a.get(i);
        if (bVar == null) {
            bVar = new b<>(null, i, new LinkedList(), null);
            this.a.put(i, bVar);
        }
        bVar.c.addLast(t2);
        c(bVar);
    }

    public synchronized T f() {
        b<T> bVar = this.c;
        if (bVar == null) {
            return null;
        }
        T tPollLast = bVar.c.pollLast();
        b(bVar);
        return tPollLast;
    }
}
