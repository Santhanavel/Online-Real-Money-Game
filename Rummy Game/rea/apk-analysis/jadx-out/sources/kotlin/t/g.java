package kotlin.t;

import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.u.c.p;
import kotlin.u.d.l;
import kotlin.u.d.m;

/* JADX INFO: compiled from: CoroutineContext.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface g {

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public static final class a {

        /* JADX INFO: renamed from: kotlin.t.g$a$a, reason: collision with other inner class name */
        /* JADX INFO: compiled from: CoroutineContext.kt */
        static final class C0329a extends m implements p<g, b, g> {
            public static final C0329a a = new C0329a();

            C0329a() {
                super(2);
            }

            @Override // kotlin.u.c.p
            /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
            public final g l(g gVar, b bVar) {
                l.e(gVar, "acc");
                l.e(bVar, "element");
                g gVarMinusKey = gVar.minusKey(bVar.getKey());
                if (gVarMinusKey == h.a) {
                    return bVar;
                }
                e eVar = (e) gVarMinusKey.get(e.O);
                if (eVar == null) {
                    return new kotlin.t.c(gVarMinusKey, bVar);
                }
                g gVarMinusKey2 = gVarMinusKey.minusKey(e.O);
                return gVarMinusKey2 == h.a ? new kotlin.t.c(bVar, eVar) : new kotlin.t.c(new kotlin.t.c(gVarMinusKey2, bVar), eVar);
            }
        }

        public static g a(g gVar, g gVar2) {
            l.e(gVar, "this");
            l.e(gVar2, PaymentConstants.LogCategory.CONTEXT);
            return gVar2 == h.a ? gVar : (g) gVar2.fold(gVar, C0329a.a);
        }
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public interface b extends g {

        /* JADX INFO: compiled from: CoroutineContext.kt */
        public static final class a {
            public static <R> R a(b bVar, R r, p<? super R, ? super b, ? extends R> pVar) {
                l.e(bVar, "this");
                l.e(pVar, "operation");
                return pVar.l(r, bVar);
            }

            /* JADX WARN: Multi-variable type inference failed */
            public static <E extends b> E b(b bVar, c<E> cVar) {
                l.e(bVar, "this");
                l.e(cVar, "key");
                if (l.a(bVar.getKey(), cVar)) {
                    return bVar;
                }
                return null;
            }

            public static g c(b bVar, c<?> cVar) {
                l.e(bVar, "this");
                l.e(cVar, "key");
                return l.a(bVar.getKey(), cVar) ? h.a : bVar;
            }

            public static g d(b bVar, g gVar) {
                l.e(bVar, "this");
                l.e(gVar, PaymentConstants.LogCategory.CONTEXT);
                return a.a(bVar, gVar);
            }
        }

        @Override // kotlin.t.g
        <E extends b> E get(c<E> cVar);

        c<?> getKey();
    }

    /* JADX INFO: compiled from: CoroutineContext.kt */
    public interface c<E extends b> {
    }

    <R> R fold(R r, p<? super R, ? super b, ? extends R> pVar);

    <E extends b> E get(c<E> cVar);

    g minusKey(c<?> cVar);

    g plus(g gVar);
}
