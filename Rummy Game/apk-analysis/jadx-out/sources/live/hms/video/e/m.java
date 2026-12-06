package live.hms.video.e;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BundleToStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Double> f6181b;
    private long c;

    public m() {
        this(0L, null, 0L, 7, null);
    }

    public m(long j, List<Double> list, long j2) {
        kotlin.u.d.l.e(list, "availableOutgoingBitrates");
        this.a = j;
        this.f6181b = list;
        this.c = j2;
    }

    public final List<Double> a() {
        return this.f6181b;
    }

    public final long b() {
        return this.a;
    }

    public final long c() {
        return this.c;
    }

    public final void d(long j) {
        this.a = j;
    }

    public final void e(long j) {
        this.c = j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.a == mVar.a && kotlin.u.d.l.a(this.f6181b, mVar.f6181b) && this.c == mVar.c;
    }

    public int hashCode() {
        return (((defpackage.d.a(this.a) * 31) + this.f6181b.hashCode()) * 31) + defpackage.d.a(this.c);
    }

    public String toString() {
        return "PublishConnection(bytesSent=" + this.a + ", availableOutgoingBitrates=" + this.f6181b + ", packetsSent=" + this.c + ')';
    }

    public /* synthetic */ m(long j, List list, long j2, int i, kotlin.u.d.g gVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? 0L : j2);
    }
}
