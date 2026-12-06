package live.hms.video.sdk.models;

import com.google.gson.annotations.SerializedName;

/* JADX INFO: compiled from: HMSSpeakerServerResponse.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class u {

    @SerializedName("peer_id")
    private final String a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @SerializedName("track_id")
    private final String f6446b;

    @SerializedName("level")
    private final int c;

    public final String a() {
        return this.a;
    }

    public final t b(live.hms.video.e.p pVar) {
        kotlin.u.d.l.e(pVar, "sdkStore");
        return new t(this.a, this.f6446b, this.c, pVar);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return kotlin.u.d.l.a(this.a, uVar.a) && kotlin.u.d.l.a(this.f6446b, uVar.f6446b) && this.c == uVar.c;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.f6446b.hashCode()) * 31) + this.c;
    }

    public String toString() {
        return "HMSSpeakerServerResponse(peerId=" + this.a + ", trackId=" + this.f6446b + ", level=" + this.c + ')';
    }
}
