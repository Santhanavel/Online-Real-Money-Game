package live.hms.video.e;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: BundleToStatsObserver.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class s {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private List<Double> f6266b;
    private long c;

    public s() {
        this(0L, null, 0L, 7, null);
    }

    public s(long j, List<Double> list, long j2) {
        kotlin.u.d.l.e(list, "availableIncomingBitrates");
        this.a = j;
        this.f6266b = list;
        this.c = j2;
    }

    public final List<Double> a() {
        return this.f6266b;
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
        if (!(obj instanceof s)) {
            return false;
        }
        s sVar = (s) obj;
        return this.a == sVar.a && kotlin.u.d.l.a(this.f6266b, sVar.f6266b) && this.c == sVar.c;
    }

    public int hashCode() {
        return (((defpackage.d.a(this.a) * 31) + this.f6266b.hashCode()) * 31) + defpackage.d.a(this.c);
    }

    public String toString() {
        return "SubscribeConnection(bytesReceived=" + this.a + ", availableIncomingBitrates=" + this.f6266b + ", packetsReceived=" + this.c + ')';
    }

    public /* synthetic */ s(long j, List list, long j2, int i, kotlin.u.d.g gVar) {
        this((i & 1) != 0 ? 0L : j, (i & 2) != 0 ? new ArrayList() : list, (i & 4) != 0 ? 0L : j2);
    }
}
