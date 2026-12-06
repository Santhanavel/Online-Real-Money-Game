package okhttp3.k0.f;

import kotlin.u.d.g;
import kotlin.u.d.l;

/* JADX INFO: compiled from: Task.kt */
/* JADX INFO: loaded from: classes4.dex */
public abstract class a {
    private d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f6697b;
    private final String c;
    private final boolean d;

    public a(String str, boolean z) {
        l.e(str, "name");
        this.c = str;
        this.d = z;
        this.f6697b = -1L;
    }

    public final boolean a() {
        return this.d;
    }

    public final String b() {
        return this.c;
    }

    public final long c() {
        return this.f6697b;
    }

    public final d d() {
        return this.a;
    }

    public final void e(d dVar) {
        l.e(dVar, "queue");
        d dVar2 = this.a;
        if (dVar2 == dVar) {
            return;
        }
        if (!(dVar2 == null)) {
            throw new IllegalStateException("task is in multiple queues".toString());
        }
        this.a = dVar;
    }

    public abstract long f();

    public final void g(long j) {
        this.f6697b = j;
    }

    public String toString() {
        return this.c;
    }

    public /* synthetic */ a(String str, boolean z, int i, g gVar) {
        this(str, (i & 2) != 0 ? true : z);
    }
}
