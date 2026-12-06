package com.facebook.imagepipeline.cache;

import com.facebook.common.memory.PooledByteBuffer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: StagingArea.java */
/* JADX INFO: loaded from: classes.dex */
public class x {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final Class<?> f2831b = x.class;
    private Map<com.facebook.cache.common.b, com.facebook.imagepipeline.image.d> a = new HashMap();

    private x() {
    }

    public static x d() {
        return new x();
    }

    private synchronized void e() {
        p1.b.d.d.a.v(f2831b, "Count = %d", Integer.valueOf(this.a.size()));
    }

    public void a() {
        ArrayList arrayList;
        synchronized (this) {
            arrayList = new ArrayList(this.a.values());
            this.a.clear();
        }
        for (int i = 0; i < arrayList.size(); i++) {
            com.facebook.imagepipeline.image.d dVar = (com.facebook.imagepipeline.image.d) arrayList.get(i);
            if (dVar != null) {
                dVar.close();
            }
        }
    }

    public synchronized boolean b(com.facebook.cache.common.b bVar) {
        p1.b.d.c.k.g(bVar);
        if (!this.a.containsKey(bVar)) {
            return false;
        }
        com.facebook.imagepipeline.image.d dVar = this.a.get(bVar);
        synchronized (dVar) {
            if (com.facebook.imagepipeline.image.d.W(dVar)) {
                return true;
            }
            this.a.remove(bVar);
            p1.b.d.d.a.D(f2831b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(dVar)), bVar.c(), Integer.valueOf(System.identityHashCode(bVar)));
            return false;
        }
    }

    public synchronized com.facebook.imagepipeline.image.d c(com.facebook.cache.common.b bVar) {
        p1.b.d.c.k.g(bVar);
        com.facebook.imagepipeline.image.d dVarB = this.a.get(bVar);
        if (dVarB != null) {
            synchronized (dVarB) {
                if (!com.facebook.imagepipeline.image.d.W(dVarB)) {
                    this.a.remove(bVar);
                    p1.b.d.d.a.D(f2831b, "Found closed reference %d for key %s (%d)", Integer.valueOf(System.identityHashCode(dVarB)), bVar.c(), Integer.valueOf(System.identityHashCode(bVar)));
                    return null;
                }
                dVarB = com.facebook.imagepipeline.image.d.b(dVarB);
            }
        }
        return dVarB;
    }

    public synchronized void f(com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
        p1.b.d.c.k.g(bVar);
        p1.b.d.c.k.b(Boolean.valueOf(com.facebook.imagepipeline.image.d.W(dVar)));
        com.facebook.imagepipeline.image.d.c(this.a.put(bVar, com.facebook.imagepipeline.image.d.b(dVar)));
        e();
    }

    public boolean g(com.facebook.cache.common.b bVar) {
        com.facebook.imagepipeline.image.d dVarRemove;
        p1.b.d.c.k.g(bVar);
        synchronized (this) {
            dVarRemove = this.a.remove(bVar);
        }
        if (dVarRemove == null) {
            return false;
        }
        try {
            return dVarRemove.T();
        } finally {
            dVarRemove.close();
        }
    }

    public synchronized boolean h(com.facebook.cache.common.b bVar, com.facebook.imagepipeline.image.d dVar) {
        p1.b.d.c.k.g(bVar);
        p1.b.d.c.k.g(dVar);
        p1.b.d.c.k.b(Boolean.valueOf(com.facebook.imagepipeline.image.d.W(dVar)));
        com.facebook.imagepipeline.image.d dVar2 = this.a.get(bVar);
        if (dVar2 == null) {
            return false;
        }
        com.facebook.common.references.a<PooledByteBuffer> aVarG = dVar2.g();
        com.facebook.common.references.a<PooledByteBuffer> aVarG2 = dVar.g();
        if (aVarG != null && aVarG2 != null) {
            try {
                if (aVarG.l() == aVarG2.l()) {
                    this.a.remove(bVar);
                    com.facebook.common.references.a.g(aVarG2);
                    com.facebook.common.references.a.g(aVarG);
                    com.facebook.imagepipeline.image.d.c(dVar2);
                    e();
                    return true;
                }
            } catch (Throwable th) {
                com.facebook.common.references.a.g(aVarG2);
                com.facebook.common.references.a.g(aVarG);
                com.facebook.imagepipeline.image.d.c(dVar2);
                throw th;
            }
        }
        com.facebook.common.references.a.g(aVarG2);
        com.facebook.common.references.a.g(aVarG);
        com.facebook.imagepipeline.image.d.c(dVar2);
        return false;
    }
}
