package com.bumptech.glide.load.engine.y;

/* JADX INFO: compiled from: ByteArrayAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public final class g implements a<byte[]> {
    @Override // com.bumptech.glide.load.engine.y.a
    public String a() {
        return "ByteArrayPool";
    }

    @Override // com.bumptech.glide.load.engine.y.a
    public int b() {
        return 1;
    }

    @Override // com.bumptech.glide.load.engine.y.a
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public int c(byte[] bArr) {
        return bArr.length;
    }

    @Override // com.bumptech.glide.load.engine.y.a
    /* JADX INFO: renamed from: e, reason: merged with bridge method [inline-methods] */
    public byte[] newArray(int i) {
        return new byte[i];
    }
}
