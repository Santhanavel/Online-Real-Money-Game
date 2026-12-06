package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;

/* JADX INFO: compiled from: Limit.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class o {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<T> implements e<T> {
        final /* synthetic */ e a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ kotlin.u.c.p f5962b;

        public a(e eVar, kotlin.u.c.p pVar) {
            this.a = eVar;
            this.f5962b = pVar;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            Object objA = this.a.a(new b(new kotlin.u.d.u(), fVar, this.f5962b), dVar);
            return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
        }
    }

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
    /* JADX INFO: compiled from: Limit.kt */
    static final class b<T> implements f {
        final /* synthetic */ kotlin.u.d.u a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ f<T> f5963b;
        final /* synthetic */ kotlin.u.c.p<T, kotlin.t.d<? super Boolean>, Object> c;

        /* JADX INFO: compiled from: Limit.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__LimitKt$dropWhile$1$1", f = "Limit.kt", l = {37, 38, 40}, m = "emit")
        static final class a extends kotlin.t.j.a.d {
            Object a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            Object f5964b;
            /* synthetic */ Object c;
            final /* synthetic */ b<T> d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            int f5965e;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            a(b<? super T> bVar, kotlin.t.d<? super a> dVar) {
                super(dVar);
                this.d = bVar;
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) {
                this.c = obj;
                this.f5965e |= RecyclerView.UNDEFINED_DURATION;
                return this.d.b(null, this);
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        b(kotlin.u.d.u uVar, f<? super T> fVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super Boolean>, ? extends Object> pVar) {
            this.a = uVar;
            this.f5963b = fVar;
            this.c = pVar;
        }

        /* JADX WARN: Code duplicated, block: B:31:0x0074  */
        /* JADX WARN: Code duplicated, block: B:33:0x0087 A[RETURN] */
        /* JADX WARN: Code duplicated, block: B:36:0x008b  */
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
            a aVar;
            b<T> bVar;
            f<T> fVar;
            if (dVar instanceof a) {
                aVar = (a) dVar;
                int i = aVar.f5965e;
                if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                    aVar.f5965e = i - RecyclerView.UNDEFINED_DURATION;
                } else {
                    aVar = new a(this, dVar);
                }
            } else {
                aVar = new a(this, dVar);
            }
            Object objL = aVar.c;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i2 = aVar.f5965e;
            if (i2 == 0) {
                kotlin.m.b(objL);
                if (this.a.a) {
                    f<T> fVar2 = this.f5963b;
                    aVar.f5965e = 1;
                    if (fVar2.b(t2, aVar) == objD) {
                        return objD;
                    }
                    return kotlin.q.a;
                }
                kotlin.u.c.p<T, kotlin.t.d<? super Boolean>, Object> pVar = this.c;
                aVar.a = this;
                aVar.f5964b = t2;
                aVar.f5965e = 2;
                objL = pVar.l(t2, aVar);
                if (objL == objD) {
                    return objD;
                }
                bVar = this;
                if (!((Boolean) objL).booleanValue()) {
                    return kotlin.q.a;
                }
                bVar.a.a = true;
                fVar = bVar.f5963b;
                aVar.a = null;
                aVar.f5964b = null;
                aVar.f5965e = 3;
                if (fVar.b(t2, aVar) == objD) {
                    return objD;
                }
            } else {
                if (i2 == 1) {
                    kotlin.m.b(objL);
                    return kotlin.q.a;
                }
                if (i2 == 2) {
                    t2 = (T) aVar.f5964b;
                    bVar = (b) aVar.a;
                    kotlin.m.b(objL);
                    if (!((Boolean) objL).booleanValue()) {
                        return kotlin.q.a;
                    }
                    bVar.a.a = true;
                    fVar = bVar.f5963b;
                    aVar.a = null;
                    aVar.f5964b = null;
                    aVar.f5965e = 3;
                    if (fVar.b(t2, aVar) == objD) {
                        return objD;
                    }
                } else {
                    if (i2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(objL);
                }
            }
            return kotlin.q.a;
        }
    }

    public static final <T> e<T> a(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super Boolean>, ? extends Object> pVar) {
        return new a(eVar, pVar);
    }
}
