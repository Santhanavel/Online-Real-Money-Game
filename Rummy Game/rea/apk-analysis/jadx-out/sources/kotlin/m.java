package kotlin;

/* JADX INFO: compiled from: Result.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    public static final Object a(Throwable th) {
        kotlin.u.d.l.e(th, "exception");
        return new l.b(th);
    }

    public static final void b(Object obj) throws Throwable {
        if (obj instanceof l.b) {
            throw ((l.b) obj).a;
        }
    }
}
