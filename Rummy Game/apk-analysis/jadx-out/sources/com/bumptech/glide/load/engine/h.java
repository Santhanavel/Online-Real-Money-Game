package com.bumptech.glide.load.engine;

import android.util.Log;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: DecodePath.java */
/* JADX INFO: loaded from: classes.dex */
public class h<DataType, ResourceType, Transcode> {
    private final Class<DataType> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<? extends com.bumptech.glide.load.g<DataType, ResourceType>> f2257b;
    private final com.bumptech.glide.load.k.h.e<ResourceType, Transcode> c;
    private final androidx.core.util.e<List<Throwable>> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f2258e;

    /* JADX INFO: compiled from: DecodePath.java */
    interface a<ResourceType> {
        t<ResourceType> a(t<ResourceType> tVar);
    }

    public h(Class<DataType> cls, Class<ResourceType> cls2, Class<Transcode> cls3, List<? extends com.bumptech.glide.load.g<DataType, ResourceType>> list, com.bumptech.glide.load.k.h.e<ResourceType, Transcode> eVar, androidx.core.util.e<List<Throwable>> eVar2) {
        this.a = cls;
        this.f2257b = list;
        this.c = eVar;
        this.d = eVar2;
        this.f2258e = "Failed DecodePath{" + cls.getSimpleName() + "->" + cls2.getSimpleName() + "->" + cls3.getSimpleName() + "}";
    }

    private t<ResourceType> b(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.f fVar) throws GlideException {
        List<Throwable> listB = this.d.b();
        com.bumptech.glide.p.j.d(listB);
        List<Throwable> list = listB;
        try {
            return c(eVar, i, i2, fVar, list);
        } finally {
            this.d.a(list);
        }
    }

    private t<ResourceType> c(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.f fVar, List<Throwable> list) throws GlideException {
        int size = this.f2257b.size();
        t<ResourceType> tVarB = null;
        for (int i3 = 0; i3 < size; i3++) {
            com.bumptech.glide.load.g<DataType, ResourceType> gVar = this.f2257b.get(i3);
            try {
                if (gVar.a(eVar.a(), fVar)) {
                    tVarB = gVar.b(eVar.a(), i, i2, fVar);
                }
            } catch (IOException | OutOfMemoryError | RuntimeException e2) {
                if (Log.isLoggable("DecodePath", 2)) {
                    Log.v("DecodePath", "Failed to decode data for " + gVar, e2);
                }
                list.add(e2);
            }
            if (tVarB != null) {
                break;
            }
        }
        if (tVarB != null) {
            return tVarB;
        }
        throw new GlideException(this.f2258e, new ArrayList(list));
    }

    public t<Transcode> a(com.bumptech.glide.load.data.e<DataType> eVar, int i, int i2, com.bumptech.glide.load.f fVar, a<ResourceType> aVar) throws GlideException {
        return this.c.a(aVar.a(b(eVar, i, i2, fVar)), fVar);
    }

    public String toString() {
        return "DecodePath{ dataClass=" + this.a + ", decoders=" + this.f2257b + ", transcoder=" + this.c + '}';
    }
}
