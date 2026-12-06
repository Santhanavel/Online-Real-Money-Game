package live.hms.video.sdk.models;

import java.util.List;

/* JADX INFO: compiled from: HMSRecordingConfig.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class m {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f6438b;
    private final boolean c;
    private final live.hms.video.media.settings.d d;

    public m(String str, List<String> list, boolean z, live.hms.video.media.settings.d dVar) {
        kotlin.u.d.l.e(str, "meetingUrl");
        kotlin.u.d.l.e(list, "rtmpUrls");
        this.a = str;
        this.f6438b = list;
        this.c = z;
        this.d = dVar;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.c;
    }

    public final live.hms.video.media.settings.d c() {
        return this.d;
    }

    public final List<String> d() {
        return this.f6438b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return kotlin.u.d.l.a(this.a, mVar.a) && kotlin.u.d.l.a(this.f6438b, mVar.f6438b) && this.c == mVar.c && kotlin.u.d.l.a(this.d, mVar.d);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v5, types: [int] */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v8 */
    /* JADX WARN: Type inference failed for: r1v9 */
    public int hashCode() {
        int iHashCode = ((this.a.hashCode() * 31) + this.f6438b.hashCode()) * 31;
        boolean z = this.c;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        int i = (iHashCode + r1) * 31;
        live.hms.video.media.settings.d dVar = this.d;
        return i + (dVar == null ? 0 : dVar.hashCode());
    }

    public String toString() {
        return "HMSRecordingConfig(meetingUrl=" + this.a + ", rtmpUrls=" + this.f6438b + ", record=" + this.c + ", resolution=" + this.d + ')';
    }

    public /* synthetic */ m(String str, List list, boolean z, live.hms.video.media.settings.d dVar, int i, kotlin.u.d.g gVar) {
        this(str, list, z, (i & 8) != 0 ? null : dVar);
    }
}
