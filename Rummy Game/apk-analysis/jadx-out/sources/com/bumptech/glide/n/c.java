package com.bumptech.glide.n;

import com.bumptech.glide.load.engine.h;
import com.bumptech.glide.load.engine.r;
import com.bumptech.glide.load.k.h.g;
import com.bumptech.glide.p.i;
import java.util.Collections;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: LoadPathCache.java */
/* JADX INFO: loaded from: classes.dex */
public class c {
    private static final r<?, ?, ?> c = new r<>(Object.class, Object.class, Object.class, Collections.singletonList(new h(Object.class, Object.class, Object.class, Collections.emptyList(), new g(), null)), null);
    private final u.b.a<i, r<?, ?, ?>> a = new u.b.a<>();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AtomicReference<i> f2388b = new AtomicReference<>();

    private i b(Class<?> cls, Class<?> cls2, Class<?> cls3) {
        i andSet = this.f2388b.getAndSet(null);
        if (andSet == null) {
            andSet = new i();
        }
        andSet.a(cls, cls2, cls3);
        return andSet;
    }

    public <Data, TResource, Transcode> r<Data, TResource, Transcode> a(Class<Data> cls, Class<TResource> cls2, Class<Transcode> cls3) {
        r<Data, TResource, Transcode> rVar;
        i iVarB = b(cls, cls2, cls3);
        synchronized (this.a) {
            rVar = (r) this.a.get(iVarB);
        }
        this.f2388b.set(iVarB);
        return rVar;
    }

    public boolean c(r<?, ?, ?> rVar) {
        return c.equals(rVar);
    }

    public void d(Class<?> cls, Class<?> cls2, Class<?> cls3, r<?, ?, ?> rVar) {
        synchronized (this.a) {
            u.b.a<i, r<?, ?, ?>> aVar = this.a;
            i iVar = new i(cls, cls2, cls3);
            if (rVar == null) {
                rVar = c;
            }
            aVar.put(iVar, rVar);
        }
    }
}
