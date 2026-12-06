package org.webrtc;

import java.util.IdentityHashMap;
import java.util.Iterator;

/* JADX INFO: loaded from: classes4.dex */
public class VideoTrack extends MediaStreamTrack {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final IdentityHashMap<VideoSink, Long> f6840b;

    public VideoTrack(long j) {
        super(j);
        this.f6840b = new IdentityHashMap<>();
    }

    private static native void nativeAddSink(long j, long j2);

    private static native void nativeFreeSink(long j);

    private static native void nativeRemoveSink(long j, long j2);

    private static native long nativeWrapSink(VideoSink videoSink);

    @Override // org.webrtc.MediaStreamTrack
    public void b() {
        Iterator<Long> it = this.f6840b.values().iterator();
        while (it.hasNext()) {
            long jLongValue = it.next().longValue();
            nativeRemoveSink(d(), jLongValue);
            nativeFreeSink(jLongValue);
        }
        this.f6840b.clear();
        super.b();
    }

    public void g(VideoSink videoSink) {
        if (videoSink == null) {
            throw new IllegalArgumentException("The VideoSink is not allowed to be null");
        }
        if (this.f6840b.containsKey(videoSink)) {
            return;
        }
        long jNativeWrapSink = nativeWrapSink(videoSink);
        this.f6840b.put(videoSink, Long.valueOf(jNativeWrapSink));
        nativeAddSink(d(), jNativeWrapSink);
    }

    long h() {
        return d();
    }

    public void i(VideoSink videoSink) {
        Long lRemove = this.f6840b.remove(videoSink);
        if (lRemove != null) {
            nativeRemoveSink(d(), lRemove.longValue());
            nativeFreeSink(lRemove.longValue());
        }
    }
}
