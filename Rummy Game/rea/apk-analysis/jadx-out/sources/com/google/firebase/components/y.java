package com.google.firebase.components;

/* JADX INFO: compiled from: OptionalProvider.java */
/* JADX INFO: loaded from: classes2.dex */
class y<T> implements com.google.firebase.m.b<T>, com.google.firebase.m.a<T> {
    private static final com.google.firebase.m.a.InterfaceC0278a<Object> c = new com.google.firebase.m.a.InterfaceC0278a() { // from class: com.google.firebase.components.k
        @Override // com.google.firebase.m.a.InterfaceC0278a
        public final void a(com.google.firebase.m.b bVar) {
            y.c(bVar);
        }
    };
    private static final com.google.firebase.m.b<Object> d = new com.google.firebase.m.b() { // from class: com.google.firebase.components.j
        @Override // com.google.firebase.m.b
        public final Object get() {
            return y.d();
        }
    };
    private com.google.firebase.m.a.InterfaceC0278a<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private volatile com.google.firebase.m.b<T> f4464b;

    private y(com.google.firebase.m.a.InterfaceC0278a<T> interfaceC0278a, com.google.firebase.m.b<T> bVar) {
        this.a = interfaceC0278a;
        this.f4464b = bVar;
    }

    static <T> y<T> b() {
        return new y<>(c, d);
    }

    static /* synthetic */ void c(com.google.firebase.m.b bVar) {
    }

    static /* synthetic */ Object d() {
        return null;
    }

    static /* synthetic */ void e(com.google.firebase.m.a.InterfaceC0278a interfaceC0278a, com.google.firebase.m.a.InterfaceC0278a interfaceC0278a2, com.google.firebase.m.b bVar) {
        interfaceC0278a.a(bVar);
        interfaceC0278a2.a(bVar);
    }

    static <T> y<T> f(com.google.firebase.m.b<T> bVar) {
        return new y<>(null, bVar);
    }

    @Override // com.google.firebase.m.a
    public void a(final com.google.firebase.m.a.InterfaceC0278a<T> interfaceC0278a) {
        com.google.firebase.m.b<T> bVar;
        com.google.firebase.m.b<T> bVar2 = this.f4464b;
        if (bVar2 != d) {
            interfaceC0278a.a(bVar2);
            return;
        }
        com.google.firebase.m.b<T> bVar3 = null;
        synchronized (this) {
            bVar = this.f4464b;
            if (bVar != d) {
                bVar3 = bVar;
            } else {
                final com.google.firebase.m.a.InterfaceC0278a<T> interfaceC0278a2 = this.a;
                this.a = new com.google.firebase.m.a.InterfaceC0278a() { // from class: com.google.firebase.components.i
                    @Override // com.google.firebase.m.a.InterfaceC0278a
                    public final void a(com.google.firebase.m.b bVar4) {
                        y.e(interfaceC0278a2, interfaceC0278a, bVar4);
                    }
                };
            }
        }
        if (bVar3 != null) {
            interfaceC0278a.a(bVar);
        }
    }

    void g(com.google.firebase.m.b<T> bVar) {
        com.google.firebase.m.a.InterfaceC0278a<T> interfaceC0278a;
        if (this.f4464b != d) {
            throw new IllegalStateException("provide() can be called only once.");
        }
        synchronized (this) {
            interfaceC0278a = this.a;
            this.a = null;
            this.f4464b = bVar;
        }
        interfaceC0278a.a(bVar);
    }

    @Override // com.google.firebase.m.b
    public T get() {
        return this.f4464b.get();
    }
}
