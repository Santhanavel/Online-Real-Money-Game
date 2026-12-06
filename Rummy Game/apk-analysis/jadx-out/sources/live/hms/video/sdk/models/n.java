package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSRemotePeer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class n extends l {
    private live.hms.video.media.tracks.f i;
    private live.hms.video.media.tracks.g j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(String str, String str2, String str3, live.hms.video.sdk.models.z.b bVar, String str4) {
        super(str, str2, str3, false, bVar, str4);
        kotlin.u.d.l.e(str, "peerId");
        kotlin.u.d.l.e(str2, "customerUserId");
        kotlin.u.d.l.e(str3, "name");
        kotlin.u.d.l.e(bVar, "role");
        kotlin.u.d.l.e(str4, "description");
    }

    @Override // live.hms.video.sdk.models.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public live.hms.video.media.tracks.f b() {
        return this.i;
    }

    @Override // live.hms.video.sdk.models.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public live.hms.video.media.tracks.g k() {
        return this.j;
    }

    public void s(live.hms.video.media.tracks.f fVar) {
        this.i = fVar;
    }

    public void t(live.hms.video.media.tracks.g gVar) {
        this.j = gVar;
    }

    @Override // live.hms.video.sdk.models.l
    public String toString() {
        return kotlin.text.p.x(super.toString(), "HMSPeer", "HMSRemotePeer", false, 4, null);
    }
}
