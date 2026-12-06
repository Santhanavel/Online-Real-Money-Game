package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: Builders.kt */
/* JADX INFO: loaded from: classes3.dex */
final /* synthetic */ class h {

    /* JADX INFO: Add missing generic type declarations: [T] */
    /* JADX INFO: compiled from: SafeCollector.common.kt */
    public static final class a<T> implements e<T> {
        final /* synthetic */ Object a;

        public a(Object obj) {
            this.a = obj;
        }

        @Override // kotlinx.coroutines.flow.e
        public Object a(f<? super T> fVar, kotlin.t.d<? super kotlin.q> dVar) {
            Object objB = fVar.b((Object) this.a, dVar);
            return objB == kotlin.coroutines.intrinsics.c.d() ? objB : kotlin.q.a;
        }
    }

    public static final <T> e<T> a(kotlin.u.c.p<? super kotlinx.coroutines.channels.q<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return new b(pVar, null, 0, null, 14, null);
    }

    public static final <T> e<T> b(kotlin.u.c.p<? super f<? super T>, ? super kotlin.t.d<? super kotlin.q>, ? extends Object> pVar) {
        return new w(pVar);
    }

    public static final <T> e<T> c(T t2) {
        return new a(t2);
    }
}
