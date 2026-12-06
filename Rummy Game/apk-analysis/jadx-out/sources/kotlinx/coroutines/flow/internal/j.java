package kotlinx.coroutines.flow.internal;

import androidx.recyclerview.widget.RecyclerView;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.collections.b0;
import kotlinx.coroutines.e3;
import kotlinx.coroutines.o0;

/* JADX INFO: compiled from: Combine.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class j {

    /* JADX INFO: compiled from: Combine.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {57, 79, 82}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        Object f5933b;
        Object c;
        int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        int f5934e;
        int f;
        private /* synthetic */ Object g;
        final /* synthetic */ kotlinx.coroutines.flow.e<T>[] h;
        final /* synthetic */ kotlin.u.c.a<T[]> i;
        final /* synthetic */ kotlin.u.c.q<kotlinx.coroutines.flow.f<? super R>, T[], kotlin.t.d<? super kotlin.q>, Object> j;
        final /* synthetic */ kotlinx.coroutines.flow.f<R> k;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.j$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Combine.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1", f = "Combine.kt", l = {34}, m = "invokeSuspend")
        static final class C0338a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5935b;
            final /* synthetic */ kotlinx.coroutines.flow.e<T>[] c;
            final /* synthetic */ int d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ AtomicInteger f5936e;
            final /* synthetic */ kotlinx.coroutines.channels.e<b0<Object>> f;

            /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
            /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.j$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Combine.kt */
            static final class C0339a<T> implements kotlinx.coroutines.flow.f {
                final /* synthetic */ kotlinx.coroutines.channels.e<b0<Object>> a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ int f5937b;

                /* JADX INFO: renamed from: kotlinx.coroutines.flow.internal.j$a$a$a$a, reason: collision with other inner class name */
                /* JADX INFO: compiled from: Combine.kt */
                @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1$1", f = "Combine.kt", l = {35, 36}, m = "emit")
                static final class C0340a extends kotlin.t.j.a.d {
                    /* synthetic */ Object a;

                    /* JADX INFO: renamed from: b, reason: collision with root package name */
                    final /* synthetic */ C0339a<T> f5938b;
                    int c;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    /* JADX WARN: Multi-variable type inference failed */
                    C0340a(C0339a<? super T> c0339a, kotlin.t.d<? super C0340a> dVar) {
                        super(dVar);
                        this.f5938b = c0339a;
                    }

                    @Override // kotlin.t.j.a.a
                    public final Object invokeSuspend(Object obj) {
                        this.a = obj;
                        this.c |= RecyclerView.UNDEFINED_DURATION;
                        return this.f5938b.b(null, this);
                    }
                }

                C0339a(kotlinx.coroutines.channels.e<b0<Object>> eVar, int i) {
                    this.a = eVar;
                    this.f5937b = i;
                }

                /* JADX WARN: Code duplicated, block: B:7:0x0013  */
                @Override // kotlinx.coroutines.flow.f
                public final Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
                    C0340a c0340a;
                    if (dVar instanceof C0340a) {
                        c0340a = (C0340a) dVar;
                        int i = c0340a.c;
                        if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                            c0340a.c = i - RecyclerView.UNDEFINED_DURATION;
                        } else {
                            c0340a = new C0340a(this, dVar);
                        }
                    } else {
                        c0340a = new C0340a(this, dVar);
                    }
                    Object obj = c0340a.a;
                    Object objD = kotlin.coroutines.intrinsics.c.d();
                    int i2 = c0340a.c;
                    if (i2 != 0) {
                        if (i2 == 1) {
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
                    kotlinx.coroutines.channels.e<b0<Object>> eVar = this.a;
                    b0<Object> b0Var = new b0<>(this.f5937b, t2);
                    c0340a.c = 1;
                    if (eVar.u(b0Var, c0340a) == objD) {
                        return objD;
                    }
                    c0340a.c = 2;
                    if (e3.a(c0340a) == objD) {
                        return objD;
                    }
                    return kotlin.q.a;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0338a(kotlinx.coroutines.flow.e<? extends T>[] eVarArr, int i, AtomicInteger atomicInteger, kotlinx.coroutines.channels.e<b0<Object>> eVar, kotlin.t.d<? super C0338a> dVar) {
                super(2, dVar);
                this.c = eVarArr;
                this.d = i;
                this.f5936e = atomicInteger;
                this.f = eVar;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
                return ((C0338a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                return new C0338a(this.c, this.d, this.f5936e, this.f, dVar);
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f5935b;
                try {
                    if (i == 0) {
                        kotlin.m.b(obj);
                        kotlinx.coroutines.flow.e eVar = this.c[this.d];
                        C0339a c0339a = new C0339a(this.f, this.d);
                        this.f5935b = 1;
                        if (eVar.a(c0339a, this) == objD) {
                            return objD;
                        }
                    } else {
                        if (i != 1) {
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                        kotlin.m.b(obj);
                    }
                    if (this.f5936e.decrementAndGet() == 0) {
                        kotlinx.coroutines.channels.w.a.a(this.f, null, 1, null);
                    }
                    return kotlin.q.a;
                } catch (Throwable th) {
                    if (this.f5936e.decrementAndGet() == 0) {
                        kotlinx.coroutines.channels.w.a.a(this.f, null, 1, null);
                    }
                    throw th;
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.flow.e<? extends T>[] eVarArr, kotlin.u.c.a<T[]> aVar, kotlin.u.c.q<? super kotlinx.coroutines.flow.f<? super R>, ? super T[], ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar, kotlinx.coroutines.flow.f<? super R> fVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.h = eVarArr;
            this.i = aVar;
            this.j = qVar;
            this.k = fVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.h, this.i, this.j, this.k, dVar);
            aVar.g = obj;
            return aVar;
        }

        /* JADX WARN: Code duplicated, block: B:22:0x00dc A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:23:0x00dd  */
        /* JADX WARN: Code duplicated, block: B:26:0x00ea  */
        /* JADX WARN: Code duplicated, block: B:28:0x00ed A[LOOP:0: B:28:0x00ed->B:52:?, LOOP_START, PHI: r3 r10
  0x00ed: PHI (r3v2 int) = (r3v1 int), (r3v3 int) binds: [B:25:0x00e8, B:52:?] A[DONT_GENERATE, DONT_INLINE]
  0x00ed: PHI (r10v5 kotlin.collections.b0) = (r10v4 kotlin.collections.b0), (r10v18 kotlin.collections.b0) binds: [B:25:0x00e8, B:52:?] A[DONT_GENERATE, DONT_INLINE]] */
        /* JADX WARN: Code duplicated, block: B:30:0x00fd  */
        /* JADX WARN: Code duplicated, block: B:34:0x0104  */
        /* JADX WARN: Code duplicated, block: B:37:0x0115  */
        /* JADX WARN: Code duplicated, block: B:39:0x011f  */
        /* JADX WARN: Code duplicated, block: B:41:0x0135 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:42:0x0136  */
        /* JADX WARN: Code duplicated, block: B:47:0x016a  */
        /* JADX WARN: Code duplicated, block: B:50:0x0113 A[EDGE_INSN: B:50:0x0113->B:36:0x0113 BREAK  A[LOOP:0: B:28:0x00ed->B:52:?], SYNTHETIC] */
        /* JADX WARN: Type inference fix 'apply assigned field type' failed
        java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
        	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
        	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
        	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
        	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
         */
        /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:42:0x0136 -> B:20:0x00c8). Please report as a decompilation issue!!! */
        /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
            jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
            	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
            	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
            	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
            */
        @Override // kotlin.t.j.a.a
        public final java.lang.Object invokeSuspend(java.lang.Object r25) {
            /*
                Method dump skipped, instruction units count: 369
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.j.a.invokeSuspend(java.lang.Object):java.lang.Object");
        }
    }

    public static final <R, T> Object a(kotlinx.coroutines.flow.f<? super R> fVar, kotlinx.coroutines.flow.e<? extends T>[] eVarArr, kotlin.u.c.a<T[]> aVar, kotlin.u.c.q<? super kotlinx.coroutines.flow.f<? super R>, ? super T[], ? super kotlin.t.d<? super kotlin.q>, ? extends Object> qVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objA = m.a(new a(eVarArr, aVar, qVar, fVar, null), dVar);
        return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
    }
}
