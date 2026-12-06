package com.facebook.imagepipeline.d;

import com.facebook.imagepipeline.producers.n0;
import com.facebook.imagepipeline.producers.u0;

/* JADX INFO: compiled from: ProducerToDataSourceAdapter.java */
/* JADX INFO: loaded from: classes.dex */
public class d<T> extends a<T> {
    private d(n0<T> n0Var, u0 u0Var, com.facebook.imagepipeline.h.d dVar) {
        super(n0Var, u0Var, dVar);
    }

    public static <T> com.facebook.datasource.b<T> G(n0<T> n0Var, u0 u0Var, com.facebook.imagepipeline.h.d dVar) {
        return new d(n0Var, u0Var, dVar);
    }
}
