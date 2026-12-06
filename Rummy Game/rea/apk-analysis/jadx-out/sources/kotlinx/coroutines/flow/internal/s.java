package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.c2;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s<T> extends kotlin.t.j.a.d implements kotlinx.coroutines.flow.f<T>, kotlin.t.j.a.e {
    public final kotlinx.coroutines.flow.f<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.t.g f5942b;
    public final int c;
    private kotlin.t.g d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private kotlin.t.d<? super kotlin.q> f5943e;

    /* JADX INFO: compiled from: SafeCollector.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.p<Integer, kotlin.t.g.b, Integer> {
        public static final a a = new a();

        a() {
            super(2);
        }

        public final Integer a(int i, kotlin.t.g.b bVar) {
            return Integer.valueOf(i + 1);
        }

        @Override // kotlin.u.c.p
        public /* bridge */ /* synthetic */ Integer l(Integer num, kotlin.t.g.b bVar) {
            return a(num.intValue(), bVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public s(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.g gVar) {
        super(p.a, kotlin.t.h.a);
        this.a = fVar;
        this.f5942b = gVar;
        this.c = ((Number) gVar.fold(0, a.a)).intValue();
    }

    private final void a(kotlin.t.g gVar, kotlin.t.g gVar2, T t2) {
        if (gVar2 instanceof k) {
            p((k) gVar2, t2);
            throw null;
        }
        u.a(this, gVar);
        this.d = gVar;
    }

    private final Object m(kotlin.t.d<? super kotlin.q> dVar, T t2) {
        kotlin.t.g context = dVar.getContext();
        c2.f(context);
        kotlin.t.g gVar = this.d;
        if (gVar != context) {
            a(context, gVar, t2);
        }
        this.f5943e = dVar;
        return t.a.e(this.a, t2, this);
    }

    private final void p(k kVar, Object obj) {
        throw new IllegalStateException(kotlin.text.i.f("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + kVar.a + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Override // kotlinx.coroutines.flow.f
    public Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) {
        try {
            Object objM = m(dVar, t2);
            if (objM == kotlin.coroutines.intrinsics.c.d()) {
                kotlin.t.j.a.h.c(dVar);
            }
            return objM == kotlin.coroutines.intrinsics.c.d() ? objM : kotlin.q.a;
        } catch (Throwable th) {
            this.d = new k(th);
            throw th;
        }
    }

    @Override // kotlin.t.j.a.a, kotlin.t.j.a.e
    public kotlin.t.j.a.e getCallerFrame() {
        kotlin.t.d<? super kotlin.q> dVar = this.f5943e;
        if (dVar instanceof kotlin.t.j.a.e) {
            return (kotlin.t.j.a.e) dVar;
        }
        return null;
    }

    @Override // kotlin.t.j.a.d, kotlin.t.d
    public kotlin.t.g getContext() {
        kotlin.t.d<? super kotlin.q> dVar = this.f5943e;
        kotlin.t.g context = dVar == null ? null : dVar.getContext();
        return context == null ? kotlin.t.h.a : context;
    }

    @Override // kotlin.t.j.a.a, kotlin.t.j.a.e
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @Override // kotlin.t.j.a.a
    public Object invokeSuspend(Object obj) {
        Throwable thB = kotlin.l.b(obj);
        if (thB != null) {
            this.d = new k(thB);
        }
        kotlin.t.d<? super kotlin.q> dVar = this.f5943e;
        if (dVar != null) {
            dVar.resumeWith(obj);
        }
        return kotlin.coroutines.intrinsics.c.d();
    }

    @Override // kotlin.t.j.a.d, kotlin.t.j.a.a
    public void releaseIntercepted() {
        super.releaseIntercepted();
    }
}
