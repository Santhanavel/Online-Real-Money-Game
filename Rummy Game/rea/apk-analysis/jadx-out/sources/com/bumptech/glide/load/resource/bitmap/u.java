package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import android.os.ParcelFileDescriptor;
import java.io.IOException;

/* JADX INFO: compiled from: ParcelFileDescriptorBitmapDecoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class u implements com.bumptech.glide.load.g<ParcelFileDescriptor, Bitmap> {
    private final l a;

    public u(l lVar) {
        this.a = lVar;
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.bumptech.glide.load.engine.t<Bitmap> b(ParcelFileDescriptor parcelFileDescriptor, int i, int i2, com.bumptech.glide.load.f fVar) throws IOException {
        return this.a.d(parcelFileDescriptor, i, i2, fVar);
    }

    @Override // com.bumptech.glide.load.g
    /* JADX INFO: renamed from: d, reason: merged with bridge method [inline-methods] */
    public boolean a(ParcelFileDescriptor parcelFileDescriptor, com.bumptech.glide.load.f fVar) {
        return this.a.o(parcelFileDescriptor);
    }
}
