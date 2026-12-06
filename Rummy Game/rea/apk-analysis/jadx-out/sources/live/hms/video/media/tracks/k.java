package live.hms.video.media.tracks;

import kotlin.u.d.l;
import org.webrtc.VideoSink;
import org.webrtc.VideoTrack;

/* JADX INFO: compiled from: HMSVideoTrack.kt */
/* JADX INFO: loaded from: classes3.dex */
public class k extends i {
    private final HMSTrackType h;
    private boolean i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(live.hms.video.d.a.b bVar, VideoTrack videoTrack, String str) {
        super(bVar, videoTrack, str);
        l.e(bVar, "stream");
        l.e(videoTrack, "nativeTrack");
        l.e(str, "source");
        this.h = HMSTrackType.VIDEO;
    }

    @Override // live.hms.video.media.tracks.i
    public HMSTrackType f() {
        return this.h;
    }

    public void o(VideoSink videoSink) {
        l.e(videoSink, "sink");
        ((VideoTrack) b()).g(videoSink);
    }

    public boolean p() {
        return this.i;
    }

    public void q(VideoSink videoSink) {
        l.e(videoSink, "sink");
        ((VideoTrack) b()).i(videoSink);
    }

    public void r(boolean z) {
        this.i = z;
    }

    @Override // live.hms.video.media.tracks.i
    public String toString() {
        return "HMSVideoTrack{trackId=" + e() + ", isEnabled=" + g() + ", isDegraded:" + p() + '}';
    }
}
