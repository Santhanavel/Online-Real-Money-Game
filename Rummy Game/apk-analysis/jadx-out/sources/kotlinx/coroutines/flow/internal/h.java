package kotlinx.coroutines.flow.internal;

import androidx.recyclerview.widget.RecyclerView;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Merge.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h<T, R> extends f<T, R> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final kotlin.u.c.q<kotlinx.coroutines.flow.f<? super R>, T, kotlin.t.d<? super kotlin.q>, Object> f5924e;

    /* JADX INFO: compiled from: Merge.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3", f = "Merge.kt", l = {27}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5925b;
        private /* synthetic */ Object c;
        final /* synthetic */ h<T, R> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ kotlinx.coroutines.flow.f<R> f5926e;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.h$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Merge.kt */
        static final class C0336a<T> implements kotlinx.coroutines.flow.f {
            final /* synthetic */ kotlin.u.d.x<z1> a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ o0 f5927b;
            final /* synthetic */ h<T, R> c;
            final /* synthetic */ kotlinx.coroutines.flow.f<R> d;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.h$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Merge.kt */
            @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1$2", f = "Merge.kt", l = {34}, m = "invokeSuspend")
            static final class C0337a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f5928b;
                final /* synthetic */ h<T, R> c;
                final /* synthetic */ kotlinx.coroutines.flow.f<R> d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ T f5929e;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0337a(h<T, R> hVar, kotlinx.coroutines.flow.f<? super R> fVar, T t2, kotlin.t.d<? super C0337a> dVar) {
                    super(2, dVar);
                    this.c = hVar;
                    this.d = fVar;
                    this.f5929e = t2;
                }

                @Override // kotlin.u.c.p
                /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
                public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                    return ((C0337a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
                }

                @Override // kotlin.t.j.a.a
                public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                    return new C0337a(this.c, this.d, this.f5929e, dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) throws Throwable {
                    Object objD = kotlin.coroutines.intrinsics.c.d();
                    int i = this.f5928b;
                    if (i == 0) {
                        kotlin.m.b(obj);
                        kotlin.u.c.q qVar = ((h) this.c).f5924e;
                        kotlinx.coroutines.flow.f<R> fVar = this.d;
                        T t2 = this.f5929e;
                        this.f5928b = 1;
                        if (qVar.e(fVar, t2, this) == objD) {
                            return objD;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.m.b(obj);
                    }
                    return kotlin.q.a;
                }
            }

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.h$a$a$b */
            /* JADX INFO: compiled from: Merge.kt */
            @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest$flowCollect$3$1", f = "Merge.kt", l = {30}, m = "emit")
            static final class b extends kotlin.t.j.a.d {
                Object a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                Object f5930b;
                Object c;
                /* synthetic */ Object d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                final /* synthetic */ C0336a<T> f5931e;
                int f;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                b(C0336a<? super T> c0336a, kotlin.t.d<? super b> dVar) {
                    super(dVar);
                    this.f5931e = c0336a;
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) {
                    this.d = obj;
                    this.f |= RecyclerView.UNDEFINED_DURATION;
                    return this.f5931e.b(null, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0336a(kotlin.u.d.x<z1> xVar, o0 o0Var, h<T, R> hVar, kotlinx.coroutines.flow.f<? super R> fVar) {
                this.a = xVar;
                this.f5927b = o0Var;
                this.c = hVar;
                this.d = fVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            @Override // kotlinx.coroutines.flow.f
            public final Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
                b bVar;
                C0336a<T> c0336a;
                if (dVar instanceof b) {
                    bVar = (b) dVar;
                    int i = bVar.f;
                    if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                        bVar.f = i - RecyclerView.UNDEFINED_DURATION;
                    } else {
                        bVar = new b(this, dVar);
                    }
                } else {
                    bVar = new b(this, dVar);
                }
                Object obj = bVar.d;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i2 = bVar.f;
                if (i2 == 0) {
                    kotlin.m.b(obj);
                    z1 z1Var = this.a.a;
                    if (z1Var != null) {
                        z1Var.b(new ChildCancelledException());
                        bVar.a = this;
                        bVar.f5930b = t2;
                        bVar.c = z1Var;
                        bVar.f = 1;
                        if (z1Var.l(bVar) == objD) {
                            return objD;
                        }
                    }
                    c0336a = this;
                } else {
                    if (i2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    t2 = (T) bVar.f5930b;
                    c0336a = (C0336a) bVar.a;
                    kotlin.m.b(obj);
                }
                c0336a.a.a = (T) kotlinx.coroutines.j.d(c0336a.f5927b, null, CoroutineStart.UNDISPATCHED, new C0337a(c0336a.c, c0336a.d, t2, null), 1, null);
                return kotlin.q.a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(h<T, R> hVar, kotlinx.coroutines.flow.f<? super R> fVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = hVar;
            this.f5926e = fVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.d, this.f5926e, dVar);
            aVar.c = obj;
            return aVar;
        }

        /* JADX WARN: Type inference incomplete: some casts might be missing */
        /*  JADX ERROR: JadxRuntimeException in pass: ModVisitor
            jadx.core.utils.exceptions.JadxRuntimeException: Can't change immutable type kotlin.t.d to kotlinx.coroutines.flow.internal.h$a for r7v1 'this'  kotlin.t.d
            	at jadx.core.dex.instructions.args.SSAVar.setType(SSAVar.java:114)
            	at jadx.core.dex.instructions.args.RegisterArg.setType(RegisterArg.java:52)
            	at jadx.core.dex.visitors.ModVisitor.removeCheckCast(ModVisitor.java:417)
            	at jadx.core.dex.visitors.ModVisitor.replaceStep(ModVisitor.java:152)
            	at jadx.core.dex.visitors.ModVisitor.visit(ModVisitor.java:96)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r8) {
            /*
                r7 = this;
                java.lang.Object r0 = kotlin.coroutines.intrinsics.a.d()
                int r1 = r7.f5925b
                r2 = 1
                if (r1 == 0) goto L17
                if (r1 != r2) goto Lf
                kotlin.m.b(r8)
                goto L37
            Lf:
                java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
                java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                r8.<init>(r0)
                throw r8
            L17:
                kotlin.m.b(r8)
                java.lang.Object r8 = r7.c
                kotlinx.coroutines.o0 r8 = (kotlinx.coroutines.o0) r8
                kotlin.u.d.x r1 = new kotlin.u.d.x
                r1.<init>()
                kotlinx.coroutines.flow.internal.h<T, R> r3 = r7.d
                kotlinx.coroutines.flow.e<S> r4 = r3.d
                kotlinx.coroutines.flow.internal.h$a$a r5 = new kotlinx.coroutines.flow.internal.h$a$a
                kotlinx.coroutines.flow.f<R> r6 = r7.f5926e
                r5.<init>(r1, r8, r3, r6)
                r7.f5925b = r2
                java.lang.Object r8 = r4.a(r5, r7)
                if (r8 != r0) goto L37
                return r0
            L37:
                kotlin.q r8 = kotlin.q.a
                return r8
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.h.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public /* synthetic */ h(kotlin.u.c.q qVar, kotlinx.coroutines.flow.e eVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow, int i2, kotlin.u.d.g gVar2) {
        this(qVar, eVar, (i2 & 4) != 0 ? kotlin.t.h.a : gVar, (i2 & 8) != 0 ? -2 : i, (i2 & 16) != 0 ? BufferOverflow.SUSPEND : bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.d
    protected d<R> k(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        return new h(this.f5924e, this.d, gVar, i, bufferOverflow);
    }

    @Override // kotlinx.coroutines.flow.internal.f
    protected Object s(kotlinx.coroutines.flow.f<? super R> fVar, kotlin.t.d<? super kotlin.q> dVar) {
        if (r0.a() && !(fVar instanceof v)) {
            throw new AssertionError();
        }
        Object objD = p0.d(new a(this, fVar, null), dVar);
        return objD == kotlin.coroutines.intrinsics.c.d() ? objD : kotlin.q.a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public h(kotlin.u.c.q<? super kotlinx.coroutines.flow.f<? super R>, ? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar, kotlinx.coroutines.flow.e<? extends T> eVar, kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        super(eVar, gVar, i, bufferOverflow);
        this.f5924e = qVar;
    }
}
