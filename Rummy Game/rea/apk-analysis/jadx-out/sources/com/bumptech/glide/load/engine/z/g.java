package com.bumptech.glide.load.engine.z;

import android.annotation.SuppressLint;
import com.bumptech.glide.load.engine.t;

/* JADX INFO: compiled from: LruResourceCache.java */
/* JADX INFO: loaded from: classes.dex */
public class g extends com.bumptech.glide.p.g<com.bumptech.glide.load.c, t<?>> implements h {
    private h.a d;

    public g(long j) {
        super(j);
    }

    @Override // com.bumptech.glide.load.engine.z.h
    @SuppressLint({"InlinedApi"})
    public void a(int i) {
        if (i >= 40) {
            b();
        } else if (i >= 20 || i == 15) {
            m(h() / 2);
        }
    }

    @Override // com.bumptech.glide.load.engine.z.h
    public /* bridge */ /* synthetic */ t c(com.bumptech.glide.load.c cVar, t tVar) {
        return (t) super.k(cVar, tVar);
    }

    @Override // com.bumptech.glide.load.engine.z.h
    public /* bridge */ /* synthetic */ t d(com.bumptech.glide.load.c cVar) {
        return (t) super.l(cVar);
    }

    @Override // com.bumptech.glide.load.engine.z.h
    public void e(h.a aVar) {
        this.d = aVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p.g
    /* JADX INFO: renamed from: n, reason: merged with bridge method [inline-methods] */
    public int i(t<?> tVar) {
        return tVar == null ? super.i(null) : tVar.b();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.bumptech.glide.p.g
    /* JADX INFO: renamed from: o, reason: merged with bridge method [inline-methods] */
    public void j(com.bumptech.glide.load.c cVar, t<?> tVar) {
        h.a aVar = this.d;
        if (aVar == null || tVar == null) {
            return;
        }
        aVar.a(tVar);
    }
}
