package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Transform.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class s {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<T> implements e<T> {
        final /* synthetic */ e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.p f5978b;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: renamed from: kotlinx.coroutines.flow.s$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Emitters.kt */
        public static final class C0345a<T> implements f {
            final /* synthetic */ f a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ kotlin.u.c.p f5979b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.s$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Emitters.kt */
            @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$onEach$$inlined$unsafeTransform$1$2", f = "Transform.kt", l = {223, 224}, m = "emit")
            public static final class C0346a extends kotlin.t.j.a.d {
                /* synthetic */ Object a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                int f5980b;
                Object d;

                /* JADX INFO: renamed from: e, reason: collision with root package name */
                Object f5981e;

                public C0346a(kotlin.t.d dVar) {
                    super(dVar);
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.f5980b |= RecyclerView.UNDEFINED_DURATION;
                    return C0345a.this.b(null, this);
                }
            }

            public C0345a(f fVar, kotlin.u.c.p pVar) {
                this.a = fVar;
                this.f5979b = pVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            /* JADX WARN: Multi-variable type inference failed */
            @Override // kotlinx.coroutines.flow.f
            public final Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
                C0346a c0346a;
                Object obj;
                f fVar;
                if (dVar instanceof C0346a) {
                    c0346a = (C0346a) dVar;
                    int i = c0346a.f5980b;
                    if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                        c0346a.f5980b = i - RecyclerView.UNDEFINED_DURATION;
                    } else {
                        c0346a = new C0346a(dVar);
                    }
                } else {
                    c0346a = new C0346a(dVar);
                }
                Object obj2 = c0346a.a;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i2 = c0346a.f5980b;
                if (i2 != 0) {
                    if (i2 == 1) {
                        f fVar2 = (f) c0346a.f5981e;
                        obj = c0346a.d;
                        kotlin.m.b(obj2);
                        fVar = fVar2;
                    } else {
                        if (i2 != 2) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.m.b(obj2);
                    }
                    return kotlin.q.a;
                }
                kotlin.m.b(obj2);
                f fVar3 = this.a;
                kotlin.u.c.p pVar = this.f5979b;
                c0346a.d = t2;
                c0346a.f5981e = fVar3;
                c0346a.f5980b = 1;
                kotlin.u.d.k.a(6);
                Object objL = pVar.l(t2, c0346a);
                kotlin.u.d.k.a(7);
                if (objL == objD) {
                    return objD;
                }
                obj = t2;
                fVar = fVar3;
                c0346a.d = null;
                c0346a.f5981e = null;
                c0346a.f5980b = 2;
                if (fVar.b(obj, c0346a) == objD) {
                    return objD;
                }
                return kotlin.q.a;
            }
        }

        public a(e eVar, kotlin.u.c.p pVar) {
            this.a = eVar;
            this.f5978b = pVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(f fVar, kotlin.t.d dVar) {
            Object objA = this.a.a(new C0345a(fVar, this.f5978b), dVar);
            return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
        }
    }

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class b<R> implements e<R> {
        final /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f5982b;
        final /* synthetic */ kotlin.u.c.q c;

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$$inlined$unsafeFlow$1", f = "Transform.kt", l = {114, 115}, m = "collect")
        public static final class a extends kotlin.t.j.a.d {
            /* synthetic */ Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5983b;
            Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f5984e;
            Object f;

            public a(kotlin.t.d dVar) {
                super(dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.f5983b |= RecyclerView.UNDEFINED_DURATION;
                return b.this.a(null, this);
            }
        }

        public b(Object obj, e eVar, kotlin.u.c.q qVar) {
            this.a = obj;
            this.f5982b = eVar;
            this.c = qVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference failed for: r2v1, types: [T, java.lang.Object] */
        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super R> fVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            a aVar;
            b<R> bVar;
            f fVar2;
            kotlin.u.d.x xVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i = aVar.f5983b;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    aVar.f5983b = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object obj = aVar.a;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = aVar.f5983b;
            if (i2 != 0) {
                if (i2 == 1) {
                    xVar = (kotlin.u.d.x) aVar.f;
                    f fVar3 = (f) aVar.f5984e;
                    bVar = (b) aVar.d;
                    kotlin.m.b(obj);
                    fVar2 = fVar3;
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return kotlin.q.a;
            }
            kotlin.m.b(obj);
            kotlin.u.d.x xVar2 = new kotlin.u.d.x();
            ?? r2 = this.a;
            xVar2.a = r2;
            aVar.d = this;
            aVar.f5984e = fVar;
            aVar.f = xVar2;
            aVar.f5983b = 1;
            if (fVar.b(r2, aVar) == objD) {
                return objD;
            }
            bVar = this;
            fVar2 = fVar;
            xVar = xVar2;
            e eVar = bVar.f5982b;
            c cVar = new c(xVar, bVar.c, fVar2);
            aVar.d = null;
            aVar.f5984e = null;
            aVar.f = null;
            aVar.f5983b = 2;
            if (eVar.a(cVar, aVar) == objD) {
                return objD;
            }
            return kotlin.q.a;
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
    /* JADX INFO: compiled from: Transform.kt */
    static final class c<T> implements f {
        final /* synthetic */ kotlin.u.d.x<R> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.q<R, T, kotlin.t.d<? super R>, Object> f5985b;
        final /* synthetic */ f<R> c;

        /* JADX INFO: compiled from: Transform.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__TransformKt$runningFold$1$1", f = "Transform.kt", l = {103, 104}, m = "emit")
        static final class a extends kotlin.t.j.a.d {
            Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f5986b;
            /* synthetic */ Object c;
            final /* synthetic */ c<T> d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f5987e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, kotlin.t.d<? super a> dVar) {
                super(dVar);
                this.d = cVar;
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.f5987e |= RecyclerView.UNDEFINED_DURATION;
                return this.d.b(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(kotlin.u.d.x<R> xVar, kotlin.u.c.q<? super R, ? super T, ? super kotlin.t.d<? super R>, ? extends Object> qVar, f<? super R> fVar) {
            this.a = xVar;
            this.f5985b = qVar;
            this.c = fVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        /* JADX WARN: Type inference incomplete: some casts might be missing */
        @Override // kotlinx.coroutines.flow.f
        public final Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            a aVar;
            c<T> cVar;
            kotlin.u.d.x xVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i = aVar.f5987e;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    aVar.f5987e = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    aVar = new a(this, dVar);
                }
            } else {
                aVar = new a(this, dVar);
            }
            Object obj = aVar.c;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = aVar.f5987e;
            if (i2 != 0) {
                if (i2 == 1) {
                    xVar = (kotlin.u.d.x) aVar.f5986b;
                    cVar = (c) aVar.a;
                    kotlin.m.b(obj);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                return kotlin.q.a;
            }
            kotlin.m.b(obj);
            kotlin.u.d.x xVar2 = this.a;
            kotlin.u.c.q<R, T, kotlin.t.d<? super R>, Object> qVar = this.f5985b;
            T t3 = xVar2.a;
            aVar.a = this;
            aVar.f5986b = xVar2;
            aVar.f5987e = 1;
            Object objE = qVar.e((R) t3, t2, aVar);
            if (objE == objD) {
                return objD;
            }
            cVar = this;
            obj = (T) objE;
            xVar = xVar2;
            xVar.a = (T) obj;
            f<R> fVar = cVar.c;
            T t4 = cVar.a.a;
            aVar.a = null;
            aVar.f5986b = null;
            aVar.f5987e = 2;
            if (fVar.b((R) t4, aVar) == objD) {
                return objD;
            }
            return kotlin.q.a;
        }
    }

    public static final <T> e<T> a(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return new a(eVar, pVar);
    }

    public static final <T, R> e<R> b(e<? extends T> eVar, R r, kotlin.u.c.q<? super R, ? super T, ? super kotlin.t.d<? super R>, ? extends Object> qVar) {
        return new b(r, eVar, qVar);
    }
}
