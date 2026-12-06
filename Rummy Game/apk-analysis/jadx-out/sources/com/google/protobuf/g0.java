package com.google.protobuf;

import java.io.IOException;

/* JADX INFO: compiled from: MapEntryLite.java */
/* JADX INFO: loaded from: classes2.dex */
public class g0<K, V> {
    private final a<K, V> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final K f4937b;
    private final V c;

    /* JADX INFO: compiled from: MapEntryLite.java */
    static class a<K, V> {
        public final WireFormat.FieldType a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final K f4938b;
        public final WireFormat.FieldType c;
        public final V d;

        public a(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
            this.a = fieldType;
            this.f4938b = k;
            this.c = fieldType2;
            this.d = v;
        }
    }

    private g0(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        this.a = new a<>(fieldType, k, fieldType2, v);
        this.f4937b = k;
        this.c = v;
    }

    static <K, V> int b(a<K, V> aVar, K k, V v) {
        return t.d(aVar.a, 1, k) + t.d(aVar.c, 2, v);
    }

    public static <K, V> g0<K, V> d(WireFormat.FieldType fieldType, K k, WireFormat.FieldType fieldType2, V v) {
        return new g0<>(fieldType, k, fieldType2, v);
    }

    static <K, V> void e(CodedOutputStream codedOutputStream, a<K, V> aVar, K k, V v) throws IOException {
        t.z(codedOutputStream, aVar.a, 1, k);
        t.z(codedOutputStream, aVar.c, 2, v);
    }

    public int a(int i, K k, V v) {
        return CodedOutputStream.U(i) + CodedOutputStream.C(b(this.a, k, v));
    }

    a<K, V> c() {
        return this.a;
    }
}
