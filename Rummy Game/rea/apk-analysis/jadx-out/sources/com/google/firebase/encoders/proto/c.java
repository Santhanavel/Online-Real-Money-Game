package com.google.firebase.encoders.proto;

import java.lang.annotation.Annotation;

/* JADX INFO: compiled from: AtProtobuf.java */
/* JADX INFO: loaded from: classes2.dex */
public final class c {
    private int a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Protobuf.IntEncoding f4682b = Protobuf.IntEncoding.DEFAULT;

    /* JADX INFO: compiled from: AtProtobuf.java */
    private static final class a implements Protobuf {
        private final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final Protobuf.IntEncoding f4683b;

        a(int i, Protobuf.IntEncoding intEncoding) {
            this.a = i;
            this.f4683b = intEncoding;
        }

        @Override // java.lang.annotation.Annotation
        public Class<? extends Annotation> annotationType() {
            return Protobuf.class;
        }

        @Override // java.lang.annotation.Annotation
        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Protobuf)) {
                return false;
            }
            Protobuf protobuf = (Protobuf) obj;
            return this.a == protobuf.tag() && this.f4683b.equals(protobuf.intEncoding());
        }

        @Override // java.lang.annotation.Annotation
        public int hashCode() {
            return (this.a ^ 14552422) + (this.f4683b.hashCode() ^ 2041407134);
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public Protobuf.IntEncoding intEncoding() {
            return this.f4683b;
        }

        @Override // com.google.firebase.encoders.proto.Protobuf
        public int tag() {
            return this.a;
        }

        @Override // java.lang.annotation.Annotation
        public String toString() {
            return "@com.google.firebase.encoders.proto.Protobuf(tag=" + this.a + "intEncoding=" + this.f4683b + ')';
        }
    }

    public static c b() {
        return new c();
    }

    public Protobuf a() {
        return new a(this.a, this.f4682b);
    }

    public c c(int i) {
        this.a = i;
        return this;
    }
}
