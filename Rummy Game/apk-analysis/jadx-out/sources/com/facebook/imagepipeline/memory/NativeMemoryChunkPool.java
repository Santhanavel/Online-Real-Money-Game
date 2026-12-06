package com.facebook.imagepipeline.memory;

/* JADX INFO: loaded from: classes.dex */
@p1.b.d.c.d
public class NativeMemoryChunkPool extends u {
    @p1.b.d.c.d
    public NativeMemoryChunkPool(com.facebook.common.memory.c cVar, d0 d0Var, e0 e0Var) {
        super(cVar, d0Var, e0Var);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.facebook.imagepipeline.memory.u
    /* JADX INFO: renamed from: E, reason: merged with bridge method [inline-methods] */
    public NativeMemoryChunk f(int i) {
        return new NativeMemoryChunk(i);
    }
}
