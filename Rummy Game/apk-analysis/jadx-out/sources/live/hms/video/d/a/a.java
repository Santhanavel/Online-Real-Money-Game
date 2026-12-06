package live.hms.video.d.a;

import java.util.List;
import kotlin.collections.n;
import kotlin.u.d.l;
import live.hms.video.media.tracks.HMSTrackType;
import live.hms.video.media.tracks.e;
import live.hms.video.media.tracks.i;
import live.hms.video.utils.HMSLogger;
import org.webrtc.MediaStream;
import org.webrtc.MediaStreamTrack;
import org.webrtc.RtpParameters;
import org.webrtc.RtpSender;
import org.webrtc.RtpTransceiver;

/* JADX INFO: compiled from: HMSLocalStream.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class a extends b {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(MediaStream mediaStream) {
        super(mediaStream);
        l.e(mediaStream, "nativeStream");
    }

    public final RtpTransceiver d(live.hms.video.a.f.a aVar, i iVar) {
        List listD;
        l.e(aVar, "connection");
        l.e(iVar, "track");
        if (iVar.f() == HMSTrackType.VIDEO) {
            RtpParameters.a aVar2 = new RtpParameters.a(null, true, null);
            e eVar = (e) iVar;
            eVar.u().d();
            eVar.u().e();
            listD = n.d(aVar2);
        } else {
            RtpParameters.a aVar3 = new RtpParameters.a(null, true, null);
            ((live.hms.video.media.tracks.c) iVar).p().c();
            listD = n.d(aVar3);
        }
        RtpTransceiver rtpTransceiverB = aVar.b(iVar.b(), new RtpTransceiver.RtpTransceiverInit(RtpTransceiver.RtpTransceiverDirection.SEND_ONLY, n.d(b().d()), listD));
        HMSLogger.a("HMSLocalStream", "[streamId=" + ((Object) b().d()) + "] publishTrack trackId=" + iVar.e() + " kind=" + iVar.f() + " sendEncodings=" + listD + ", Added transceiver: mid=" + ((Object) rtpTransceiverB.b()));
        return rtpTransceiverB;
    }

    public final void e(live.hms.video.a.f.a aVar, i iVar) {
        l.e(aVar, "connection");
        l.e(iVar, "track");
        for (RtpSender rtpSender : aVar.l()) {
            rtpSender.d();
            MediaStreamTrack mediaStreamTrackF = rtpSender.f();
            if (mediaStreamTrackF != null && mediaStreamTrackF.e().equals(iVar.b().e())) {
                aVar.o(rtpSender);
                if (c().remove(iVar)) {
                    return;
                }
                throw new IllegalStateException("Cannot find " + iVar + " in locally stored tracks");
            }
        }
        HMSLogger.b("HMSLocalStream", l.l("Cannot find sender track in streamId=", a()));
    }
}
