package com.bumptech.glide.load.j;

import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: ModelLoader.java */
/* JADX INFO: loaded from: classes.dex */
public interface n<Model, Data> {

    /* JADX INFO: compiled from: ModelLoader.java */
    public static class a<Data> {
        public final com.bumptech.glide.load.c a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final List<com.bumptech.glide.load.c> f2325b;
        public final com.bumptech.glide.load.data.d<Data> c;

        public a(com.bumptech.glide.load.c cVar, com.bumptech.glide.load.data.d<Data> dVar) {
            this(cVar, Collections.emptyList(), dVar);
        }

        public a(com.bumptech.glide.load.c cVar, List<com.bumptech.glide.load.c> list, com.bumptech.glide.load.data.d<Data> dVar) {
            com.bumptech.glide.p.j.d(cVar);
            this.a = cVar;
            com.bumptech.glide.p.j.d(list);
            this.f2325b = list;
            com.bumptech.glide.p.j.d(dVar);
            this.c = dVar;
        }
    }

    boolean a(Model model);

    a<Data> b(Model model, int i, int i2, com.bumptech.glide.load.f fVar);
}
