package com.facebook.imagepipeline.memory;

/* JADX INFO: compiled from: FlexByteArrayPool.java */
/* JADX INFO: loaded from: classes.dex */
public class p {
    private final com.facebook.common.references.h<byte[]> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    final b f2876b;

    /* JADX INFO: compiled from: FlexByteArrayPool.java */
    class a implements com.facebook.common.references.h<byte[]> {
        a() {
        }

        @Override // com.facebook.common.references.h
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void a(byte[] bArr) {
            p.this.b(bArr);
        }
    }

    /* JADX INFO: compiled from: FlexByteArrayPool.java */
    static class b extends q {
        public b(com.facebook.common.memory.c cVar, d0 d0Var, e0 e0Var) {
            super(cVar, d0Var, e0Var);
        }

        @Override // com.facebook.imagepipeline.memory.BasePool
        f<byte[]> w(int i) {
            o(i);
            return new z(i, this.c.f2870e, 0);
        }
    }

    public p(com.facebook.common.memory.c cVar, d0 d0Var) {
        p1.b.d.c.k.b(Boolean.valueOf(d0Var.f2870e > 0));
        this.f2876b = new b(cVar, d0Var, y.h());
        this.a = new a();
    }

    public com.facebook.common.references.a<byte[]> a(int i) {
        return com.facebook.common.references.a.z(this.f2876b.get(i), this.a);
    }

    public void b(byte[] bArr) {
        this.f2876b.a(bArr);
    }
}
