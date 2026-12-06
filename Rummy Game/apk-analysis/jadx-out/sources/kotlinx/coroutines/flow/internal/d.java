package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.o0;
import kotlinx.coroutines.p0;
import kotlinx.coroutines.r0;
import kotlinx.coroutines.s0;

/* JADX INFO: compiled from: ChannelFlow.kt */
/* JADX INFO: loaded from: classes3.dex */
public abstract class d<T> implements o<T> {
    public final kotlin.t.g a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f5919b;
    public final BufferOverflow c;

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collect$2", f = "ChannelFlow.kt", l = {123}, m = "invokeSuspend")
    static final class a extends kotlin.t.j.a.k implements kotlin.u.c.p<o0, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5920b;
        private /* synthetic */ Object c;
        final /* synthetic */ kotlinx.coroutines.flow.f<T> d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ d<T> f5921e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlinx.coroutines.flow.f<? super T> fVar, d<T> dVar, kotlin.t.d<? super a> dVar2) {
            super(2, dVar2);
            this.d = fVar;
            this.f5921e = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(o0 o0Var, kotlin.t.d<? super kotlin.q> dVar) {
            return ((a) create(o0Var, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            a aVar = new a(this.d, this.f5921e, dVar);
            aVar.c = obj;
            return aVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5920b;
            if (i == 0) {
                kotlin.m.b(obj);
                o0 o0Var = (o0) this.c;
                kotlinx.coroutines.flow.f<T> fVar = this.d;
                kotlinx.coroutines.channels.s<T> sVarO = this.f5921e.o(o0Var);
                this.f5920b = 1;
                if (kotlinx.coroutines.flow.g.j(fVar, sVarO, this) == objD) {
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

    /* JADX INFO: compiled from: ChannelFlow.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.internal.ChannelFlow$collectToFun$1", f = "ChannelFlow.kt", l = {60}, m = "invokeSuspend")
    static final class b extends kotlin.t.j.a.k implements kotlin.u.c.p<kotlinx.coroutines.channels.q<? super T>, kotlin.t.d<? super kotlin.q>, Object> {

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        int f5922b;
        /* synthetic */ Object c;
        final /* synthetic */ d<T> d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(d<T> dVar, kotlin.t.d<? super b> dVar2) {
            super(2, dVar2);
            this.d = dVar;
        }

        @Override // kotlin.u.c.p
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Object l(kotlinx.coroutines.channels.q<? super T> qVar, kotlin.t.d<? super kotlin.q> dVar) {
            return ((b) create(qVar, dVar)).invokeSuspend(kotlin.q.a);
        }

        @Override // kotlin.t.j.a.a
        public final kotlin.t.d<kotlin.q> create(Object obj, kotlin.t.d<?> dVar) {
            b bVar = new b(this.d, dVar);
            bVar.c = obj;
            return bVar;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) throws Throwable {
            Object objD = kotlin.coroutines.intrinsics.c.d();
            int i = this.f5922b;
            if (i == 0) {
                kotlin.m.b(obj);
                kotlinx.coroutines.channels.q<? super T> qVar = (kotlinx.coroutines.channels.q) this.c;
                d<T> dVar = this.d;
                this.f5922b = 1;
                if (dVar.i(qVar, this) == objD) {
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

    public d(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        this.a = gVar;
        this.f5919b = i;
        this.c = bufferOverflow;
        if (r0.a()) {
            if (!(this.f5919b != -1)) {
                throw new AssertionError();
            }
        }
    }

    static /* synthetic */ Object f(d dVar, kotlinx.coroutines.flow.f fVar, kotlin.t.d dVar2) {
        Object objD = p0.d(new a(fVar, dVar, null), dVar2);
        return objD == kotlin.coroutines.intrinsics.c.d() ? objD : kotlin.q.a;
    }

    @Override // kotlinx.coroutines.flow.e
    public Object a(kotlinx.coroutines.flow.f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
        return f(this, fVar, dVar);
    }

    /* JADX WARN: Code duplicated, block: B:19:0x002a A[PHI: r6
  0x002a: PHI (r6v12 int) = (r6v2 int), (r6v2 int), (r6v7 int) binds: [B:18:0x0028, B:23:0x0030, B:45:0x005f] A[DONT_GENERATE, DONT_INLINE]] */
    @Override // kotlinx.coroutines.flow.internal.o
    public kotlinx.coroutines.flow.e<T> d(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow) {
        if (r0.a()) {
            if (!(i != -1)) {
                throw new AssertionError();
            }
        }
        kotlin.t.g gVarPlus = gVar.plus(this.a);
        if (bufferOverflow == BufferOverflow.SUSPEND) {
            int i2 = this.f5919b;
            if (i2 != -3) {
                if (i == -3) {
                    i = i2;
                } else if (i2 != -2) {
                    if (i != -2) {
                        if (r0.a()) {
                            if (!(this.f5919b >= 0)) {
                                throw new AssertionError();
                            }
                        }
                        if (r0.a()) {
                            if (!(i >= 0)) {
                                throw new AssertionError();
                            }
                        }
                        i2 = this.f5919b + i;
                        if (i2 >= 0) {
                            i = i2;
                        } else {
                            i = Integer.MAX_VALUE;
                        }
                    } else {
                        i = i2;
                    }
                }
            }
            bufferOverflow = this.c;
        }
        return (kotlin.u.d.l.a(gVarPlus, this.a) && i == this.f5919b && bufferOverflow == this.c) ? this : k(gVarPlus, i, bufferOverflow);
    }

    protected String e() {
        return null;
    }

    protected abstract Object i(kotlinx.coroutines.channels.q<? super T> qVar, kotlin.t.d<? super kotlin.q> dVar);

    protected abstract d<T> k(kotlin.t.g gVar, int i, BufferOverflow bufferOverflow);

    public kotlinx.coroutines.flow.e<T> l() {
        return null;
    }

    public final kotlin.u.c.p<kotlinx.coroutines.channels.q<? super T>, kotlin.t.d<? super kotlin.q>, Object> m() {
        return new b(this, null);
    }

    public final int n() {
        int i = this.f5919b;
        if (i == -3) {
            return -2;
        }
        return i;
    }

    public kotlinx.coroutines.channels.s<T> o(o0 o0Var) {
        return kotlinx.coroutines.channels.o.d(o0Var, this.a, n(), this.c, CoroutineStart.ATOMIC, null, m(), 16, null);
    }

    public String toString() {
        ArrayList arrayList = new ArrayList(4);
        String strE = e();
        if (strE != null) {
            arrayList.add(strE);
        }
        kotlin.t.g gVar = this.a;
        if (gVar != kotlin.t.h.a) {
            arrayList.add(kotlin.u.d.l.l("context=", gVar));
        }
        int i = this.f5919b;
        if (i != -3) {
            arrayList.add(kotlin.u.d.l.l("capacity=", Integer.valueOf(i)));
        }
        BufferOverflow bufferOverflow = this.c;
        if (bufferOverflow != BufferOverflow.SUSPEND) {
            arrayList.add(kotlin.u.d.l.l("onBufferOverflow=", bufferOverflow));
        }
        return s0.a(this) + '[' + kotlin.collections.w.M(arrayList, ", ", null, null, 0, null, null, 62, null) + ']';
    }
}
