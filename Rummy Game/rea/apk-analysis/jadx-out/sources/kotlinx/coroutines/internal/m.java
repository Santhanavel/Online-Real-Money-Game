package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: FastServiceLoader.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    private static final boolean a;

    static {
        Object objA;
        try {
            kotlin.l.a aVar = kotlin.l.a;
            objA = Class.forName("android.os.Build");
            kotlin.l.a(objA);
        } catch (Throwable th) {
            kotlin.l.a aVar2 = kotlin.l.a;
            objA = kotlin.m.a(th);
            kotlin.l.a(objA);
        }
        a = kotlin.l.d(objA);
    }

    public static final boolean a() {
        return a;
    }
}
