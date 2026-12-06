package org.webrtc;

/* JADX INFO: compiled from: VideoProcessor.java */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class a2 {
    public static VideoFrame a(VideoFrame videoFrame, VideoProcessor.FrameAdaptationParameters frameAdaptationParameters) {
        if (frameAdaptationParameters.h) {
            return null;
        }
        return new VideoFrame(videoFrame.a().i(frameAdaptationParameters.a, frameAdaptationParameters.f6838b, frameAdaptationParameters.c, frameAdaptationParameters.d, frameAdaptationParameters.f6839e, frameAdaptationParameters.f), videoFrame.d(), frameAdaptationParameters.g);
    }
}
