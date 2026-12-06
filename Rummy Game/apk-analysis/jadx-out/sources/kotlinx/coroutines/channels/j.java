package kotlinx.coroutines.channels;

import kotlinx.coroutines.o0;

/* JADX INFO: compiled from: Channels.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class j {

    /* JADX INFO: compiled from: Channels.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.channels.ChannelsKt__ChannelsKt$trySendBlocking$2", f = "Channels.kt", l = {39}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super h<? extends kotlin.q>>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5888b;
        private /* synthetic */ Object c;
        final /* synthetic */ w<E> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ E f5889e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(w<? super E> wVar, E e2, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = wVar;
            this.f5889e = e2;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super h<kotlin.q>> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.d, this.f5889e, dVar);
            aVar.c = obj;
            return aVar;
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
            Object objA;
            Object objA2;
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5888b;
            try {
                if (i == 0) {
                    kotlin.m.b(obj);
                    w<E> wVar = this.d;
                    E e2 = this.f5889e;
                    kotlin.l.a aVar = kotlin.l.a;
                    this.f5888b = 1;
                    if (wVar.u(e2, this) == objD) {
                        return objD;
                    }
                } else {
                    if (i != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    kotlin.m.b(obj);
                }
                objA = kotlin.q.a;
                kotlin.l.a(objA);
            } catch (Throwable th) {
                kotlin.l.a aVar2 = kotlin.l.a;
                objA = kotlin.m.a(th);
                kotlin.l.a(objA);
            }
            if (kotlin.l.d(objA)) {
                h.b bVar = h.f5887b;
                objA2 = kotlin.q.a;
                bVar.c(objA2);
            } else {
                objA2 = h.f5887b.a(kotlin.l.b(objA));
            }
            return h.b(objA2);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> Object a(w<? super E> wVar, E e2) {
        Object objT = wVar.t(e2);
        if (objT instanceof h.c) {
            return ((h) kotlinx.coroutines.i.b(null, new a(wVar, e2, null), 1, null)).k();
        }
        h.b bVar = h.f5887b;
        kotlin.q qVar = kotlin.q.a;
        bVar.c(qVar);
        return qVar;
    }
}
