package com.facebook.drawee.backends.pipeline;

import android.content.Context;
import com.facebook.imagepipeline.c.h;
import com.facebook.imagepipeline.c.l;
import java.util.Set;
import p1.b.d.c.n;

/* JADX INFO: compiled from: PipelineDraweeControllerBuilderSupplier.java */
/* JADX INFO: loaded from: classes.dex */
public class f implements n<e> {
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final h f2705b;
    private final g c;
    private final Set<com.facebook.drawee.controller.c> d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Set<com.facebook.fresco.ui.common.b> f2706e;
    private final com.facebook.drawee.backends.pipeline.i.f f;

    public f(Context context, b bVar) {
        this(context, l.l(), bVar);
    }

    @Override // p1.b.d.c.n
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public e get() {
        return new e(this.a, this.c, this.f2705b, this.d, this.f2706e).M(this.f);
    }

    public f(Context context, l lVar, b bVar) {
        this(context, lVar, null, null, bVar);
    }

    public f(Context context, l lVar, Set<com.facebook.drawee.controller.c> set, Set<com.facebook.fresco.ui.common.b> set2, b bVar) {
        this.a = context;
        this.f2705b = lVar.j();
        if (bVar != null && bVar.d() != null) {
            this.c = bVar.d();
        } else {
            this.c = new g();
        }
        this.c.a(context.getResources(), com.facebook.drawee.components.a.b(), lVar.b(context), p1.b.d.b.f.g(), this.f2705b.j(), bVar != null ? bVar.a() : null, bVar != null ? bVar.b() : null);
        this.d = set;
        this.f2706e = set2;
        this.f = bVar != null ? bVar.c() : null;
    }
}
