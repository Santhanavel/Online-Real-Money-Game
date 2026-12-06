package kotlinx.coroutines.flow.internal;

import kotlin.u.d.b0;

/* JADX INFO: compiled from: SafeCollector.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class t {
    private static final kotlin.u.c.q<kotlinx.coroutines.flow.f<Object>, Object, kotlin.t.d<? super kotlin.q>, Object> a;

    /* JADX WARN: Unexpected interfaces in signature: [java.lang.Object] */
    /* JADX INFO: compiled from: SafeCollector.kt */
    /* synthetic */ class a extends kotlin.u.d.j implements kotlin.u.c.q<kotlinx.coroutines.flow.f<? super Object>, Object, kotlin.q> {
        public static final a j = new a();

        a() {
            super(3, kotlinx.coroutines.flow.f.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.u.c.q
        /* JADX INFO: renamed from: m, reason: merged with bridge method [inline-methods] */
        public final Object e(kotlinx.coroutines.flow.f<Object> fVar, Object obj, kotlin.t.d<? super kotlin.q> dVar) {
            return fVar.b(obj, dVar);
        }
    }

    static {
        a aVar = a.j;
        b0.c(aVar, 3);
        a = aVar;
    }
}
