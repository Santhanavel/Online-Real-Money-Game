package com.google.protobuf;

import com.google.protobuf.t.b;
import java.io.IOException;
import java.util.Map;

/* JADX INFO: compiled from: ExtensionSchema.java */
/* JADX INFO: loaded from: classes2.dex */
abstract class p<T extends t.b<T>> {
    p() {
    }

    abstract int a(Map.Entry<?, ?> entry);

    abstract Object b(o oVar, n0 n0Var, int i);

    abstract t<T> c(Object obj);

    abstract t<T> d(Object obj);

    abstract boolean e(n0 n0Var);

    abstract void f(Object obj);

    abstract <UT, UB> UB g(b1 b1Var, Object obj, o oVar, t<T> tVar, UB ub, i1<UT, UB> i1Var) throws IOException;

    abstract void h(b1 b1Var, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void i(h hVar, Object obj, o oVar, t<T> tVar) throws IOException;

    abstract void j(Writer writer, Map.Entry<?, ?> entry) throws IOException;
}
