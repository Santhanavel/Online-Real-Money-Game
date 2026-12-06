package com.facebook.imagepipeline.memory;

import java.util.LinkedList;

/* JADX INFO: compiled from: OOMSoftReferenceBucket.java */
/* JADX INFO: loaded from: classes.dex */
class z<V> extends f<V> {
    private LinkedList<com.facebook.common.references.f<V>> f;

    public z(int i, int i2, int i3) {
        super(i, i2, i3, false);
        this.f = new LinkedList<>();
    }

    @Override // com.facebook.imagepipeline.memory.f
    void a(V v) {
        com.facebook.common.references.f<V> fVarPoll = this.f.poll();
        if (fVarPoll == null) {
            fVarPoll = new com.facebook.common.references.f<>();
        }
        fVarPoll.c(v);
        this.c.add(fVarPoll);
    }

    @Override // com.facebook.imagepipeline.memory.f
    public V g() {
        com.facebook.common.references.f<V> fVar = (com.facebook.common.references.f) this.c.poll();
        p1.b.d.c.k.g(fVar);
        V vB = fVar.b();
        fVar.a();
        this.f.add(fVar);
        return vB;
    }
}
