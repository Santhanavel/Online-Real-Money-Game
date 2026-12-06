package org.webrtc;

/* JADX INFO: loaded from: classes4.dex */
public interface VideoProcessor extends h0 {

    public static class FrameAdaptationParameters {
        public final int a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f6838b;
        public final int c;
        public final int d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f6839e;
        public final int f;
        public final long g;
        public final boolean h;
    }

    void b(VideoFrame videoFrame, FrameAdaptationParameters frameAdaptationParameters);
}
