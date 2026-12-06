package kotlinx.coroutines;

/* JADX INFO: compiled from: CancellableContinuationImpl.kt */
/* JADX INFO: loaded from: classes3.dex */
final class a0 {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final l f5867b;
    public final kotlin.u.c.l<Throwable, kotlin.q> c;
    public final Object d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final Throwable f5868e;

    /* JADX WARN: Multi-variable type inference failed */
    public a0(Object obj, l lVar, kotlin.u.c.l<? super Throwable, kotlin.q> lVar2, Object obj2, Throwable th) {
        this.a = obj;
        this.f5867b = lVar;
        this.c = lVar2;
        this.d = obj2;
        this.f5868e = th;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ a0 b(a0 a0Var, Object obj, l lVar, kotlin.u.c.l lVar2, Object obj2, Throwable th, int i, Object obj3) {
        if ((i & 1) != 0) {
            obj = a0Var.a;
        }
        if ((i & 2) != 0) {
            lVar = a0Var.f5867b;
        }
        l lVar3 = lVar;
        if ((i & 4) != 0) {
            lVar2 = a0Var.c;
        }
        kotlin.u.c.l lVar4 = lVar2;
        if ((i & 8) != 0) {
            obj2 = a0Var.d;
        }
        Object obj4 = obj2;
        if ((i & 16) != 0) {
            th = a0Var.f5868e;
        }
        return a0Var.a(obj, lVar3, lVar4, obj4, th);
    }

    public final a0 a(Object obj, l lVar, kotlin.u.c.l<? super Throwable, kotlin.q> lVar2, Object obj2, Throwable th) {
        return new a0(obj, lVar, lVar2, obj2, th);
    }

    public final boolean c() {
        return this.f5868e != null;
    }

    public final void d(o<?> oVar, Throwable th) {
        l lVar = this.f5867b;
        if (lVar != null) {
            oVar.l(lVar, th);
        }
        kotlin.u.c.l<Throwable, kotlin.q> lVar2 = this.c;
        if (lVar2 == null) {
            return;
        }
        oVar.m(lVar2, th);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        return kotlin.u.d.l.a(this.a, a0Var.a) && kotlin.u.d.l.a(this.f5867b, a0Var.f5867b) && kotlin.u.d.l.a(this.c, a0Var.c) && kotlin.u.d.l.a(this.d, a0Var.d) && kotlin.u.d.l.a(this.f5868e, a0Var.f5868e);
    }

    public int hashCode() {
        Object obj = this.a;
        int iHashCode = (obj == null ? 0 : obj.hashCode()) * 31;
        l lVar = this.f5867b;
        int iHashCode2 = (iHashCode + (lVar == null ? 0 : lVar.hashCode())) * 31;
        kotlin.u.c.l<Throwable, kotlin.q> lVar2 = this.c;
        int iHashCode3 = (iHashCode2 + (lVar2 == null ? 0 : lVar2.hashCode())) * 31;
        Object obj2 = this.d;
        int iHashCode4 = (iHashCode3 + (obj2 == null ? 0 : obj2.hashCode())) * 31;
        Throwable th = this.f5868e;
        return iHashCode4 + (th != null ? th.hashCode() : 0);
    }

    public String toString() {
        return "CompletedContinuation(result=" + this.a + ", cancelHandler=" + this.f5867b + ", onCancellation=" + this.c + ", idempotentResume=" + this.d + ", cancelCause=" + this.f5868e + ')';
    }

    public /* synthetic */ a0(Object obj, l lVar, kotlin.u.c.l lVar2, Object obj2, Throwable th, int i, kotlin.u.d.g gVar) {
        this(obj, (i & 2) != 0 ? null : lVar, (i & 4) != 0 ? null : lVar2, (i & 8) != 0 ? null : obj2, (i & 16) != 0 ? null : th);
    }
}
