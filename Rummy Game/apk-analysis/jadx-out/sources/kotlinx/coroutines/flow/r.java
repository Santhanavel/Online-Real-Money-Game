package kotlinx.coroutines.flow;

import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.z1;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
public final /* synthetic */ class r {

    /* JADX INFO: compiled from: Share.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1", f = "Share.kt", l = {214, 218, 219, 225}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5973b;
        final /* synthetic */ c0 c;
        final /* synthetic */ e<T> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ u<T> f5974e;
        final /* synthetic */ T f;

        /* JADX INFO: renamed from: kotlinx.coroutines.flow.r$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: Share.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$1", f = "Share.kt", l = {}, m = "invokeSuspend")
        static final class C0343a extends kotlin.t.j.a.k implements kotlin.u.c.p<Integer, kotlin.t.d<? super Boolean>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5975b;
            /* synthetic */ int c;

            C0343a(kotlin.t.d<? super C0343a> dVar) {
                super(2, dVar);
            }

            public final Object a(int i, kotlin.t.d<? super Boolean> dVar) {
                return ((C0343a) create(Integer.valueOf(i), dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                C0343a c0343a = new C0343a(dVar);
                c0343a.c = ((Number) obj).intValue();
                return c0343a;
            }

            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                kotlin.coroutines.intrinsics.c.d();
                if (this.f5975b != 0) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
                return kotlin.t.j.a.b.a(this.c > 0);
            }

            @Override // kotlin.u.c.p
            public /* bridge */ /* synthetic */ Object l(Integer num, kotlin.t.d<? super Boolean> dVar) {
                return a(num.intValue(), dVar);
            }
        }

        /* JADX INFO: compiled from: Share.kt */
        @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__ShareKt$launchSharing$1$2", f = "Share.kt", l = {227}, m = "invokeSuspend")
        static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<SharingCommand, kotlin.t.d<? super kotlin.q>, Object> {

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            int f5976b;
            /* synthetic */ Object c;
            final /* synthetic */ e<T> d;

            /* JADX INFO: renamed from: e, reason: collision with root package name */
            final /* synthetic */ u<T> f5977e;
            final /* synthetic */ T f;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.r$a$b$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: Share.kt */
            public /* synthetic */ class C0344a {
                public static final /* synthetic */ int[] a;

                static {
                    int[] iArr = new int[SharingCommand.values().length];
                    iArr[SharingCommand.START.ordinal()] = 1;
                    iArr[SharingCommand.STOP.ordinal()] = 2;
                    iArr[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                    a = iArr;
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            /* JADX WARN: Multi-variable type inference failed */
            b(e<? extends T> eVar, u<T> uVar, T t2, kotlin.t.d<? super b> dVar) {
                super(2, dVar);
                this.d = eVar;
                this.f5977e = uVar;
                this.f = t2;
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final Object l(SharingCommand sharingCommand, kotlin.t.d<? super kotlin.q> dVar) {
                return ((b) create(sharingCommand, dVar)).invokeSuspend(kotlin.q.a);
            }

            @Override // kotlin.t.j.a.a
            public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
                b bVar = new b(this.d, this.f5977e, this.f, dVar);
                bVar.c = obj;
                return bVar;
            }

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
            @Override // kotlin.t.j.a.a
            public final Object invokeSuspend(Object obj) throws Throwable {
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i = this.f5976b;
                if (i == 0) {
                    kotlin.m.b(obj);
                    int i2 = C0344a.a[((SharingCommand) this.c).ordinal()];
                    if (i2 == 1) {
                        e<T> eVar = this.d;
                        f fVar = this.f5977e;
                        this.f5976b = 1;
                        if (eVar.a(fVar, this) == objD) {
                            return objD;
                        }
                    } else if (i2 == 3) {
                        T t2 = this.f;
                        if (t2 == z.a) {
                            this.f5977e.g();
                        } else {
                            this.f5977e.h(t2);
                        }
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

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(c0 c0Var, e<? extends T> eVar, u<T> uVar, T t2, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.c = c0Var;
            this.d = eVar;
            this.f5974e = uVar;
            this.f = t2;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new a(this.c, this.d, this.f5974e, this.f, dVar);
        }

        /* JADX WARN: Code duplicated, block: B:25:0x006a A[RETURN] */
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
        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            e<T> eVar;
            f fVar;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5973b;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        kotlin.m.b(obj);
                        eVar = this.d;
                        fVar = this.f5974e;
                        this.f5973b = 3;
                        if (eVar.a(fVar, this) == objD) {
                            return objD;
                        }
                    } else if (i != 3 && i != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                }
                kotlin.m.b(obj);
            } else {
                kotlin.m.b(obj);
                if (this.c == c0.a.c()) {
                    e<T> eVar2 = this.d;
                    f fVar2 = this.f5974e;
                    this.f5973b = 1;
                    if (eVar2.a(fVar2, this) == objD) {
                        return objD;
                    }
                } else if (this.c == c0.a.d()) {
                    g0<Integer> g0VarJ = this.f5974e.j();
                    C0343a c0343a = new C0343a(null);
                    this.f5973b = 2;
                    if (g.l(g0VarJ, c0343a, this) == objD) {
                        return objD;
                    }
                    eVar = this.d;
                    fVar = this.f5974e;
                    this.f5973b = 3;
                    if (eVar.a(fVar, this) == objD) {
                        return objD;
                    }
                } else {
                    e eVarH = g.h(this.c.a(this.f5974e.j()));
                    b bVar = new b(this.d, this.f5974e, this.f, null);
                    this.f5973b = 4;
                    if (g.g(eVarH, bVar, this) == objD) {
                        return objD;
                    }
                }
            }
            return kotlin.q.a;
        }
    }

    /* JADX WARN: Code duplicated, block: B:29:0x004c  */
    private static final <T> b0<T> a(e<? extends T> eVar, int i) {
        kotlinx.coroutines.flow.internal.d dVar;
        e<T> eVarL;
        int i2 = 1;
        if (r0.a()) {
            if (!(i >= 0)) {
                throw new AssertionError();
            }
        }
        int iB = kotlin.x.i.b(i, kotlinx.coroutines.channels.e.R.a()) - i;
        if (!(eVar instanceof kotlinx.coroutines.flow.internal.d) || (eVarL = (dVar = (kotlinx.coroutines.flow.internal.d) eVar).l()) == null) {
            return new b0<>(eVar, iB, BufferOverflow.SUSPEND, kotlin.t.h.a);
        }
        int i3 = dVar.f5919b;
        if (i3 != -3 && i3 != -2 && i3 != 0) {
            i2 = i3;
        } else if (dVar.c == BufferOverflow.SUSPEND) {
            if (dVar.f5919b == 0) {
                i2 = 0;
            } else {
                i2 = iB;
            }
        } else if (i != 0) {
            i2 = 0;
        }
        return new b0<>(eVarL, i2, dVar.c, dVar.a);
    }

    private static final <T> z1 b(o0 o0Var, kotlin.t.g gVar, e<? extends T> eVar, u<T> uVar, c0 c0Var, T t2) {
        return kotlinx.coroutines.h.c(o0Var, gVar, kotlin.u.d.l.a(c0Var, c0.a.c()) ? CoroutineStart.DEFAULT : CoroutineStart.UNDISPATCHED, new a(c0Var, eVar, uVar, t2, null));
    }

    public static final <T> x<T> c(x<? extends T> xVar, kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return new i0(xVar, pVar);
    }

    public static final <T> x<T> d(e<? extends T> eVar, o0 o0Var, c0 c0Var, int i) {
        b0 b0VarA = a(eVar, i);
        u uVarA = z.a(i, b0VarA.f5899b, b0VarA.c);
        return new v(uVarA, b(o0Var, b0VarA.d, b0VarA.a, uVarA, c0Var, z.a));
    }

    public static /* synthetic */ x e(e eVar, o0 o0Var, c0 c0Var, int i, int i2, Object obj) {
        if ((i2 & 4) != 0) {
            i = 0;
        }
        return g.y(eVar, o0Var, c0Var, i);
    }
}
