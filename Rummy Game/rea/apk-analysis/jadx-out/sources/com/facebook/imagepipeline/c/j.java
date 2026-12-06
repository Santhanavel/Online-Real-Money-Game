package com.facebook.imagepipeline.c;

import android.content.Context;
import com.facebook.common.memory.PooledByteBuffer;
import com.facebook.imagepipeline.cache.s;
import com.facebook.imagepipeline.cache.t;
import com.facebook.imagepipeline.memory.c0;
import com.facebook.imagepipeline.producers.j0;
import java.util.Set;

/* JADX INFO: compiled from: ImagePipelineConfigInterface.java */
/* JADX INFO: loaded from: classes.dex */
public interface j {
    p1.b.d.c.n<t> A();

    com.facebook.imagepipeline.decoder.b B();

    k C();

    p1.b.d.c.n<t> D();

    f E();

    c0 a();

    Set<com.facebook.imagepipeline.h.d> b();

    int c();

    p1.b.d.c.n<Boolean> d();

    g e();

    com.facebook.imagepipeline.e.a f();

    com.facebook.imagepipeline.cache.a g();

    Context getContext();

    j0 h();

    s<com.facebook.cache.common.b, PooledByteBuffer> i();

    p1.b.b.a.c j();

    Set<com.facebook.imagepipeline.h.e> k();

    com.facebook.imagepipeline.cache.f l();

    boolean m();

    s.a n();

    com.facebook.imagepipeline.decoder.d o();

    p1.b.b.a.c p();

    com.facebook.imagepipeline.cache.o q();

    com.facebook.imagepipeline.cache.i.b<com.facebook.cache.common.b> r();

    boolean s();

    p1.b.d.b.d t();

    Integer u();

    com.facebook.imagepipeline.k.d v();

    com.facebook.common.memory.c w();

    com.facebook.imagepipeline.decoder.c x();

    boolean y();

    p1.b.c.a z();
}
