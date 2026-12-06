package com.bumptech.glide.load.k.d;

import com.bumptech.glide.load.engine.t;
import com.bumptech.glide.p.j;

/* JADX INFO: compiled from: BytesResource.java */
/* JADX INFO: loaded from: classes.dex */
public class b implements t<byte[]> {
    private final byte[] a;

    public b(byte[] bArr) {
        j.d(bArr);
        this.a = bArr;
    }

    @Override // com.bumptech.glide.load.engine.t
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public byte[] get() {
        return this.a;
    }

    @Override // com.bumptech.glide.load.engine.t
    public int b() {
        return this.a.length;
    }

    @Override // com.bumptech.glide.load.engine.t
    public Class<byte[]> c() {
        return byte[].class;
    }

    @Override // com.bumptech.glide.load.engine.t
    public void recycle() {
    }
}
