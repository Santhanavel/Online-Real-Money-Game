package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: OnUndeliveredElement.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class z {

    /* JADX INFO: compiled from: OnUndeliveredElement.kt */
    static final class a extends kotlin.u.d.m implements kotlin.u.c.l<Throwable, kotlin.q> {
        final /* synthetic */ kotlin.u.c.l<E, kotlin.q> a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ E f6022b;
        final /* synthetic */ kotlin.t.g c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        a(kotlin.u.c.l<? super E, kotlin.q> lVar, E e2, kotlin.t.g gVar) {
            super(1);
            this.a = lVar;
            this.f6022b = e2;
            this.c = gVar;
        }

        public final void a(Throwable th) {
            z.b(this.a, this.f6022b, this.c);
        }

        @Override // kotlin.u.c.l
        public /* bridge */ /* synthetic */ kotlin.q invoke(Throwable th) {
            a(th);
            return kotlin.q.a;
        }
    }

    public static final <E> kotlin.u.c.l<Throwable, kotlin.q> a(kotlin.u.c.l<? super E, kotlin.q> lVar, E e2, kotlin.t.g gVar) {
        return new a(lVar, e2, gVar);
    }

    public static final <E> void b(kotlin.u.c.l<? super E, kotlin.q> lVar, E e2, kotlin.t.g gVar) {
        UndeliveredElementException undeliveredElementExceptionC = c(lVar, e2, null);
        if (undeliveredElementExceptionC == null) {
            return;
        }
        kotlinx.coroutines.l0.a(gVar, undeliveredElementExceptionC);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final <E> UndeliveredElementException c(kotlin.u.c.l<? super E, kotlin.q> lVar, E e2, UndeliveredElementException undeliveredElementException) {
        try {
            lVar.invoke(e2);
        } catch (Throwable th) {
            if (undeliveredElementException == null || undeliveredElementException.getCause() == th) {
                return new UndeliveredElementException(kotlin.u.d.l.l("Exception in undelivered element handler for ", e2), th);
            }
            kotlin.b.a(undeliveredElementException, th);
        }
        return undeliveredElementException;
    }

    public static /* synthetic */ UndeliveredElementException d(kotlin.u.c.l lVar, Object obj, UndeliveredElementException undeliveredElementException, int i, Object obj2) {
        if ((i & 2) != 0) {
            undeliveredElementException = null;
        }
        return c(lVar, obj, undeliveredElementException);
    }
}
