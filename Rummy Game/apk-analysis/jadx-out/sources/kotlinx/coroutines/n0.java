package kotlinx.coroutines;

/* JADX INFO: compiled from: CoroutineName.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n0 extends kotlin.t.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f6029b = new a(null);
    private final String a;

    /* JADX INFO: compiled from: CoroutineName.kt */
    public static final class a implements kotlin.t.g.c<n0> {
        private a() {
        }

        public /* synthetic */ a(kotlin.u.d.g gVar) {
            this();
        }
    }

    public final String N() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n0) && kotlin.u.d.l.a(this.a, ((n0) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        return "CoroutineName(" + this.a + ')';
    }
}
