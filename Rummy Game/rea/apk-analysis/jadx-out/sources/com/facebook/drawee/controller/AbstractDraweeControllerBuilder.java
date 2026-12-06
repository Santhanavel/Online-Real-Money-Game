package com.facebook.drawee.controller;

import android.content.Context;
import android.graphics.drawable.Animatable;
import com.facebook.datasource.f;
import com.facebook.drawee.controller.AbstractDraweeControllerBuilder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import p1.b.d.c.j;
import p1.b.d.c.k;
import p1.b.d.c.n;

/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractDraweeControllerBuilder<BUILDER extends AbstractDraweeControllerBuilder<BUILDER, REQUEST, IMAGE, INFO>, REQUEST, IMAGE, INFO> implements com.facebook.drawee.c.d {
    private static final c<Object> q = new a();
    private static final NullPointerException r = new NullPointerException("No image request was specified!");
    private static final AtomicLong s = new AtomicLong();
    private final Context a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Set<c> f2725b;
    private final Set<com.facebook.fresco.ui.common.b> c;
    private Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private REQUEST f2726e;
    private REQUEST f;
    private REQUEST[] g;
    private boolean h;
    private n<com.facebook.datasource.b<IMAGE>> i;
    private c<? super INFO> j;
    private d k;
    private boolean l;
    private boolean m;
    private boolean n;
    private String o;
    private com.facebook.drawee.c.a p;

    public enum CacheLevel {
        FULL_FETCH,
        DISK_CACHE,
        BITMAP_MEMORY_CACHE
    }

    static class a extends com.facebook.drawee.controller.b<Object> {
        a() {
        }

        @Override // com.facebook.drawee.controller.b, com.facebook.drawee.controller.c
        public void onFinalImageSet(String str, Object obj, Animatable animatable) {
            if (animatable != null) {
                animatable.start();
            }
        }
    }

    class b implements n<com.facebook.datasource.b<IMAGE>> {
        final /* synthetic */ com.facebook.drawee.c.a a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ String f2727b;
        final /* synthetic */ Object c;
        final /* synthetic */ Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ CacheLevel f2728e;

        b(com.facebook.drawee.c.a aVar, String str, Object obj, Object obj2, CacheLevel cacheLevel) {
            this.a = aVar;
            this.f2727b = str;
            this.c = obj;
            this.d = obj2;
            this.f2728e = cacheLevel;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // p1.b.d.c.n
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public com.facebook.datasource.b<IMAGE> get() {
            return AbstractDraweeControllerBuilder.this.i(this.a, this.f2727b, this.c, this.d, this.f2728e);
        }

        public String toString() {
            j.b bVarC = j.c(this);
            bVarC.b("request", this.c.toString());
            return bVarC.toString();
        }
    }

    protected AbstractDraweeControllerBuilder(Context context, Set<c> set, Set<com.facebook.fresco.ui.common.b> set2) {
        this.a = context;
        this.f2725b = set;
        this.c = set2;
        s();
    }

    protected static String e() {
        return String.valueOf(s.getAndIncrement());
    }

    private void s() {
        this.d = null;
        this.f2726e = null;
        this.f = null;
        this.g = null;
        this.h = true;
        this.j = null;
        this.k = null;
        this.l = false;
        this.m = false;
        this.p = null;
        this.o = null;
    }

    public BUILDER A(Object obj) {
        this.d = obj;
        r();
        return this;
    }

    public BUILDER B(c<? super INFO> cVar) {
        this.j = cVar;
        r();
        return this;
    }

    public BUILDER C(REQUEST request) {
        this.f2726e = request;
        r();
        return this;
    }

    public BUILDER D(REQUEST request) {
        this.f = request;
        r();
        return this;
    }

    public BUILDER E(com.facebook.drawee.c.a aVar) {
        this.p = aVar;
        r();
        return this;
    }

    protected void G() {
        boolean z = false;
        k.j(this.g == null || this.f2726e == null, "Cannot specify both ImageRequest and FirstAvailableImageRequests!");
        if (this.i == null || (this.g == null && this.f2726e == null && this.f == null)) {
            z = true;
        }
        k.j(z, "Cannot specify DataSourceSupplier with other ImageRequests! Use one or the other.");
    }

    @Override // com.facebook.drawee.c.d
    public /* bridge */ /* synthetic */ com.facebook.drawee.c.d b(com.facebook.drawee.c.a aVar) {
        E(aVar);
        return this;
    }

    @Override // com.facebook.drawee.c.d
    /* JADX INFO: renamed from: c, reason: merged with bridge method [inline-methods] */
    public com.facebook.drawee.controller.a F() {
        REQUEST request;
        G();
        if (this.f2726e == null && this.g == null && (request = this.f) != null) {
            this.f2726e = request;
            this.f = null;
        }
        return d();
    }

    protected com.facebook.drawee.controller.a d() {
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.a("AbstractDraweeControllerBuilder#buildController");
        }
        com.facebook.drawee.controller.a aVarW = w();
        aVarW.c0(q());
        aVarW.Y(g());
        aVarW.a0(h());
        v(aVarW);
        t(aVarW);
        if (com.facebook.imagepipeline.j.b.d()) {
            com.facebook.imagepipeline.j.b.b();
        }
        return aVarW;
    }

    public Object f() {
        return this.d;
    }

    public String g() {
        return this.o;
    }

    public d h() {
        return this.k;
    }

    protected abstract com.facebook.datasource.b<IMAGE> i(com.facebook.drawee.c.a aVar, String str, REQUEST request, Object obj, CacheLevel cacheLevel);

    protected n<com.facebook.datasource.b<IMAGE>> j(com.facebook.drawee.c.a aVar, String str, REQUEST request) {
        return k(aVar, str, request, CacheLevel.FULL_FETCH);
    }

    protected n<com.facebook.datasource.b<IMAGE>> k(com.facebook.drawee.c.a aVar, String str, REQUEST request, CacheLevel cacheLevel) {
        return new b(aVar, str, request, f(), cacheLevel);
    }

    protected n<com.facebook.datasource.b<IMAGE>> l(com.facebook.drawee.c.a aVar, String str, REQUEST[] requestArr, boolean z) {
        ArrayList arrayList = new ArrayList(requestArr.length * 2);
        if (z) {
            for (REQUEST request : requestArr) {
                arrayList.add(k(aVar, str, request, CacheLevel.BITMAP_MEMORY_CACHE));
            }
        }
        for (REQUEST request2 : requestArr) {
            arrayList.add(j(aVar, str, request2));
        }
        return com.facebook.datasource.e.b(arrayList);
    }

    public REQUEST[] m() {
        return this.g;
    }

    public REQUEST n() {
        return this.f2726e;
    }

    public REQUEST o() {
        return this.f;
    }

    public com.facebook.drawee.c.a p() {
        return this.p;
    }

    public boolean q() {
        return this.n;
    }

    protected final BUILDER r() {
        return this;
    }

    protected void t(com.facebook.drawee.controller.a aVar) {
        Set<c> set = this.f2725b;
        if (set != null) {
            Iterator<c> it = set.iterator();
            while (it.hasNext()) {
                aVar.k(it.next());
            }
        }
        Set<com.facebook.fresco.ui.common.b> set2 = this.c;
        if (set2 != null) {
            Iterator<com.facebook.fresco.ui.common.b> it2 = set2.iterator();
            while (it2.hasNext()) {
                aVar.l(it2.next());
            }
        }
        c<? super INFO> cVar = this.j;
        if (cVar != null) {
            aVar.k(cVar);
        }
        if (this.m) {
            aVar.k(q);
        }
    }

    protected void u(com.facebook.drawee.controller.a aVar) {
        if (aVar.v() == null) {
            aVar.b0(com.facebook.drawee.b.a.c(this.a));
        }
    }

    protected void v(com.facebook.drawee.controller.a aVar) {
        if (this.l) {
            aVar.B().d(this.l);
            u(aVar);
        }
    }

    protected abstract com.facebook.drawee.controller.a w();

    protected n<com.facebook.datasource.b<IMAGE>> x(com.facebook.drawee.c.a aVar, String str) {
        n<com.facebook.datasource.b<IMAGE>> nVar = this.i;
        if (nVar != null) {
            return nVar;
        }
        n<com.facebook.datasource.b<IMAGE>> nVarL = null;
        REQUEST request = this.f2726e;
        if (request != null) {
            nVarL = j(aVar, str, request);
        } else {
            REQUEST[] requestArr = this.g;
            if (requestArr != null) {
                nVarL = l(aVar, str, requestArr, this.h);
            }
        }
        if (nVarL != null && this.f != null) {
            ArrayList arrayList = new ArrayList(2);
            arrayList.add(nVarL);
            arrayList.add(j(aVar, str, this.f));
            nVarL = f.c(arrayList, false);
        }
        return nVarL == null ? com.facebook.datasource.c.a(r) : nVarL;
    }

    public BUILDER y() {
        s();
        r();
        return this;
    }

    public BUILDER z(boolean z) {
        this.m = z;
        r();
        return this;
    }
}
