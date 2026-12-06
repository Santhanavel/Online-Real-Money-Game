package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Distinct.kt */
/* JADX INFO: loaded from: classes3.dex */
final class d<T> implements e<T> {
    private final e<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.u.c.l<T, Object> f5901b;
    public final kotlin.u.c.p<Object, Object, Boolean> c;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
    /* JADX INFO: compiled from: Distinct.kt */
    static final class a<T> implements f {
        final /* synthetic */ d<T> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.d.x<Object> f5902b;
        final /* synthetic */ f<T> c;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.d$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Distinct.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.DistinctFlowImpl$collect$2", f = "Distinct.kt", l = {81}, m = "emit")
        static final class C0333a extends kotlin.t.j.a.d {
            /* synthetic */ Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ a<T> f5903b;
            int c;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            C0333a(a<? super T> aVar, kotlin.t.d<? super C0333a> dVar) {
                super(dVar);
                this.f5903b = aVar;
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.a = obj;
                this.c |= RecyclerView.UNDEFINED_DURATION;
                return this.f5903b.b(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        a(d<T> dVar, kotlin.u.d.x<Object> xVar, f<? super T> fVar) {
            this.a = dVar;
            this.f5902b = xVar;
            this.c = fVar;
        }

        /* JADX WARN: Code duplicated, block: B:7:0x0013  */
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
        @Override // kotlinx.coroutines.flow.f
        public final Object b(T t2, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
            C0333a c0333a;
            if (dVar instanceof C0333a) {
                c0333a = (C0333a) dVar;
                int i = c0333a.c;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    c0333a.c = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    c0333a = new C0333a(this, dVar);
                }
            } else {
                c0333a = new C0333a(this, dVar);
            }
            Object obj = c0333a.a;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = c0333a.c;
            if (i2 == 0) {
                kotlin.m.b(obj);
                T t3 = (T) this.a.f5901b.invoke(t2);
                Object obj2 = this.f5902b.a;
                if (obj2 != kotlinx.coroutines.flow.internal.r.a && this.a.c.l(obj2, t3).booleanValue()) {
                    return kotlin.q.a;
                }
                this.f5902b.a = t3;
                f<T> fVar = this.c;
                c0333a.c = 1;
                if (fVar.b(t2, c0333a) == objD) {
                    return objD;
                }
            } else {
                if (i2 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            return kotlin.q.a;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public d(e<? extends T> eVar, kotlin.u.c.l<? super T, ? extends Object> lVar, kotlin.u.c.p<Object, Object, Boolean> pVar) {
        this.a = eVar;
        this.f5901b = lVar;
        this.c = pVar;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
        kotlin.u.d.x xVar = new kotlin.u.d.x();
        xVar.a = (T) kotlinx.coroutines.flow.internal.r.a;
        Object objA = this.a.a(new a(this, xVar, fVar), dVar);
        return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
    }
}
