package kotlinx.coroutines.g3;

import kotlinx.coroutines.internal.e0;

/* JADX INFO: compiled from: Mutex.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    private static final e0 a = new e0("UNLOCK_FAIL");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final e0 f6001b = new e0("LOCKED");
    private static final e0 c = new e0("UNLOCKED");
    private static final a d = new a(f6001b);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final a f6002e = new a(c);

    public static final b a(boolean z) {
        return new c(z);
    }

    public static /* synthetic */ b b(boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return a(z);
    }
}
