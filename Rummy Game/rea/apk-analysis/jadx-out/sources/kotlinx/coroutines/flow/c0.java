package kotlinx.coroutines.flow;

/* JADX INFO: compiled from: SharingStarted.kt */
/* JADX INFO: loaded from: classes3.dex */
public interface c0 {
    public static final a a = a.a;

    /* JADX INFO: compiled from: SharingStarted.kt */
    public static final class a {
        static final /* synthetic */ a a = new a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private static final c0 f5900b = new d0();
        private static final c0 c = new e0();

        private a() {
        }

        public static /* synthetic */ c0 b(a aVar, long j, long j2, int i, Object obj) {
            if ((i & 1) != 0) {
                j = 0;
            }
            if ((i & 2) != 0) {
                j2 = Long.MAX_VALUE;
            }
            return aVar.a(j, j2);
        }

        public final c0 a(long j, long j2) {
            return new f0(j, j2);
        }

        public final c0 c() {
            return f5900b;
        }

        public final c0 d() {
            return c;
        }
    }

    e<SharingCommand> a(g0<Integer> g0Var);
}
