package live.hms.video.sdk.models;

/* JADX INFO: compiled from: HMSLocalPeer.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class h extends l {
    private live.hms.video.media.tracks.c i;
    private live.hms.video.media.tracks.e j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(String str, String str2, live.hms.video.sdk.models.z.b bVar, String str3) {
        super(live.hms.video.utils.o.a.c(), str, str2, true, bVar, str3);
        kotlin.u.d.l.e(str, "customerUserId");
        kotlin.u.d.l.e(str2, "name");
        kotlin.u.d.l.e(bVar, "role");
        kotlin.u.d.l.e(str3, "description");
    }

    @Override // live.hms.video.sdk.models.l
    /* JADX INFO: renamed from: q, reason: merged with bridge method [inline-methods] */
    public live.hms.video.media.tracks.c b() {
        return this.i;
    }

    @Override // live.hms.video.sdk.models.l
    /* JADX INFO: renamed from: r, reason: merged with bridge method [inline-methods] */
    public live.hms.video.media.tracks.e k() {
        return this.j;
    }

    public void s(live.hms.video.media.tracks.c cVar) {
        this.i = cVar;
    }

    public void t(live.hms.video.media.tracks.e eVar) {
        this.j = eVar;
    }

    @Override // live.hms.video.sdk.models.l
    public String toString() {
        return kotlin.text.p.x(super.toString(), "HMSPeer", "HMSLocalPeer", false, 4, null);
    }
}
