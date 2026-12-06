package live.hms.video.c;

import org.webrtc.MediaConstraints;

/* JADX INFO: compiled from: MediaConstraintsFactory.kt */
/* JADX INFO: loaded from: classes3.dex */
public final class g {
    public static final g a = new g();

    private g() {
    }

    private final MediaConstraints.a a(String str, String str2) {
        return new MediaConstraints.a(str, str2);
    }

    public final MediaConstraints b() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.a.add(a.a("OfferToReceiveAudio", "false"));
        mediaConstraints.a.add(a.a("OfferToReceiveVideo", "false"));
        mediaConstraints.a.add(a.a("IceRestart", "true"));
        return mediaConstraints;
    }

    public final MediaConstraints c() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.f6813b.add(a.a("googNoiseSuppression", "true"));
        mediaConstraints.f6813b.add(a.a("googEchoCancellation", "true"));
        return mediaConstraints;
    }

    public final MediaConstraints d() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.a.add(a.a("OfferToReceiveAudio", "false"));
        mediaConstraints.a.add(a.a("OfferToReceiveVideo", "false"));
        return mediaConstraints;
    }

    public final MediaConstraints e() {
        MediaConstraints mediaConstraints = new MediaConstraints();
        mediaConstraints.a.add(a.a("OfferToReceiveAudio", "false"));
        mediaConstraints.a.add(a.a("OfferToReceiveVideo", "false"));
        return mediaConstraints;
    }
}
