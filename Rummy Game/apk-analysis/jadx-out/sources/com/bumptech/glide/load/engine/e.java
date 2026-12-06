package com.bumptech.glide.load.engine;

import java.io.File;

/* JADX INFO: compiled from: DataCacheWriter.java */
/* JADX INFO: loaded from: classes.dex */
class e<DataType> implements com.bumptech.glide.load.engine.z.a.b {
    private final com.bumptech.glide.load.a<DataType> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final DataType f2254b;
    private final com.bumptech.glide.load.f c;

    e(com.bumptech.glide.load.a<DataType> aVar, DataType datatype, com.bumptech.glide.load.f fVar) {
        this.a = aVar;
        this.f2254b = datatype;
        this.c = fVar;
    }

    @Override // com.bumptech.glide.load.engine.z.a.b
    public boolean a(File file) {
        return this.a.a(this.f2254b, file, this.c);
    }
}
