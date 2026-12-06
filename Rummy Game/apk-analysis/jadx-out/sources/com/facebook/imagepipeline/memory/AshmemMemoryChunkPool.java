package com.facebook.imagepipeline.memory;

import android.annotation.TargetApi;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
@TargetApi(27)
public class AshmemMemoryChunkPool extends u {
    @p1.b.d.c.d
    public AshmemMemoryChunkPool(com.facebook.common.memory.c cVar, d0 d0Var, e0 e0Var) {
        super(cVar, d0Var, e0Var);
    }

    @Override // com.facebook.imagepipeline.memory.u
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public a f(int i) {
        return new a(i);
    }
}
