package kotlinx.coroutines.flow.internal;

import kotlinx.coroutines.internal.i0;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
final class y<T> implements kotlinx.coroutines.flow.f<T> {
    private final kotlin.t.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f5945b;
    private final kotlin.u.c.p<T, kotlin.t.d<? super kotlin.q>, Object> c;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.UndispatchedContextCollector$emitRef$1", f = "ChannelFlow.kt", l = {212}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<T, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5946b;
        /* synthetic */ Object c;
        final /* synthetic */ kotlinx.coroutines.flow.f<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = fVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(T t2, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(t2, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.d, dVar);
            aVar.c = obj;
            return aVar;
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.t.d to kotlinx.coroutines.flow.internal.y$a for r3v1 'this'  kotlin.t.d
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r4) {
            /*
                r3 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                int r1 = r3.f5946b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.m.b(r4)
                goto L27
            Lf:
                java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r4.<init>(r0)
                throw r4
            L17:
                kotlin.m.b(r4)
                java.lang.Object r4 = r3.c
                kotlinx.coroutines.flow.f<T> r1 = r3.d
                r3.f5946b = r2
                java.lang.Object r4 = r1.b(r4, r3)
                if (r4 != r0) goto L27
                return r0
            L27:
                kotlin.q r4 = kotlin.q.a
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.y.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public y(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.g gVar) {
        this.a = gVar;
        this.f5945b = i0.b(gVar);
        this.c = new a(fVar, null);
    }

    @Override // kotlinx.coroutines.flow.f
    public Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) {
        Object objB = e.b(this.a, t2, this.f5945b, this.c, dVar);
        return objB == kotlin.coroutines.intrinsics.c.d() ? objB : kotlin.q.a;
    }
}
