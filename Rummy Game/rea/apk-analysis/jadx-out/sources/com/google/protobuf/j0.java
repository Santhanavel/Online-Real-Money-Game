package com.google.protobuf;

import java.util.Map;

/* JADX INFO: compiled from: MapFieldSchemaLite.java */
/* JADX INFO: loaded from: classes2.dex */
class j0 implements i0 {
    j0() {
    }

    private static <K, V> int i(int i, Object obj, Object obj2) {
        h0 h0Var = (h0) obj;
        g0 g0Var = (g0) obj2;
        int iA = 0;
        if (h0Var.isEmpty()) {
            return 0;
        }
        for (Map.Entry<K, V> entry : h0Var.entrySet()) {
            iA += g0Var.a(i, entry.getKey(), entry.getValue());
        }
        return iA;
    }

    private static <K, V> h0<K, V> j(Object obj, Object obj2) {
        h0<K, V> h0VarK = (h0) obj;
        h0<K, V> h0Var = (h0) obj2;
        if (!h0Var.isEmpty()) {
            if (!h0VarK.h()) {
                h0VarK = h0VarK.k();
            }
            h0VarK.j(h0Var);
        }
        return h0VarK;
    }

    @Override // com.google.protobuf.i0
    public Object a(Object obj, Object obj2) {
        return j(obj, obj2);
    }

    @Override // com.google.protobuf.i0
    public Object b(Object obj) {
        ((h0) obj).i();
        return obj;
    }

    @Override // com.google.protobuf.i0
    public g0.a<?, ?> c(Object obj) {
        return ((g0) obj).c();
    }

    @Override // com.google.protobuf.i0
    public Map<?, ?> d(Object obj) {
        return (h0) obj;
    }

    @Override // com.google.protobuf.i0
    public Object e(Object obj) {
        return h0.d().k();
    }

    @Override // com.google.protobuf.i0
    public int f(int i, Object obj, Object obj2) {
        return i(i, obj, obj2);
    }

    @Override // com.google.protobuf.i0
    public boolean g(Object obj) {
        return !((h0) obj).h();
    }

    @Override // com.google.protobuf.i0
    public Map<?, ?> h(Object obj) {
        return (h0) obj;
    }
}
