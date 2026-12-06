package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.CancellationException;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Errors.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class n {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<T> implements e<T> {
        final /* synthetic */ e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.q f5956b;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.n$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SafeCollector.common.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catch$$inlined$unsafeFlow$1", f = "Errors.kt", l = {113, 114}, m = "collect")
        public static final class C0341a extends kotlin.t.j.a.d {
            /* synthetic */ Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5957b;
            Object d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            Object f5958e;

            public C0341a(kotlin.t.d dVar) {
                super(dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.f5957b |= RecyclerView.UNDEFINED_DURATION;
                return a.this.a(null, this);
            }
        }

        public a(e eVar, kotlin.u.c.q qVar) {
            this.a = eVar;
            this.f5956b = qVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            C0341a c0341a;
            a<T> aVar;
            if (dVar instanceof C0341a) {
                c0341a = (C0341a) dVar;
                int i = c0341a.f5957b;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    c0341a.f5957b = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    c0341a = new C0341a(dVar);
                }
            } else {
                c0341a = new C0341a(dVar);
            }
            Object objE = c0341a.a;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = c0341a.f5957b;
            if (i2 != 0) {
                if (i2 == 1) {
                    fVar = (f) c0341a.f5958e;
                    aVar = (a) c0341a.d;
                    kotlin.m.b(objE);
                } else {
                    if (i2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(objE);
                }
                return kotlin.q.a;
            }
            kotlin.m.b(objE);
            e eVar = this.a;
            c0341a.d = this;
            c0341a.f5958e = fVar;
            c0341a.f5957b = 1;
            objE = g.e(eVar, fVar, c0341a);
            if (objE == objD) {
                return objD;
            }
            aVar = this;
            Throwable th = (Throwable) objE;
            if (th != null) {
                kotlin.u.c.q qVar = aVar.f5956b;
                c0341a.d = null;
                c0341a.f5958e = null;
                c0341a.f5957b = 2;
                kotlin.u.d.k.a(6);
                Object objE2 = qVar.e(fVar, th, c0341a);
                kotlin.u.d.k.a(7);
                if (objE2 == objD) {
                    return objD;
                }
            }
            return kotlin.q.a;
        }
    }

    /* JADX INFO: compiled from: Errors.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt", f = "Errors.kt", l = {156}, m = "catchImpl")
    static final class b<T> extends kotlin.t.j.a.d {
        Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        /* synthetic */ Object f5959b;
        int c;

        b(kotlin.t.d<? super b> dVar) {
            super(dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.f5959b = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return g.e(null, null, this);
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
    /* JADX INFO: compiled from: Errors.kt */
    static final class c<T> implements f {
        final /* synthetic */ f<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.d.x<Throwable> f5960b;

        /* JADX INFO: compiled from: Errors.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ErrorsKt$catchImpl$2", f = "Errors.kt", l = {158}, m = "emit")
        static final class a extends kotlin.t.j.a.d {
            Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            /* synthetic */ Object f5961b;
            final /* synthetic */ c<T> c;
            int d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(c<? super T> cVar, kotlin.t.d<? super a> dVar) {
                super(dVar);
                this.c = cVar;
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.f5961b = obj;
                this.d |= RecyclerView.UNDEFINED_DURATION;
                return this.c.b(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        c(f<? super T> fVar, kotlin.u.d.x<Throwable> xVar) {
            this.a = fVar;
            this.f5960b = xVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        @Override // kotlinx.coroutines.flow.f
        public final Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            a aVar;
            c<T> cVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i = aVar.d;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    aVar.d = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    aVar = new a(this, dVar);
                }
            } else {
                aVar = new a(this, dVar);
            }
            Object obj = aVar.f5961b;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = aVar.d;
            if (i2 != 0) {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                cVar = (c) aVar.a;
                try {
                    kotlin.m.b(obj);
                    return kotlin.q.a;
                } catch (Throwable 
                /*  JADX ERROR: Method code generation error
                    java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.getCodeVar()" because "ssaVar" is null
                    	at jadx.core.codegen.RegionGen.makeCatchBlock(RegionGen.java:372)
                    	at jadx.core.codegen.RegionGen.makeTryCatch(RegionGen.java:335)
                    	at jadx.core.dex.regions.TryCatchRegion.generate(TryCatchRegion.java:85)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.RegionGen.makeRegionIndent(RegionGen.java:83)
                    	at jadx.core.codegen.RegionGen.makeIf(RegionGen.java:126)
                    	at jadx.core.dex.regions.conditions.IfRegion.generate(IfRegion.java:90)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.dex.regions.Region.generate(Region.java:35)
                    	at jadx.core.codegen.RegionGen.makeRegion(RegionGen.java:66)
                    	at jadx.core.codegen.MethodGen.addRegionInsns(MethodGen.java:291)
                    	at jadx.core.codegen.MethodGen.addInstructions(MethodGen.java:270)
                    	at jadx.core.codegen.ClassGen.addMethodCode(ClassGen.java:420)
                    	at jadx.core.codegen.ClassGen.addMethod(ClassGen.java:345)
                    	at jadx.core.codegen.ClassGen.lambda$addInnerClsAndMethods$3(ClassGen.java:299)
                    	at java.base/java.util.stream.ForEachOps$ForEachOp$OfRef.accept(ForEachOps.java:183)
                    	at java.base/java.util.ArrayList.forEach(ArrayList.java:1511)
                    	at java.base/java.util.stream.SortedOps$RefSortingSink.end(SortedOps.java:395)
                    	at java.base/java.util.stream.Sink$ChainedReference.end(Sink.java:258)
                    */
                /*
                    this = this;
                    boolean r0 = r6 instanceof kotlinx.coroutines.flow.n.c.a
                    if (r0 == 0) goto L13
                    r0 = r6
                    kotlinx.coroutines.flow.n$c$a r0 = (kotlinx.coroutines.flow.n.c.a) r0
                    int r1 = r0.d
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.d = r1
                    goto L18
                L13:
                    kotlinx.coroutines.flow.n$c$a r0 = new kotlinx.coroutines.flow.n$c$a
                    r0.<init>(r4, r6)
                L18:
                    java.lang.Object r6 = r0.f5961b
                    java.lang.Object r1 = kotlin.coroutines.intrinsics.a.d()
                    int r2 = r0.d
                    r3 = 1
                    if (r2 == 0) goto L37
                    if (r2 != r3) goto L2f
                    java.lang.Object r5 = r0.a
                    kotlinx.coroutines.flow.n$c r5 = (kotlinx.coroutines.flow.n.c) r5
                    kotlin.m.b(r6)     // Catch: java.lang.Throwable -> L2d
                    goto L47
                L2d:
                    r6 = move-exception
                    goto L4c
                L2f:
                    java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                    java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                    r5.<init>(r6)
                    throw r5
                L37:
                    kotlin.m.b(r6)
                    kotlinx.coroutines.flow.f<T> r6 = r4.a     // Catch: java.lang.Throwable -> L4a
                    r0.a = r4     // Catch: java.lang.Throwable -> L4a
                    r0.d = r3     // Catch: java.lang.Throwable -> L4a
                    java.lang.Object r5 = r6.b(r5, r0)     // Catch: java.lang.Throwable -> L4a
                    if (r5 != r1) goto L47
                    return r1
                L47:
                    kotlin.q r5 = kotlin.q.a
                    return r5
                L4a:
                    r6 = move-exception
                    r5 = r4
                L4c:
                    kotlin.u.d.x<java.lang.Throwable> r5 = r5.f5960b
                    r5.a = r6
                    throw r6
                */
                throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.n.c.b(java.lang.Object, kotlin.t.d):java.lang.Object");
            }
        }

        public static final <T> e<T> a(e<? extends T> eVar, kotlin.u.c.q<? super f<? super T>, ? super Throwable, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar) {
            return new a(eVar, qVar);
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
        public static final <T> Object b(e<? extends T> eVar, f<? super T> fVar, kotlin.t.d<? super Throwable> dVar) throws Throwable {
            b bVar;
            kotlin.u.d.x xVar;
            if (dVar instanceof b) {
                bVar = (b) dVar;
                int i = bVar.c;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    bVar.c = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    bVar = new b(dVar);
                }
            } else {
                bVar = new b(dVar);
            }
            Object obj = bVar.f5959b;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = bVar.c;
            if (i2 == 0) {
                kotlin.m.b(obj);
                kotlin.u.d.x xVar2 = new kotlin.u.d.x();
                try {
                    f<? super Object> cVar = new c<>(fVar, xVar2);
                    bVar.a = xVar2;
                    bVar.c = 1;
                    if (eVar.a(cVar, bVar) == objD) {
                        return objD;
                    }
                    return null;
                } catch (Throwable th) {
                    th = th;
                    xVar = xVar2;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                xVar = (kotlin.u.d.x) bVar.a;
                try {
                    kotlin.m.b(obj);
                    return null;
                } catch (Throwable th2) {
                    th = th2;
                }
            }
            Throwable th3 = (Throwable) xVar.a;
            if (d(th, th3) || c(th, bVar.getContext())) {
                throw th;
            }
            if (th3 == null) {
                return th;
            }
            if (th instanceof CancellationException) {
                kotlin.b.a(th3, th);
                throw th3;
            }
            kotlin.b.a(th, th3);
            throw th;
        }

        private static final boolean c(Throwable th, kotlin.t.g gVar) {
            z1 z1Var = (z1) gVar.get(z1.Q);
            if (z1Var == null || !z1Var.isCancelled()) {
                return false;
            }
            return d(th, z1Var.p());
        }

        private static final boolean d(Throwable th, Throwable th2) {
            if (th2 != null) {
                if (r0.d()) {
                    th2 = kotlinx.coroutines.internal.d0.l(th2);
                }
                if (r0.d()) {
                    th = kotlinx.coroutines.internal.d0.l(th);
                }
                if (kotlin.u.d.l.a(th2, th)) {
                    return true;
                }
            }
            return false;
        }
    }
