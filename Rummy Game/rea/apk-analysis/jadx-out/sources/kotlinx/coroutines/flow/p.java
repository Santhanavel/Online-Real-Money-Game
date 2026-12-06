package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class p {

    /* JADX INFO: Add missing generic type declarations: [R, T] */
    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$mapLatest$1", f = "Merge.kt", l = {214, 214}, m = "invokeSuspend")
    static final class a<R, T> extends kotlin.t.j.a.k implements kotlin.u.c.q<f<? super R>, T, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5966b;
        private /* synthetic */ Object c;
        /* synthetic */ Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.p<T, kotlin.t.d<? super R>, Object> f5967e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlin.u.c.p<? super T, ? super kotlin.t.d<? super R>, ? extends Object> pVar, kotlin.t.d<? super a> dVar) {
            super(3, dVar);
            this.f5967e = pVar;
        }

        @Override // kotlin.u.c.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object e(f<? super R> fVar, T t2, kotlin.t.d<? super kotlin.q> dVar) {
            a aVar = new a(this.f5967e, dVar);
            aVar.c = fVar;
            aVar.d = t2;
            return aVar.invokeSuspend(kotlin.q.a);
        }

        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to kotlinx.coroutines.flow.p$a<R, T> for r5v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r6) {
            /*
                r5 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                int r1 = r5.f5966b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.m.b(r6)
                goto L45
            L12:
                java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r6.<init>(r0)
                throw r6
            L1a:
                java.lang.Object r1 = r5.c
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                kotlin.m.b(r6)
                goto L39
            L22:
                kotlin.m.b(r6)
                java.lang.Object r6 = r5.c
                r1 = r6
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                java.lang.Object r6 = r5.d
                kotlin.u.c.p<T, kotlin.t.d<? super R>, java.lang.Object> r4 = r5.f5967e
                r5.c = r1
                r5.f5966b = r3
                java.lang.Object r6 = r4.l(r6, r5)
                if (r6 != r0) goto L39
                return r0
            L39:
                r3 = 0
                r5.c = r3
                r5.f5966b = r2
                java.lang.Object r6 = r1.b(r6, r5)
                if (r6 != r0) goto L45
                return r0
            L45:
                kotlin.q r6 = kotlin.q.a
                return r6
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.p.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    static {
        kotlinx.coroutines.internal.f0.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);
    }

    public static final <T, R> e<R> a(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super R>, ? extends Object> pVar) {
        return g.A(eVar, new a(pVar, null));
    }

    public static final <T> e<T> b(Iterable<? extends e<? extends T>> iterable) {
        return new kotlinx.coroutines.flow.internal.i(iterable, null, 0, null, 14, null);
    }

    public static final <T> e<T> c(e<? extends T>... eVarArr) {
        return g.r(kotlin.collections.j.m(eVarArr));
    }

    public static final <T, R> e<R> d(e<? extends T> eVar, kotlin.u.c.q<? super f<? super R>, ? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar) {
        return new kotlinx.coroutines.flow.internal.h(qVar, eVar, null, 0, null, 28, null);
    }
}
