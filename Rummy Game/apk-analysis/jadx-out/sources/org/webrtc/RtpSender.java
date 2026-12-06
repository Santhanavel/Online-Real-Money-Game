package org.webrtc;

import java.util.List;

/* JADX INFO: loaded from: classes4.dex */
public class RtpSender {
    private long a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private MediaStreamTrack f6832b;
    private boolean c;
    private final DtmfSender d;

    private void a() {
        if (this.a == 0) {
            throw new IllegalStateException("RtpSender has been disposed.");
        }
    }

    private static native long nativeGetDtmfSender(long j);

    private static native String nativeGetId(long j);

    private static native RtpParameters nativeGetParameters(long j);

    private static native List<String> nativeGetStreams(long j);

    private static native long nativeGetTrack(long j);

    private static native void nativeSetFrameEncryptor(long j, long j2);

    private static native boolean nativeSetParameters(long j, RtpParameters rtpParameters);

    private static native void nativeSetStreams(long j, List<String> list);

    private static native boolean nativeSetTrack(long j, long j2);

    public void b() {
        a();
        DtmfSender dtmfSender = this.d;
        if (dtmfSender != null) {
            dtmfSender.a();
        }
        MediaStreamTrack mediaStreamTrack = this.f6832b;
        if (mediaStreamTrack != null && this.c) {
            mediaStreamTrack.b();
        }
        JniCommon.nativeReleaseRef(this.a);
        this.a = 0L;
    }

    long c() {
        a();
        return this.a;
    }

    public RtpParameters d() {
        a();
        return nativeGetParameters(this.a);
    }

    public boolean e(RtpParameters rtpParameters) {
        a();
        return nativeSetParameters(this.a, rtpParameters);
    }

    public MediaStreamTrack f() {
        return this.f6832b;
    }
}
