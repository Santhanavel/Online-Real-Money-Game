package com.bumptech.glide.load.engine;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: LoadPath.java */
/* JADX INFO: loaded from: classes.dex */
public class r<Data, ResourceType, Transcode> {
    private final androidx.core.util.e<List<Throwable>> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends h<Data, ResourceType, Transcode>> f2279b;
    private final String c;

    public r(Class<Data> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<h<Data, ResourceType, Transcode>> list, androidx.core.util.e<List<Throwable>> eVar) {
        this.a = eVar;
        com.bumptech.glide.p.j.c(list);
        this.f2279b = list;
        this.c = "Failed LoadPath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private t<Transcode> b(com.bumptech.glide.load.data.e<Data> eVar, com.bumptech.glide.load.f fVar, int i, int i2, h.a<ResourceType> aVar, List<Throwable> list) throws GlideException {
        int size = this.f2279b.size();
        t<Transcode> tVarA = null;
        for (int i3 = 0; i3 < size; i3++) {
            try {
                tVarA = this.f2279b.get(i3).a(eVar, i, i2, fVar, aVar);
            } catch (GlideException e2) {
                list.add(e2);
            }
            if (tVarA != null) {
                break;
            }
        }
        if (tVarA != null) {
            return tVarA;
        }
        throw new GlideException(this.c, new ArrayList(list));
    }

    public t<Transcode> a(com.bumptech.glide.load.data.e<Data> eVar, com.bumptech.glide.load.f fVar, int i, int i2, h.a<ResourceType> aVar) throws GlideException {
        List<Throwable> listB = this.a.b();
        com.bumptech.glide.p.j.d(listB);
        List<Throwable> list = listB;
        try {
            return b(eVar, fVar, i, i2, aVar, list);
        } finally {
            this.a.a(list);
        }
    }

    public String toString() {
        return "LoadPath{decodePaths=" + Arrays.toString(this.f2279b.toArray()) + '}';
    }
}
