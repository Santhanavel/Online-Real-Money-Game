package live.hms.video.a.g.j;

/* JADX INFO: compiled from: NetworkQualityCalculator.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    public final int a(long j, long j2) {
        if (j == 0) {
            return 5;
        }
        double d = (j2 * 100.0d) / j;
        if (d < 0.01d) {
            return 5;
        }
        if (d < 0.04d) {
            return 4;
        }
        if (d < 0.1d) {
            return 3;
        }
        return d < 1.0d ? 2 : 1;
    }
}
