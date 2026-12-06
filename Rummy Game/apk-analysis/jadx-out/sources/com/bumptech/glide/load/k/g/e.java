package com.bumptech.glide.load.k.g;

import com.bumptech.glide.load.engine.p;

/* JADX INFO: compiled from: GifDrawableResource.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends com.bumptech.glide.load.k.e.b<c> implements p {
    public e(c cVar) {
        super(cVar);
    }

    @Override // com.bumptech.glide.load.engine.t
    public int b() {
        return ((c) this.a).i();
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<c> c() {
        return c.class;
    }

    @Override // com.bumptech.glide.load.k.e.b, com.bumptech.glide.load.engine.p
    public void initialize() {
        ((c) this.a).e().prepareToDraw();
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
        ((c) this.a).stop();
        ((c) this.a).k();
    }
}
