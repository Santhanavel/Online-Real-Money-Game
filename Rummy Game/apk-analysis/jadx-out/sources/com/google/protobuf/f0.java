package com.google.protobuf;

/* JADX INFO: compiled from: ManifestSchemaFactory.java */
/* JADX INFO: loaded from: classes2.dex */
final class f0 implements d1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final m0 f4929b = new a();
    private final m0 a;

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    static class a implements m0 {
        a() {
        }

        @Override // com.google.protobuf.m0
        public l0 a(Class<?> cls) {
            throw new IllegalStateException("This should never be called.");
        }

        @Override // com.google.protobuf.m0
        public boolean b(Class<?> cls) {
            return false;
        }
    }

    /* JADX INFO: compiled from: ManifestSchemaFactory.java */
    private static class b implements m0 {
        private m0[] a;

        b(m0... m0VarArr) {
            this.a = m0VarArr;
        }

        @Override // com.google.protobuf.m0
        public l0 a(Class<?> cls) {
            for (m0 m0Var : this.a) {
                if (m0Var.b(cls)) {
                    return m0Var.a(cls);
                }
            }
            throw new UnsupportedOperationException("No factory is available for message type: " + cls.getName());
        }

        @Override // com.google.protobuf.m0
        public boolean b(Class<?> cls) {
            for (m0 m0Var : this.a) {
                if (m0Var.b(cls)) {
                    return true;
                }
            }
            return false;
        }
    }

    public f0() {
        this(b());
    }

    private static m0 b() {
        return new b(v.c(), c());
    }

    private static m0 c() {
        try {
            return (m0) Class.forName("com.google.protobuf.DescriptorMessageInfoFactory").getDeclaredMethod("getInstance", new Class[0]).invoke(null, new Object[0]);
        } catch (Exception unused) {
            return f4929b;
        }
    }

    private static boolean d(l0 l0Var) {
        return l0Var.c() == ProtoSyntax.PROTO2;
    }

    private static <T> c1<T> e(Class<T> cls, l0 l0Var) {
        if (GeneratedMessageLite.class.isAssignableFrom(cls)) {
            return d(l0Var) ? q0.N(cls, l0Var, u0.b(), d0.b(), e1.M(), r.b(), k0.b()) : q0.N(cls, l0Var, u0.b(), d0.b(), e1.M(), null, k0.b());
        }
        return d(l0Var) ? q0.N(cls, l0Var, u0.a(), d0.a(), e1.H(), r.a(), k0.a()) : q0.N(cls, l0Var, u0.a(), d0.a(), e1.I(), null, k0.a());
    }

    @Override // com.google.protobuf.d1
    public <T> c1<T> a(Class<T> cls) {
        e1.J(cls);
        l0 l0VarA = this.a.a(cls);
        if (l0VarA.a()) {
            return GeneratedMessageLite.class.isAssignableFrom(cls) ? r0.l(e1.M(), r.b(), l0VarA.b()) : r0.l(e1.H(), r.a(), l0VarA.b());
        }
        return e(cls, l0VarA);
    }

    private f0(m0 m0Var) {
        x.b(m0Var, "messageInfoFactory");
        this.a = m0Var;
    }
}
