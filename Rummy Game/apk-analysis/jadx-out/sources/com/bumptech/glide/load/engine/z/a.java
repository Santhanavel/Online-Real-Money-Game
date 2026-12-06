package com.bumptech.glide.load.engine.z;

import java.io.File;

/* JADX INFO: compiled from: DiskCache.java */
/* JADX INFO: loaded from: classes.dex */
public interface a {

    /* JADX INFO: renamed from: com.bumptech.glide.load.engine.z.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: DiskCache.java */
    public interface InterfaceC0125a {
        a F();
    }

    /* JADX INFO: compiled from: DiskCache.java */
    public interface b {
        boolean a(File file);
    }

    void a(com.bumptech.glide.load.c cVar, b bVar);

    File b(com.bumptech.glide.load.c cVar);

    void clear();
}
