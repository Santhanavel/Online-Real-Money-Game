package live.hms.video.media.settings;

import kotlin.u.d.g;
import kotlin.u.d.l;
import live.hms.video.utils.HMSLogger;

/* JADX INFO: compiled from: HMSLogSettings.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class c {
    private final long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f6330b;
    private final HMSLogger.LogLevel c;

    public c() {
        this(0L, false, null, 7, null);
    }

    public c(long j, boolean z, HMSLogger.LogLevel logLevel) {
        l.e(logLevel, "level");
        this.a = j;
        this.f6330b = z;
        this.c = logLevel;
    }

    public final HMSLogger.LogLevel a() {
        return this.c;
    }

    public final long b() {
        return this.a;
    }

    public final boolean c() {
        return this.f6330b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.a == cVar.a && this.f6330b == cVar.f6330b && this.c == cVar.c;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v4 */
    /* JADX WARN: Type inference failed for: r1v5 */
    public int hashCode() {
        int iA = defpackage.d.a(this.a) * 31;
        boolean z = this.f6330b;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return ((iA + r1) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "HMSLogSettings(maxDirSizeInBytes=" + this.a + ", isLogStorageEnabled=" + this.f6330b + ", level=" + this.c + ')';
    }

    public /* synthetic */ c(long j, boolean z, HMSLogger.LogLevel logLevel, int i, g gVar) {
        this((i & 1) != 0 ? 1000000L : j, (i & 2) != 0 ? false : z, (i & 4) != 0 ? HMSLogger.LogLevel.DEBUG : logLevel);
    }
}
