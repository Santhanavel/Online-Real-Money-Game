package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.request.ImageRequest;

/* JADX INFO: compiled from: SettableProducerContext.java */
/* JADX INFO: loaded from: classes.dex */
public class u0 extends d {
    public u0(ImageRequest imageRequest, o0 o0Var) {
        this(imageRequest, o0Var.a(), o0Var.m(), o0Var.o(), o0Var.b(), o0Var.q(), o0Var.k(), o0Var.p(), o0Var.c(), o0Var.g());
    }

    public u0(ImageRequest imageRequest, String str, q0 q0Var, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority, com.facebook.imagepipeline.c.j jVar) {
        super(imageRequest, str, q0Var, obj, requestLevel, z, z2, priority, jVar);
    }

    public u0(ImageRequest imageRequest, String str, String str2, q0 q0Var, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority, com.facebook.imagepipeline.c.j jVar) {
        super(imageRequest, str, str2, q0Var, obj, requestLevel, z, z2, priority, jVar);
    }
}
