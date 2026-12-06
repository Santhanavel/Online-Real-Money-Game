package live.hms.video.media.tracks;

import kotlin.u.d.l;
import org.webrtc.AudioTrack;

/* JADX INFO: compiled from: HMSAudioTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public class a extends i {
    private final HMSTrackType h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(live.hms.video.d.a.b bVar, AudioTrack audioTrack, String str) {
        super(bVar, audioTrack, str);
        l.e(bVar, "stream");
        l.e(audioTrack, "nativeTrack");
        l.e(str, "source");
        this.h = HMSTrackType.AUDIO;
    }

    @Override // live.hms.video.media.tracks.i
    public HMSTrackType f() {
        return this.h;
    }

    @Override // live.hms.video.media.tracks.i
    public String toString() {
        return "HMSAudioTrack{trackId=" + e() + ", isEnabled=" + g() + '}';
    }
}
