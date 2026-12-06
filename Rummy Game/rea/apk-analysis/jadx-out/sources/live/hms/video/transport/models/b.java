package live.hms.video.transport.models;

import in.juspay.hypersdk.core.Labels;
import kotlin.u.d.l;

/* JADX INFO: compiled from: JoinParameters.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class b {
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f6522b;
    private final String c;
    private final String d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String f6523e;
    private final boolean f;

    public b(String str, String str2, String str3, String str4, String str5, boolean z) {
        l.e(str, "token");
        l.e(str2, "peerId");
        l.e(str3, "peerName");
        l.e(str4, Labels.Device.DATA);
        l.e(str5, "endpoint");
        this.a = str;
        this.f6522b = str2;
        this.c = str3;
        this.d = str4;
        this.f6523e = str5;
        this.f = z;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return l.a(this.a, bVar.a) && l.a(this.f6522b, bVar.f6522b) && l.a(this.c, bVar.c) && l.a(this.d, bVar.d) && l.a(this.f6523e, bVar.f6523e) && this.f == bVar.f;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v11, types: [int] */
    /* JADX WARN: Type inference failed for: r1v10 */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r1v9, types: [int] */
    public int hashCode() {
        int iHashCode = ((((((((this.a.hashCode() * 31) + this.f6522b.hashCode()) * 31) + this.c.hashCode()) * 31) + this.d.hashCode()) * 31) + this.f6523e.hashCode()) * 31;
        boolean z = this.f;
        ?? r1 = z;
        if (z) {
            r1 = 1;
        }
        return iHashCode + r1;
    }

    public String toString() {
        return "JoinParameters(token=" + this.a + ", peerId=" + this.f6522b + ", peerName=" + this.c + ", data=" + this.d + ", endpoint=" + this.f6523e + ", serverSubscribeDegradation=" + this.f + ')';
    }
}
