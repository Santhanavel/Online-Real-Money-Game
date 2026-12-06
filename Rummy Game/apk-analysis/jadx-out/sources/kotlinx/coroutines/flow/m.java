package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Emitters.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class m {

    /* JADX INFO: compiled from: Emitters.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt", f = "Emitters.kt", l = {216}, m = "invokeSafely$FlowKt__EmittersKt")
    static final class a<T> extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f5949b;
        int c;

        a(kotlin.t.d<? super a> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f5949b = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return m.c(null, null, null, this);
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class b<T> implements e<T> {
        final /* synthetic */ e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.q f5950b;

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onCompletion$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {114, 121, 128}, m = "collect")
        public static final class a extends kotlin.t.j.a.d {
            /* synthetic */ Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5951b;
            Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f5952e;

            public a(kotlin.t.d dVar) {
                super(dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.f5951b |= RecyclerView.UNDEFINED_DURATION;
                return b.this.a(null, this);
            }
        }

        public b(e eVar, kotlin.u.c.q qVar) {
            this.a = eVar;
            this.f5950b = qVar;
        }

        /* JADX WARN: Code duplicated, block: B:34:0x0086 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:35:0x0087  */
        /* JADX WARN: Code duplicated, block: B:46:0x00ab A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:56:? A[RETURN, SYNTHETIC] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            a aVar;
            b<T> bVar;
            j0 j0Var;
            kotlin.u.c.q qVar;
            kotlinx.coroutines.flow.internal.s sVar;
            Throwable th;
            kotlinx.coroutines.flow.internal.s sVar2;
            Object objE;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i = aVar.f5951b;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    aVar.f5951b = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object obj = aVar.a;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = aVar.f5951b;
            if (i2 == 0) {
                kotlin.m.b(obj);
                try {
                    e eVar = this.a;
                    aVar.d = this;
                    aVar.f5952e = fVar;
                    aVar.f5951b = 1;
                    if (eVar.a(fVar, aVar) == objD) {
                        return objD;
                    }
                    bVar = this;
                    sVar = new kotlinx.coroutines.flow.internal.s(fVar, aVar.getContext());
                    kotlin.u.c.q qVar2 = bVar.f5950b;
                    aVar.d = sVar;
                    aVar.f5952e = null;
                    aVar.f5951b = 3;
                    kotlin.u.d.k.a(6);
                    objE = qVar2.e(sVar, null, aVar);
                    kotlin.u.d.k.a(7);
                    if (objE == objD) {
                        return objD;
                    }
                    sVar2 = sVar;
                    sVar2.releaseIntercepted();
                    return kotlin.q.a;
                } catch (Throwable th2) {
                    th = th2;
                    bVar = this;
                    j0Var = new j0(th);
                    qVar = bVar.f5950b;
                    aVar.d = th;
                    aVar.f5952e = null;
                    aVar.f5951b = 2;
                    if (m.c(j0Var, qVar, th, aVar) == objD) {
                        return objD;
                    }
                    throw th;
                }
            }
            if (i2 != 1) {
                if (i2 == 2) {
                    Throwable th3 = (Throwable) aVar.d;
                    kotlin.m.b(obj);
                    throw th3;
                }
                if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                sVar2 = (kotlinx.coroutines.flow.internal.s) aVar.d;
                try {
                    kotlin.m.b(obj);
                    sVar2.releaseIntercepted();
                    return kotlin.q.a;
                } catch (Throwable th4) {
                    th = th4;
                    sVar2.releaseIntercepted();
                    throw th;
                }
            }
            fVar = (f) aVar.f5952e;
            bVar = (b) aVar.d;
            try {
                kotlin.m.b(obj);
                sVar = new kotlinx.coroutines.flow.internal.s(fVar, aVar.getContext());
                try {
                    kotlin.u.c.q qVar3 = bVar.f5950b;
                    aVar.d = sVar;
                    aVar.f5952e = null;
                    aVar.f5951b = 3;
                    kotlin.u.d.k.a(6);
                    objE = qVar3.e(sVar, null, aVar);
                    kotlin.u.d.k.a(7);
                    if (objE == objD) {
                        return objD;
                    }
                    sVar2 = sVar;
                    sVar2.releaseIntercepted();
                    return kotlin.q.a;
                } catch (Throwable th5) {
                    th = th5;
                    sVar2 = sVar;
                    sVar2.releaseIntercepted();
                    throw th;
                }
            } catch (Throwable th6) {
                th = th6;
                j0Var = new j0(th);
                qVar = bVar.f5950b;
                aVar.d = th;
                aVar.f5952e = null;
                aVar.f5951b = 2;
                if (m.c(j0Var, qVar, th, aVar) == objD) {
                    return objD;
                }
                throw th;
            }
        }
    }

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class c<T> implements e<T> {
        final /* synthetic */ kotlin.u.c.p a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ e f5953b;

        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__EmittersKt$onStart$$inlined$unsafeFlow$1", f = "Emitters.kt", l = {116, 120}, m = "collect")
        public static final class a extends kotlin.t.j.a.d {
            /* synthetic */ Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5954b;
            Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f5955e;
            Object f;

            public a(kotlin.t.d dVar) {
                super(dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.f5954b |= RecyclerView.UNDEFINED_DURATION;
                return c.this.a(null, this);
            }
        }

        public c(kotlin.u.c.p pVar, e eVar) {
            this.a = pVar;
            this.f5953b = eVar;
        }

        /* JADX WARN: Code duplicated, block: B:27:0x0082 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            a aVar;
            Throwable th;
            kotlinx.coroutines.flow.internal.s sVar;
            c<T> cVar;
            f<? super T> fVar2;
            e eVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i = aVar.f5954b;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    aVar.f5954b = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    aVar = new a(dVar);
                }
            } else {
                aVar = new a(dVar);
            }
            Object obj = aVar.a;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = aVar.f5954b;
            if (i2 == 0) {
                kotlin.m.b(obj);
                kotlinx.coroutines.flow.internal.s sVar2 = new kotlinx.coroutines.flow.internal.s(fVar, aVar.getContext());
                try {
                    kotlin.u.c.p pVar = this.a;
                    aVar.d = this;
                    aVar.f5955e = fVar;
                    aVar.f = sVar2;
                    aVar.f5954b = 1;
                    kotlin.u.d.k.a(6);
                    Object objL = pVar.l(sVar2, aVar);
                    kotlin.u.d.k.a(7);
                    if (objL == objD) {
                        return objD;
                    }
                    cVar = this;
                    fVar2 = fVar;
                    sVar = sVar2;
                    sVar.releaseIntercepted();
                    eVar = cVar.f5953b;
                    aVar.d = null;
                    aVar.f5955e = null;
                    aVar.f = null;
                    aVar.f5954b = 2;
                    if (eVar.a(fVar2, aVar) == objD) {
                        return objD;
                    }
                } catch (Throwable th2) {
                    th = th2;
                    sVar = sVar2;
                    sVar.releaseIntercepted();
                    throw th;
                }
            } else if (i2 == 1) {
                sVar = (kotlinx.coroutines.flow.internal.s) aVar.f;
                fVar2 = (f) aVar.f5955e;
                cVar = (c) aVar.d;
                try {
                    kotlin.m.b(obj);
                    sVar.releaseIntercepted();
                    eVar = cVar.f5953b;
                    aVar.d = null;
                    aVar.f5955e = null;
                    aVar.f = null;
                    aVar.f5954b = 2;
                    if (eVar.a(fVar2, aVar) == objD) {
                        return objD;
                    }
                } catch (Throwable th3) {
                    th = th3;
                    sVar.releaseIntercepted();
                    throw th;
                }
            } else {
                if (i2 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    public static final void b(f<?> fVar) throws Throwable {
        if (fVar instanceof j0) {
            throw ((j0) fVar).a;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final <T> Object c(f<? super T> fVar, kotlin.u.c.q<? super f<? super T>, ? super Throwable, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar, Throwable th, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i = aVar.c;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.c = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(dVar);
            }
        } else {
            aVar = new a(dVar);
        }
        Object obj = aVar.f5949b;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar.c;
        try {
            if (i2 == 0) {
                kotlin.m.b(obj);
                aVar.a = th;
                aVar.c = 1;
                if (qVar.e(fVar, th, aVar) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                th = (Throwable) aVar.a;
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        } catch (Throwable th2) {
            if (th != null && th != th2) {
                kotlin.b.a(th2, th);
            }
            throw th2;
        }
    }

    public static final <T> e<T> d(e<? extends T> eVar, kotlin.u.c.q<? super f<? super T>, ? super Throwable, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar) {
        return new b(eVar, qVar);
    }

    public static final <T> e<T> e(e<? extends T> eVar, kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return new c(pVar, eVar);
    }
}
