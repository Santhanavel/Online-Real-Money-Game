package kotlinx.coroutines;

/* JADX INFO: compiled from: CompletionState.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c0 {
    public final Object a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final kotlin.u.c.l<Throwable, kotlin.q> f5878b;

    /* JADX WARN: Multi-variable type inference failed */
    public c0(Object obj, kotlin.u.c.l<? super Throwable, kotlin.q> lVar) {
        this.a = obj;
        this.f5878b = lVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c0)) {
            return false;
        }
        c0 c0Var = (c0) obj;
        return kotlin.u.d.l.a(this.a, c0Var.a) && kotlin.u.d.l.a(this.f5878b, c0Var.f5878b);
    }

    public int hashCode() {
        Object obj = this.a;
        return ((obj == null ? 0 : obj.hashCode()) * 31) + this.f5878b.hashCode();
    }

    public String toString() {
        return "CompletedWithCancellation(result=" + this.a + ", onCancellation=" + this.f5878b + ')';
    }
}
