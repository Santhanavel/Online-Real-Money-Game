package com.bumptech.glide.load.data;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: DataRewinderRegistry.java */
/* JADX INFO: loaded from: classes.dex */
public class f {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e.a<?> f2219b = new a();
    private final Map<Class<?>, e.a<?>> a = new HashMap();

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    class a implements e.a<Object> {
        a() {
        }

        @Override // com.bumptech.glide.load.data.e.a
        public Class<Object> a() {
            throw new UnsupportedOperationException("Not implemented");
        }

        @Override // com.bumptech.glide.load.data.e.a
        public e<Object> b(Object obj) {
            return new b(obj);
        }
    }

    /* JADX INFO: compiled from: DataRewinderRegistry.java */
    private static final class b implements e<Object> {
        private final Object a;

        b(Object obj) {
            this.a = obj;
        }

        @Override // com.bumptech.glide.load.data.e
        public Object a() {
            return this.a;
        }

        @Override // com.bumptech.glide.load.data.e
        public void b() {
        }
    }

    public synchronized <T> e<T> a(T t2) {
        e.a<?> aVar;
        com.bumptech.glide.p.j.d(t2);
        aVar = this.a.get(t2.getClass());
        if (aVar == null) {
            for (e.a<?> aVar2 : this.a.values()) {
                if (aVar2.a().isAssignableFrom(t2.getClass())) {
                    aVar = aVar2;
                    break;
                }
            }
        }
        if (aVar == null) {
            aVar = f2219b;
        }
        return (e<T>) aVar.b(t2);
    }

    public synchronized void b(e.a<?> aVar) {
        this.a.put(aVar.a(), aVar);
    }
}
