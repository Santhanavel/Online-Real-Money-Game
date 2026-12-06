package kotlinx.coroutines.internal;

/* JADX INFO: compiled from: LimitedDispatcher.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class p {
    public static final void a(int i) {
        if (!(i >= 1)) {
            throw new IllegalArgumentException(kotlin.u.d.l.l("Expected positive parallelism level, but got ", Integer.valueOf(i)).toString());
        }
    }
}
