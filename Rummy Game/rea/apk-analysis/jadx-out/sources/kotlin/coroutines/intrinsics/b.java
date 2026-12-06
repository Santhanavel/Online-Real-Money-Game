package kotlin.coroutines.intrinsics;

import kotlin.m;
import kotlin.q;
import kotlin.t.g;
import kotlin.t.j.a.h;
import kotlin.t.j.a.j;
import kotlin.u.c.l;
import kotlin.u.c.p;
import kotlin.u.d.b0;

/* JADX INFO: Access modifiers changed from: package-private */
/* JADX INFO: compiled from: IntrinsicsJvm.kt */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    public static final class a extends j {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f5830b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kotlin.t.d dVar, l lVar) {
            super(dVar);
            this.f5830b = lVar;
        }

        @Override // kotlin.t.j.a.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.a = 2;
                m.b(obj);
                return obj;
            }
            this.a = 1;
            m.b(obj);
            l lVar = this.f5830b;
            b0.c(lVar, 1);
            return lVar.invoke(this);
        }
    }

    /* JADX INFO: renamed from: kotlin.coroutines.intrinsics.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    public static final class C0327b extends kotlin.t.j.a.d {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f5831b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0327b(kotlin.t.d dVar, g gVar, l lVar) {
            super(dVar, gVar);
            this.f5831b = lVar;
        }

        @Override // kotlin.t.j.a.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.a = 2;
                m.b(obj);
                return obj;
            }
            this.a = 1;
            m.b(obj);
            l lVar = this.f5831b;
            b0.c(lVar, 1);
            return lVar.invoke(this);
        }
    }

    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    public static final class c extends j {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5832b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(kotlin.t.d dVar, p pVar, Object obj) {
            super(dVar);
            this.f5832b = pVar;
            this.c = obj;
        }

        @Override // kotlin.t.j.a.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.a = 2;
                m.b(obj);
                return obj;
            }
            this.a = 1;
            m.b(obj);
            p pVar = this.f5832b;
            b0.c(pVar, 2);
            return pVar.l(this.c, this);
        }
    }

    /* JADX INFO: compiled from: IntrinsicsJvm.kt */
    public static final class d extends kotlin.t.j.a.d {
        private int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ p f5833b;
        final /* synthetic */ Object c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(kotlin.t.d dVar, g gVar, p pVar, Object obj) {
            super(dVar, gVar);
            this.f5833b = pVar;
            this.c = obj;
        }

        @Override // kotlin.t.j.a.a
        protected Object invokeSuspend(Object obj) throws Throwable {
            int i = this.a;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("This coroutine had already completed".toString());
                }
                this.a = 2;
                m.b(obj);
                return obj;
            }
            this.a = 1;
            m.b(obj);
            p pVar = this.f5833b;
            b0.c(pVar, 2);
            return pVar.l(this.c, this);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> kotlin.t.d<q> a(l<? super kotlin.t.d<? super T>, ? extends Object> lVar, kotlin.t.d<? super T> dVar) {
        kotlin.u.d.l.e(lVar, "<this>");
        kotlin.u.d.l.e(dVar, "completion");
        h.a(dVar);
        if (lVar instanceof kotlin.t.j.a.a) {
            return ((kotlin.t.j.a.a) lVar).create(dVar);
        }
        g context = dVar.getContext();
        return context == kotlin.t.h.a ? new a(dVar, lVar) : new C0327b(dVar, context, lVar);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <R, T> kotlin.t.d<q> b(p<? super R, ? super kotlin.t.d<? super T>, ? extends Object> pVar, R r, kotlin.t.d<? super T> dVar) {
        kotlin.u.d.l.e(pVar, "<this>");
        kotlin.u.d.l.e(dVar, "completion");
        h.a(dVar);
        if (pVar instanceof kotlin.t.j.a.a) {
            return ((kotlin.t.j.a.a) pVar).create(r, dVar);
        }
        g context = dVar.getContext();
        return context == kotlin.t.h.a ? new c(dVar, pVar, r) : new d(dVar, context, pVar, r);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static <T> kotlin.t.d<T> c(kotlin.t.d<? super T> dVar) {
        kotlin.u.d.l.e(dVar, "<this>");
        kotlin.t.j.a.d dVar2 = dVar instanceof kotlin.t.j.a.d ? (kotlin.t.j.a.d) dVar : null;
        return dVar2 == null ? dVar : (kotlin.t.d<T>) dVar2.intercepted();
    }
}
