package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public class AudioTrack extends MediaStreamTrack {
    public AudioTrack(long j) {
        super(j);
    }

    private static native void nativeSetVolume(long j, double d);

    long g() {
        return d();
    }

    public void h(double d) {
        nativeSetVolume(g(), d);
    }
}
