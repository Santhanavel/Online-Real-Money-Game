package com.bumptech.glide;

import android.content.Context;
import android.content.ContextWrapper;
import android.widget.ImageView;
import com.bumptech.glide.load.engine.j;
import com.bumptech.glide.request.j.k;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: GlideContext.java */
/* JADX INFO: loaded from: classes.dex */
public class e extends ContextWrapper {
    static final i<?, ?> k = new b();
    private final com.bumptech.glide.load.engine.y.b a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Registry f2179b;
    private final com.bumptech.glide.request.j.g c;
    private final c.a d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<com.bumptech.glide.request.f<Object>> f2180e;
    private final Map<Class<?>, i<?, ?>> f;
    private final j g;
    private final f h;
    private final int i;
    private com.bumptech.glide.request.g j;

    public e(Context context, com.bumptech.glide.load.engine.y.b bVar, Registry registry, com.bumptech.glide.request.j.g gVar, c.a aVar, Map<Class<?>, i<?, ?>> map, List<com.bumptech.glide.request.f<Object>> list, j jVar, f fVar, int i) {
        super(context.getApplicationContext());
        this.a = bVar;
        this.f2179b = registry;
        this.c = gVar;
        this.d = aVar;
        this.f2180e = list;
        this.f = map;
        this.g = jVar;
        this.h = fVar;
        this.i = i;
    }

    public <X> k<ImageView, X> a(ImageView imageView, Class<X> cls) {
        return this.c.a(imageView, cls);
    }

    public com.bumptech.glide.load.engine.y.b b() {
        return this.a;
    }

    public List<com.bumptech.glide.request.f<Object>> c() {
        return this.f2180e;
    }

    public synchronized com.bumptech.glide.request.g d() {
        if (this.j == null) {
            this.j = this.d.F().lock();
        }
        return this.j;
    }

    public <T> i<?, T> e(Class<T> cls) {
        i<?, T> iVar = (i) this.f.get(cls);
        if (iVar == null) {
            for (Map.Entry<Class<?>, i<?, ?>> entry : this.f.entrySet()) {
                if (entry.getKey().isAssignableFrom(cls)) {
                    iVar = (i) entry.getValue();
                }
            }
        }
        return iVar == null ? (i<?, T>) k : iVar;
    }

    public j f() {
        return this.g;
    }

    public f g() {
        return this.h;
    }

    public int h() {
        return this.i;
    }

    public Registry i() {
        return this.f2179b;
    }
}
