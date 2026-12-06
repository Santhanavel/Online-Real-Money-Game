package com.facebook.imagepipeline.producers;

import com.facebook.imagepipeline.common.Priority;
import com.facebook.imagepipeline.image.EncodedImageOrigin;
import com.facebook.imagepipeline.request.ImageRequest;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* JADX INFO: compiled from: BaseProducerContext.java */
/* JADX INFO: loaded from: classes.dex */
public class d implements o0 {
    public static final Set<String> n = p1.b.d.c.h.a("id", "uri_source");
    private final ImageRequest a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f2895b;
    private final String c;
    private final q0 d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Object f2896e;
    private final ImageRequest.RequestLevel f;
    private final Map<String, Object> g;
    private boolean h;
    private Priority i;
    private boolean j;
    private boolean k;
    private final List<p0> l;
    private final com.facebook.imagepipeline.c.j m;

    public d(ImageRequest imageRequest, String str, q0 q0Var, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority, com.facebook.imagepipeline.c.j jVar) {
        this(imageRequest, str, null, q0Var, obj, requestLevel, z, z2, priority, jVar);
    }

    public static void r(List<p0> list) {
        if (list == null) {
            return;
        }
        Iterator<p0> it = list.iterator();
        while (it.hasNext()) {
            it.next().a();
        }
    }

    public static void s(List<p0> list) {
        if (list == null) {
            return;
        }
        Iterator<p0> it = list.iterator();
        while (it.hasNext()) {
            it.next().b();
        }
    }

    public static void t(List<p0> list) {
        if (list == null) {
            return;
        }
        Iterator<p0> it = list.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    public static void u(List<p0> list) {
        if (list == null) {
            return;
        }
        Iterator<p0> it = list.iterator();
        while (it.hasNext()) {
            it.next().c();
        }
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public String a() {
        return this.f2895b;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public Object b() {
        return this.f2896e;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public synchronized Priority c() {
        return this.i;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void d(String str, Object obj) {
        if (n.contains(str)) {
            return;
        }
        this.g.put(str, obj);
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public ImageRequest e() {
        return this.a;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void f(p0 p0Var) {
        boolean z;
        synchronized (this) {
            this.l.add(p0Var);
            z = this.k;
        }
        if (z) {
            p0Var.a();
        }
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public com.facebook.imagepipeline.c.j g() {
        return this.m;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public Map<String, Object> getExtras() {
        return this.g;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void h(EncodedImageOrigin encodedImageOrigin) {
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void i(String str, String str2) {
        this.g.put("origin", str);
        this.g.put("origin_sub", str2);
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void j(Map<String, ?> map) {
        if (map == null) {
            return;
        }
        for (Map.Entry<String, ?> entry : map.entrySet()) {
            d(entry.getKey(), entry.getValue());
        }
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public synchronized boolean k() {
        return this.h;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public <T> T l(String str) {
        return (T) this.g.get(str);
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public String m() {
        return this.c;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public void n(String str) {
        i(str, "default");
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public q0 o() {
        return this.d;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public synchronized boolean p() {
        return this.j;
    }

    @Override // com.facebook.imagepipeline.producers.o0
    public ImageRequest.RequestLevel q() {
        return this.f;
    }

    public void v() {
        r(w());
    }

    public synchronized List<p0> w() {
        if (this.k) {
            return null;
        }
        this.k = true;
        return new ArrayList(this.l);
    }

    public synchronized List<p0> x(boolean z) {
        if (z == this.j) {
            return null;
        }
        this.j = z;
        return new ArrayList(this.l);
    }

    public synchronized List<p0> y(boolean z) {
        if (z == this.h) {
            return null;
        }
        this.h = z;
        return new ArrayList(this.l);
    }

    public synchronized List<p0> z(Priority priority) {
        if (priority == this.i) {
            return null;
        }
        this.i = priority;
        return new ArrayList(this.l);
    }

    public d(ImageRequest imageRequest, String str, String str2, q0 q0Var, Object obj, ImageRequest.RequestLevel requestLevel, boolean z, boolean z2, Priority priority, com.facebook.imagepipeline.c.j jVar) {
        EncodedImageOrigin encodedImageOrigin = EncodedImageOrigin.NOT_SET;
        this.a = imageRequest;
        this.f2895b = str;
        HashMap map = new HashMap();
        this.g = map;
        map.put("id", this.f2895b);
        this.g.put("uri_source", imageRequest == null ? "null-request" : imageRequest.r());
        this.c = str2;
        this.d = q0Var;
        this.f2896e = obj;
        this.f = requestLevel;
        this.h = z;
        this.i = priority;
        this.j = z2;
        this.k = false;
        this.l = new ArrayList();
        this.m = jVar;
    }
}
