package kotlinx.coroutines;

/* JADX INFO: compiled from: JobSupport.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h2 {
    private static final kotlinx.coroutines.internal.e0 a = new kotlinx.coroutines.internal.e0("COMPLETING_ALREADY");

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final kotlinx.coroutines.internal.e0 f6004b = new kotlinx.coroutines.internal.e0("COMPLETING_WAITING_CHILDREN");
    private static final kotlinx.coroutines.internal.e0 c = new kotlinx.coroutines.internal.e0("COMPLETING_RETRY");
    private static final kotlinx.coroutines.internal.e0 d = new kotlinx.coroutines.internal.e0("TOO_LATE_TO_CANCEL");

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kotlinx.coroutines.internal.e0 f6005e = new kotlinx.coroutines.internal.e0("SEALED");
    private static final i1 f = new i1(false);
    private static final i1 g = new i1(true);

    public static final Object g(Object obj) {
        return obj instanceof u1 ? new v1((u1) obj) : obj;
    }

    public static final Object h(Object obj) {
        u1 u1Var;
        v1 v1Var = obj instanceof v1 ? (v1) obj : null;
        return (v1Var == null || (u1Var = v1Var.a) == null) ? obj : u1Var;
    }
}
