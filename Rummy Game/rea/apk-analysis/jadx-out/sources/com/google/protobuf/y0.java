package com.google.protobuf;

import java.io.IOException;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

/* JADX INFO: compiled from: Protobuf.java */
/* JADX INFO: loaded from: classes2.dex */
final class y0 {
    private static final y0 c = new y0();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final ConcurrentMap<Class<?>, c1<?>> f4969b = new ConcurrentHashMap();
    private final d1 a = new f0();

    private y0() {
    }

    public static y0 a() {
        return c;
    }

    public <T> void b(T t2, b1 b1Var, o oVar) throws IOException {
        e(t2).e(t2, b1Var, oVar);
    }

    public c1<?> c(Class<?> cls, c1<?> c1Var) {
        x.b(cls, "messageType");
        x.b(c1Var, "schema");
        return this.f4969b.putIfAbsent(cls, c1Var);
    }

    public <T> c1<T> d(Class<T> cls) {
        x.b(cls, "messageType");
        c1<T> c1Var = (c1) this.f4969b.get(cls);
        if (c1Var != null) {
            return c1Var;
        }
        c1<T> c1VarA = this.a.a(cls);
        c1<T> c1Var2 = (c1<T>) c(cls, c1VarA);
        return c1Var2 != null ? c1Var2 : c1VarA;
    }

    public <T> c1<T> e(T t2) {
        return d(t2.getClass());
    }
}
