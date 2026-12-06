package com.bumptech.glide.load.engine.z;

import java.io.File;

/* JADX INFO: compiled from: DiskLruCacheFactory.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements com.bumptech.glide.load.engine.z.a.InterfaceC0125a {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f2304b;

    /* JADX INFO: compiled from: DiskLruCacheFactory.java */
    public interface a {
        File a();
    }

    public d(a aVar, long j) {
        this.a = j;
        this.f2304b = aVar;
    }

    @Override // com.bumptech.glide.load.engine.z.a.InterfaceC0125a
    public com.bumptech.glide.load.engine.z.a F() {
        File fileA = this.f2304b.a();
        if (fileA == null) {
            return null;
        }
        if (fileA.isDirectory() || fileA.mkdirs()) {
            return e.c(fileA, this.a);
        }
        return null;
    }
}
