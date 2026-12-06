package live.hms.video.d.a;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import in.juspay.hypersdk.core.PaymentConstants;
import kotlin.q;
import kotlin.u.d.l;
import live.hms.video.c.g;
import live.hms.video.media.settings.HMSVideoTrackSettings;
import live.hms.video.media.tracks.h;
import live.hms.video.media.tracks.j;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.o;
import org.webrtc.AudioTrack;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoTrack;
import org.webrtc.b2;
import org.webrtc.y;

/* JADX INFO: compiled from: HMSStreamFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a = new d();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static b2 f6154b;
    private static live.hms.video.plugin.video.a c;

    private d() {
    }

    public static /* synthetic */ VideoTrack e(d dVar, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            z = false;
        }
        return dVar.d(z);
    }

    public final void a() {
        live.hms.video.plugin.video.a aVar = c;
        if (aVar == null) {
            c = null;
        } else {
            aVar.a();
            throw null;
        }
    }

    public final AudioTrack b(live.hms.video.media.settings.b bVar) {
        l.e(bVar, "settings");
        org.webrtc.voiceengine.a.a(true);
        org.webrtc.voiceengine.a.b(true);
        org.webrtc.voiceengine.a.c(true);
        y yVarF = live.hms.video.c.d.a.b().f(g.a.c());
        String strA = o.a.a();
        AudioTrack audioTrackG = live.hms.video.c.d.a.b().g(strA, yVarF);
        audioTrackG.h(bVar.e());
        HMSLogger.a("HMSStreamHelper", l.l("Initialized local AudioTrack with id=", strA));
        l.d(audioTrackG, "track");
        return audioTrackG;
    }

    public final j c(Context context, HMSVideoTrackSettings hMSVideoTrackSettings, live.hms.video.b.c cVar) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        l.e(hMSVideoTrackSettings, "settings");
        l.e(cVar, "analyticsEventsService");
        b2 b2Var = f6154b;
        if (b2Var != null) {
            return new j(context, b2Var, hMSVideoTrackSettings, cVar);
        }
        l.q("videoSource");
        throw null;
    }

    public final VideoTrack d(boolean z) {
        b2 b2VarL = live.hms.video.c.d.a.b().l(z);
        l.d(b2VarL, "HMSPeerConnectionFactory.factory.createVideoSource(isScreenShare)");
        f6154b = b2VarL;
        String strE = o.a.e();
        PeerConnectionFactory peerConnectionFactoryB = live.hms.video.c.d.a.b();
        b2 b2Var = f6154b;
        if (b2Var == null) {
            l.q("videoSource");
            throw null;
        }
        VideoTrack videoTrackN = peerConnectionFactoryB.n(strE, b2Var);
        HMSLogger.a("HMSStreamHelper", l.l("Initialized local VideoTrack with id=", strE));
        l.d(videoTrackN, "track");
        return videoTrackN;
    }

    public final live.hms.video.media.tracks.b f(Context context, Intent intent, HMSVideoTrackSettings hMSVideoTrackSettings, Notification notification, kotlin.u.c.a<q> aVar) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        l.e(hMSVideoTrackSettings, "hmsVideoTrackSettings");
        l.e(aVar, "endScreenShare");
        if (f6154b == null) {
            b2 b2VarL = live.hms.video.c.d.a.b().l(false);
            l.d(b2VarL, "HMSPeerConnectionFactory.factory.createVideoSource(false)");
            f6154b = b2VarL;
        }
        b2 b2Var = f6154b;
        if (b2Var != null) {
            return new h(context, b2Var, intent, hMSVideoTrackSettings, notification, aVar);
        }
        l.q("videoSource");
        throw null;
    }
}
