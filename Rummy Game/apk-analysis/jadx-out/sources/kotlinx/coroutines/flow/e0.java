package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes3.dex */
final class e0 implements c0 {

    /* JADX INFO: compiled from: SharingStarted.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.StartedLazily$command$1", f = "SharingStarted.kt", l = {155}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<f<? super SharingCommand>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5904b;
        private /* synthetic */ Object c;
        final /* synthetic */ g0<Integer> d;

        /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
        /* JADX INFO: renamed from: kotlinx.coroutines.flow.e0$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: SharingStarted.kt */
        static final class C0334a<T> implements f {
            final /* synthetic */ kotlin.u.d.u a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            final /* synthetic */ f<SharingCommand> f5905b;

            /* JADX INFO: renamed from: kotlinx.coroutines.flow.e0$a$a$a, reason: collision with other inner class name */
            /* JADX INFO: compiled from: SharingStarted.kt */
            @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.StartedLazily$command$1$1", f = "SharingStarted.kt", l = {158}, m = "emit")
            static final class C0335a extends kotlin.t.j.a.d {
                /* synthetic */ Object a;

                /* JADX INFO: renamed from: b, reason: collision with root package name */
                final /* synthetic */ C0334a<T> f5906b;
                int c;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                C0335a(C0334a<? super T> c0334a, kotlin.t.d<? super C0335a> dVar) {
                    super(dVar);
                    this.f5906b = c0334a;
                }

                @Override // kotlin.t.j.a.a
                public final Object invokeSuspend(Object obj) {
                    this.a = obj;
                    this.c |= RecyclerView.UNDEFINED_DURATION;
                    return this.f5906b.a(0, this);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            C0334a(kotlin.u.d.u uVar, f<? super SharingCommand> fVar) {
                this.a = uVar;
                this.f5905b = fVar;
            }

            /* JADX WARN: Code duplicated, block: B:7:0x0013  */
            public final Object a(int i, kotlin.t.d<? super kotlin.q> dVar) throws Throwable {
                C0335a c0335a;
                if (dVar instanceof C0335a) {
                    c0335a = (C0335a) dVar;
                    int i2 = c0335a.c;
                    if ((i2 & RecyclerView.UNDEFINED_DURATION) != 0) {
                        c0335a.c = i2 - RecyclerView.UNDEFINED_DURATION;
                    } else {
                        c0335a = new C0335a(this, dVar);
                    }
                } else {
                    c0335a = new C0335a(this, dVar);
                }
                Object obj = c0335a.a;
                Object objD = kotlin.coroutines.intrinsics.c.d();
                int i3 = c0335a.c;
                if (i3 == 0) {
                    kotlin.m.b(obj);
                    if (i > 0) {
                        kotlin.u.d.u uVar = this.a;
                        if (!uVar.a) {
                            uVar.a = true;
                            f<SharingCommand> fVar = this.f5905b;
                            SharingCommand sharingCommand = SharingCommand.START;
                            c0335a.c = 1;
                            if (fVar.b(sharingCommand, c0335a) == objD) {
                                return objD;
                            }
                        }
                    }
                    return kotlin.q.a;
                }
                if (i3 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
                return kotlin.q.a;
            }

            @Override // kotlinx.coroutines.flow.f
            public /* bridge */ /* synthetic */ Object b(Object obj, kotlin.t.d dVar) {
                return a(((Number) obj).intValue(), dVar);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(g0<Integer> g0Var, kotlin.t.d<? super a> dVar) {
            super(2, dVar);
            this.d = g0Var;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(f<? super SharingCommand> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(fVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.d, dVar);
            aVar.c = obj;
            return aVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5904b;
            if (i == 0) {
                kotlin.m.b(obj);
                f fVar = (f) this.c;
                kotlin.u.d.u uVar = new kotlin.u.d.u();
                g0<Integer> g0Var = this.d;
                C0334a c0334a = new C0334a(uVar, fVar);
                this.f5904b = 1;
                if (g0Var.a(c0334a, this) == objD) {
                    return objD;
                }
            } else {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                kotlin.m.b(obj);
            }
            throw new KotlinNothingValueException();
        }
    }

    @Override // kotlinx.coroutines.flow.c0
    public e<SharingCommand> a(g0<Integer> g0Var) {
        return g.m(new a(g0Var, null));
    }

    public String toString() {
        return "SharingStarted.Lazily";
    }
}
