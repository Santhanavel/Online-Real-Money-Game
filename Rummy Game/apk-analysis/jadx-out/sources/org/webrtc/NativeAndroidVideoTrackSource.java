package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
class NativeAndroidVideoTrackSource {
    private final long a;

    public NativeAndroidVideoTrackSource(long j) {
        this.a = j;
    }

    private static native VideoProcessor.FrameAdaptationParameters nativeAdaptFrame(long j, int i, int i2, int i3, long j2);

    private static native void nativeAdaptOutputFormat(long j, int i, int i2, Integer num, int i3, int i4, Integer num2, Integer num3);

    private static native void nativeOnFrameCaptured(long j, int i, long j2, VideoFrame.Buffer buffer);

    private static native void nativeSetIsScreencast(long j, boolean z);

    private static native void nativeSetState(long j, boolean z);

    public VideoProcessor.FrameAdaptationParameters a(VideoFrame videoFrame) {
        return nativeAdaptFrame(this.a, videoFrame.a().b(), videoFrame.a().a(), videoFrame.d(), videoFrame.e());
    }

    public void b(VideoFrame videoFrame) {
        nativeOnFrameCaptured(this.a, videoFrame.d(), videoFrame.e(), videoFrame.a());
    }

    public void c(boolean z) {
        nativeSetState(this.a, z);
    }
}
