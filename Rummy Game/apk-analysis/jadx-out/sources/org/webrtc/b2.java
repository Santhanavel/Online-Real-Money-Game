package org.webrtc;

/* JADX INFO: compiled from: VideoSource.java */
/* JADX INFO: loaded from: classes4.dex */
public class b2 extends MediaSource {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final NativeAndroidVideoTrackSource f6850b;
    private final Object c;
    private VideoProcessor d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f6851e;
    private final h0 f;

    /* JADX INFO: compiled from: VideoSource.java */
    class a implements h0 {
        a() {
        }

        @Override // org.webrtc.h0
        public void a(VideoFrame videoFrame) {
            VideoProcessor.FrameAdaptationParameters frameAdaptationParametersA = b2.this.f6850b.a(videoFrame);
            synchronized (b2.this.c) {
                if (b2.this.d != null) {
                    b2.this.d.b(videoFrame, frameAdaptationParametersA);
                    return;
                }
                VideoFrame videoFrameA = a2.a(videoFrame, frameAdaptationParametersA);
                if (videoFrameA != null) {
                    b2.this.f6850b.b(videoFrameA);
                    videoFrameA.f();
                }
            }
        }

        @Override // org.webrtc.h0
        public void c() {
            b2.this.f6850b.c(false);
            synchronized (b2.this.c) {
                b2.this.f6851e = false;
                if (b2.this.d != null) {
                    b2.this.d.c();
                }
            }
        }

        @Override // org.webrtc.h0
        public void d(boolean z) {
            b2.this.f6850b.c(z);
            synchronized (b2.this.c) {
                b2.this.f6851e = z;
                if (b2.this.d != null) {
                    b2.this.d.d(z);
                }
            }
        }
    }

    public b2(long j) {
        super(j);
        this.c = new Object();
        this.f = new a();
        this.f6850b = new NativeAndroidVideoTrackSource(j);
    }

    public h0 h() {
        return this.f;
    }

    long i() {
        return b();
    }
}
