package live.hms.video.c;

import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import in.juspay.hypersdk.core.PaymentConstants;
import java.util.ArrayList;
import kotlin.u.d.l;
import kotlin.u.d.o;
import kotlin.u.d.y;
import live.hms.video.utils.HMSLogger;
import live.hms.video.utils.r;
import org.webrtc.Logging;
import org.webrtc.NetworkMonitor;
import org.webrtc.PeerConnectionFactory;
import org.webrtc.VideoDecoderFactory;
import org.webrtc.VideoEncoderFactory;
import org.webrtc.audio.JavaAudioDeviceModule;
import org.webrtc.f1;
import org.webrtc.j0;
import org.webrtc.y0;
import org.webrtc.y1;

/* JADX INFO: compiled from: HMSPeerConnectionFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class d {
    public static final d a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final /* synthetic */ kotlin.reflect.h<Object>[] f6147b;
    private static final kotlin.v.c c;
    private static final kotlin.v.c d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final kotlin.v.c f6148e;
    private static final kotlin.v.c f;

    /* JADX INFO: compiled from: HMSPeerConnectionFactory.kt */
    public static final class a implements JavaAudioDeviceModule.b {
        a() {
        }
    }

    /* JADX INFO: compiled from: HMSPeerConnectionFactory.kt */
    public static final class b implements JavaAudioDeviceModule.d {
        b() {
        }
    }

    /* JADX INFO: compiled from: HMSPeerConnectionFactory.kt */
    public static final class c implements JavaAudioDeviceModule.c {
        c() {
        }
    }

    static {
        o oVar = new o(y.b(d.class), "videoEncoderFactory", "getVideoEncoderFactory()Lorg/webrtc/VideoEncoderFactory;");
        y.d(oVar);
        o oVar2 = new o(y.b(d.class), "videoDecoderFactory", "getVideoDecoderFactory()Lorg/webrtc/VideoDecoderFactory;");
        y.d(oVar2);
        o oVar3 = new o(y.b(d.class), "factory", "getFactory()Lorg/webrtc/PeerConnectionFactory;");
        y.d(oVar3);
        o oVar4 = new o(y.b(d.class), "analyticsEventsService", "getAnalyticsEventsService()Llive/hms/video/events/AnalyticsEventsService;");
        y.d(oVar4);
        f6147b = new kotlin.reflect.h[]{oVar, oVar2, oVar3, oVar4};
        a = new d();
        c = kotlin.v.a.a.a();
        d = kotlin.v.a.a.a();
        f6148e = kotlin.v.a.a.a();
        f = kotlin.v.a.a.a();
    }

    private d() {
    }

    private final live.hms.video.b.c a() {
        return (live.hms.video.b.c) f.b(this, f6147b[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void f(String str, Logging.Severity severity, String str2) {
        HMSLogger hMSLogger = HMSLogger.a;
        l.d(severity, "severity");
        l.d(str2, "tag");
        l.d(str, "message");
        hMSLogger.q(severity, str2, str);
    }

    private final void h(Context context) {
        SharedPreferences defaultSharedPreferences = PreferenceManager.getDefaultSharedPreferences(context);
        if (defaultSharedPreferences.getBoolean("aec_event", false)) {
            return;
        }
        a().f(live.hms.video.b.b.a.a(JavaAudioDeviceModule.c()));
        defaultSharedPreferences.edit().putBoolean("aec_event", true).apply();
    }

    private final void i(live.hms.video.b.c cVar) {
        f.a(this, f6147b[3], cVar);
    }

    private final void j(PeerConnectionFactory peerConnectionFactory) {
        f6148e.a(this, f6147b[2], peerConnectionFactory);
    }

    private final void k(VideoDecoderFactory videoDecoderFactory) {
        d.a(this, f6147b[1], videoDecoderFactory);
    }

    private final void l(VideoEncoderFactory videoEncoderFactory) {
        c.a(this, f6147b[0], videoEncoderFactory);
    }

    public final PeerConnectionFactory b() {
        return (PeerConnectionFactory) f6148e.b(this, f6147b[2]);
    }

    public final VideoDecoderFactory c() {
        return (VideoDecoderFactory) d.b(this, f6147b[1]);
    }

    public final VideoEncoderFactory d() {
        return (VideoEncoderFactory) c.b(this, f6147b[0]);
    }

    public final void e(Context context, live.hms.video.media.settings.e eVar, live.hms.video.b.c cVar) {
        l.e(context, PaymentConstants.LogCategory.CONTEXT);
        l.e(eVar, "hmsTrackSettings");
        l.e(cVar, "analyticsEventsService");
        PeerConnectionFactory.c.a aVarA = PeerConnectionFactory.c.a(context);
        aVarA.b("WebRTC-H264HighProfile/Enabled/WebRTC-MediaCodecVideoEncoder-AutomaticResize/Enabled/WebRTC-UseDifferentiatedCellularCosts/Enabled/");
        aVarA.c(new y0() { // from class: live.hms.video.c.b
            @Override // org.webrtc.y0
            public final void a(String str, Logging.Severity severity, String str2) {
                d.f(str, severity, str2);
            }
        }, Logging.Severity.LS_VERBOSE);
        PeerConnectionFactory.o(aVarA.a());
        NetworkMonitor.b().c(new f1() { // from class: live.hms.video.c.a
        });
        i(cVar);
        PeerConnectionFactory.b bVarC = PeerConnectionFactory.c();
        bVarC.c(new PeerConnectionFactory.Options());
        a.l(new e(r.a.a(), true, true));
        a.k(new j0(r.a.a()));
        y1[] y1VarArrA = a.d().a();
        l.d(y1VarArrA, "videoEncoderFactory.supportedCodecs");
        ArrayList arrayList = new ArrayList(y1VarArrA.length);
        int length = y1VarArrA.length;
        int i = 0;
        int i2 = 0;
        while (i2 < length) {
            y1 y1Var = y1VarArrA[i2];
            i2++;
            arrayList.add(y1Var.a);
        }
        HMSLogger.a("HMSPeerConnectionFactory", l.l("Encoder supported Codecs: ", arrayList));
        y1[] y1VarArrA2 = a.c().a();
        l.d(y1VarArrA2, "videoDecoderFactory.supportedCodecs");
        ArrayList arrayList2 = new ArrayList(y1VarArrA2.length);
        int length2 = y1VarArrA2.length;
        while (i < length2) {
            y1 y1Var2 = y1VarArrA2[i];
            i++;
            arrayList2.add(y1Var2.a);
        }
        HMSLogger.a("HMSPeerConnectionFactory", l.l("Decoder supported Codecs: ", arrayList2));
        bVarC.e(a.d());
        bVarC.d(a.c());
        a aVar = new a();
        b bVar = new b();
        JavaAudioDeviceModule.f fVarB = JavaAudioDeviceModule.b(context);
        live.hms.video.media.settings.b bVarA = eVar.a();
        fVarB.e(bVarA != null ? bVarA.d() : true);
        fVarB.b(aVar);
        fVarB.d(bVar);
        fVarB.c(new c());
        bVarC.b(fVarB.a());
        PeerConnectionFactory peerConnectionFactoryA = bVarC.a();
        l.d(peerConnectionFactoryA, "builder.setAudioDeviceModule(javaAudioDeviceModule)\n      .createPeerConnectionFactory()");
        j(peerConnectionFactoryA);
        h(context);
    }
}
