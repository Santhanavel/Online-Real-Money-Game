package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: Zip.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class t {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<R> implements e<R> {
        final /* synthetic */ e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f5988b;
        final /* synthetic */ kotlin.u.c.q c;

        public a(e eVar, e eVar2, kotlin.u.c.q qVar) {
            this.a = eVar;
            this.f5988b = eVar2;
            this.c = qVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super R> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            Object objA = kotlinx.coroutines.flow.internal.j.a(fVar, new e[]{this.a, this.f5988b}, t.c(), new b(this.c, null), dVar);
            return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: Zip.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ZipKt$combine$1$1", f = "Zip.kt", l = {33, 33}, m = "invokeSuspend")
    static final class b<R> extends kotlin.t.j.a.k implements kotlin.u.c.q<f<? super R>, Object[], kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5989b;
        private /* synthetic */ Object c;
        /* synthetic */ Object d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.q<T1, T2, kotlin.t.d<? super R>, Object> f5990e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.u.c.q<? super T1, ? super T2, ? super kotlin.t.d<? super R>, ? extends Object> qVar, kotlin.t.d<? super b> dVar) {
            super(3, dVar);
            this.f5990e = qVar;
        }

        @Override // kotlin.u.c.q
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object e(f<? super R> fVar, Object[] objArr, kotlin.t.d<? super kotlin.q> dVar) {
            b bVar = new b(this.f5990e, dVar);
            bVar.c = fVar;
            bVar.d = objArr;
            return bVar.invokeSuspend(kotlin.q.a);
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type java.lang.Object to kotlinx.coroutines.flow.t$b<R> for r6v1 'this'  java.lang.Object
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r7) {
            /*
                r6 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                int r1 = r6.f5989b
                r2 = 2
                r3 = 1
                if (r1 == 0) goto L22
                if (r1 == r3) goto L1a
                if (r1 != r2) goto L12
                kotlin.m.b(r7)
                goto L4c
            L12:
                java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r7.<init>(r0)
                throw r7
            L1a:
                java.lang.Object r1 = r6.c
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                kotlin.m.b(r7)
                goto L40
            L22:
                kotlin.m.b(r7)
                java.lang.Object r7 = r6.c
                r1 = r7
                kotlinx.coroutines.flow.f r1 = (kotlinx.coroutines.flow.f) r1
                java.lang.Object r7 = r6.d
                java.lang.Object[] r7 = (java.lang.Object[]) r7
                kotlin.u.c.q<T1, T2, kotlin.t.d<? super R>, java.lang.Object> r4 = r6.f5990e
                r5 = 0
                r5 = r7[r5]
                r7 = r7[r3]
                r6.c = r1
                r6.f5989b = r3
                java.lang.Object r7 = r4.e(r5, r7, r6)
                if (r7 != r0) goto L40
                return r0
            L40:
                r3 = 0
                r6.c = r3
                r6.f5989b = r2
                java.lang.Object r7 = r1.b(r7, r6)
                if (r7 != r0) goto L4c
                return r0
            L4c:
                kotlin.q r7 = kotlin.q.a
                return r7
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.t.b.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    /* JADX INFO: compiled from: Zip.kt */
    static final class c extends kotlin.u.d.m implements kotlin.u.c.a {
        public static final c a = new c();

        c() {
            super(0);
        }

        @Override // kotlin.u.c.a
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Void c() {
            return null;
        }
    }

    public static final <T1, T2, R> e<R> b(e<? extends T1> eVar, e<? extends T2> eVar2, kotlin.u.c.q<? super T1, ? super T2, ? super kotlin.t.d<? super R>, ? extends Object> qVar) {
        return new a(eVar, eVar2, qVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T> kotlin.u.c.a<T[]> c() {
        return c.a;
    }
}
