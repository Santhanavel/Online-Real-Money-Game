package kotlinx.coroutines.flow;

import kotlinx.coroutines.o0;
import kotlinx.coroutines.z1;

/* JADX INFO: compiled from: Collect.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class j {

    /* JADX INFO: compiled from: Collect.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.FlowKt__CollectKt$launchIn$1", f = "Collect.kt", l = {50}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5947b;
        final /* synthetic */ e<T> c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(e<? extends T> eVar, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.c = eVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            return new a(this.c, dVar);
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5947b;
            if (i == 0) {
                kotlin.m.b(obj);
                e<T> eVar = this.c;
                this.f5947b = 1;
                if (g.f(eVar, this) == objD) {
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

    public static final Object a(e<?> eVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objA = eVar.a(kotlinx.coroutines.flow.internal.q.a, dVar);
        return objA == kotlin.coroutines.intrinsics.c.d() ? objA : kotlin.q.a;
    }

    public static final <T> Object b(e<? extends T> eVar, kotlin.u.c.p<? super T, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar, kotlin.t.d<? super kotlin.q> dVar) {
        Object objF = g.f(k.b(g.q(eVar, pVar), 0, null, 2, null), dVar);
        return objF == kotlin.coroutines.intrinsics.c.d() ? objF : kotlin.q.a;
    }

    public static final <T> z1 c(e<? extends T> eVar, o0 o0Var) {
        return kotlinx.coroutines.j.d(o0Var, null, null, new a(eVar, null), 3, null);
    }
}
