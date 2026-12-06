package kotlinx.coroutines.flow;

import androidx.recyclerview.widget.RecyclerView;
import java.util.List;
import kotlin.KotlinNothingValueException;

/* JADX INFO: compiled from: Share.kt */
/* JADX INFO: loaded from: classes3.dex */
final class i0<T> implements x<T> {
    private final x<T> a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final kotlin.u.c.p<f<? super T>, kotlin.t.d<? super kotlin.q>, Object> f5916b;

    /* JADX INFO: compiled from: Share.kt */
    @kotlin.t.j.a.f(c = "kotlinx.coroutines.flow.SubscribedSharedFlow", f = "Share.kt", l = {409}, m = "collect")
    static final class a extends kotlin.t.j.a.d {
        /* synthetic */ Object a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ i0<T> f5917b;
        int c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(i0<T> i0Var, kotlin.t.d<? super a> dVar) {
            super(dVar);
            this.f5917b = i0Var;
        }

        @Override // kotlin.t.j.a.a
        public final Object invokeSuspend(Object obj) {
            this.a = obj;
            this.c |= RecyclerView.UNDEFINED_DURATION;
            return this.f5917b.a(null, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public i0(x<? extends T> xVar, kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        this.a = xVar;
        this.f5916b = pVar;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    @Override // kotlinx.coroutines.flow.x, kotlinx.coroutines.flow.e
    public Object a(f<? super T> fVar, kotlin.t.d<?> dVar) throws Throwable {
        a aVar;
        if (dVar instanceof a) {
            aVar = (a) dVar;
            int i = aVar.c;
            if ((i & RecyclerView.UNDEFINED_DURATION) != 0) {
                aVar.c = i - RecyclerView.UNDEFINED_DURATION;
            } else {
                aVar = new a(this, dVar);
            }
        } else {
            aVar = new a(this, dVar);
        }
        Object obj = aVar.a;
        Object objD = kotlin.coroutines.intrinsics.c.d();
        int i2 = aVar.c;
        if (i2 == 0) {
            kotlin.m.b(obj);
            x<T> xVar = this.a;
            h0 h0Var = new h0(fVar, this.f5916b);
            aVar.c = 1;
            if (xVar.a(h0Var, aVar) == objD) {
                return objD;
            }
        } else {
            if (i2 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            kotlin.m.b(obj);
        }
        throw new KotlinNothingValueException();
    }

    @Override // kotlinx.coroutines.flow.x
    public List<T> c() {
        return this.a.c();
    }
}
